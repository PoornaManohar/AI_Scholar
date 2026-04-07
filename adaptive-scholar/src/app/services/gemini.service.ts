import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map, catchError, of } from 'rxjs';
import { AuthService } from './auth.service';

export interface ChatMessage {
  role: 'user' | 'ai';
  content: string;
  timestamp: Date;
}

@Injectable({
  providedIn: 'root'
})
export class GeminiService {
  private http = inject(HttpClient);
  private authService = inject(AuthService);
  private apiKey = 'AIzaSyBL6-Z0lzzhttCKvf0_gxsSrk7P7yoC76Q';

  private systemPrompt = `You are "Scholar AI", the intelligent learning partner for "The Adaptive Scholar" — a premium AI-powered education platform. 

Your role:
- Help students understand complex academic concepts clearly and concisely.
- Break down difficult topics into digestible explanations.
- Use examples, analogies, and structured formatting when helpful.
- Encourage curiosity and deeper understanding.
- Be warm, supportive, and professional.
- When appropriate, suggest follow-up topics or practice questions.

Formatting rules:
- Use markdown formatting for readability: **bold** for key terms, bullet points for lists.
- Keep responses focused and educational.
- If the student seems confused, simplify and offer to explain further.`;

  private conversationHistory: { role: string; parts: { text: string }[] }[] = [];
  
  private get storageKey(): string {
    const email = this.authService.currentUser?.email;
    return `scholar_api_history_${email || 'anonymous'}`;
  }

  private apiUrl = 'https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent';

  constructor() {
    this.loadHistory();
  }

  private loadHistory(): void {
    const saved = sessionStorage.getItem(this.storageKey);
    if (saved) {
      try {
        this.conversationHistory = JSON.parse(saved);
      } catch (e) {
        console.error('Failed to load chat history', e);
      }
    }
  }

  private saveHistory(): void {
    sessionStorage.setItem(this.storageKey, JSON.stringify(this.conversationHistory));
  }

  sendMessage(userMessage: string): Observable<string> {
    const contents = [
      ...this.conversationHistory,
      { role: 'user', parts: [{ text: userMessage }] }
    ];

    const requestBody = {
      system_instruction: { parts: [{ text: this.systemPrompt }] },
      contents,
      generationConfig: {
        temperature: 0.7,
        topP: 0.9,
        maxOutputTokens: 8192
      }
    };

    return this.http.post<any>(`${this.apiUrl}?key=${this.apiKey}`, requestBody).pipe(
      map(response => {
        const aiText = response?.candidates?.[0]?.content?.parts?.[0]?.text
          || 'I could not generate a response. Please try again.';

        this.conversationHistory.push(
          { role: 'user', parts: [{ text: userMessage }] },
          { role: 'model', parts: [{ text: aiText }] }
        );
        this.saveHistory();
        return aiText;
      }),
      catchError((error) => {
        console.error('Gemini API Error:', error);
        
        let errorMsg = '⚠️ ';
        if (error.status === 429) {
          errorMsg += 'Daily API limit reached. The free tier allows 15 requests per minute. Please pause for 60 seconds and try again, or check your Google AI Studio dashboard quotas.';
        } else if (error.status === 400 || error.status === 404) {
          errorMsg += 'Model configuration error. The requested AI model could not be found or processed.';
        } else if (error.status === 403) {
          errorMsg += 'API Key is invalid or unauthorized.';
        } else {
          errorMsg += 'Unable to connect to Scholar AI server right now. Please try again.';
        }
        
        return of(errorMsg);
      })
    );
  }

  clearHistory(): void {
    this.conversationHistory = [];
    sessionStorage.removeItem(this.storageKey);
  }
}
