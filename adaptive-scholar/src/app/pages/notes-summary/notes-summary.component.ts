import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { GeminiService } from '../../services/gemini.service';
import { DomSanitizer } from '@angular/platform-browser';
import * as pdfjsLib from 'pdfjs-dist/legacy/build/pdf';
import { marked } from 'marked';

pdfjsLib.GlobalWorkerOptions.workerSrc = `//cdnjs.cloudflare.com/ajax/libs/pdf.js/${pdfjsLib.version}/pdf.worker.min.js`;

@Component({
  selector: 'app-notes-summary',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './notes-summary.component.html',
  styles: [`
    .glass-panel {
      background: rgba(255, 255, 255, 0.7);
      backdrop-filter: blur(12px);
    }
    .custom-scrollbar::-webkit-scrollbar {
      width: 4px;
    }
    .custom-scrollbar::-webkit-scrollbar-track {
      background: transparent;
    }
    .custom-scrollbar::-webkit-scrollbar-thumb {
      background: #e0e3e5;
      border-radius: 10px;
    }
  `]
})
export class NotesSummaryComponent {
  private geminiService = inject(GeminiService);
  private sanitizer = inject(DomSanitizer);

  noteTitle: string = '';
  noteContent: string = '';
  aiInsights: string | null = null;
  isGenerating: boolean = false;
  uploadedFileName: string | null = null;

  triggerFileInput(fileInput: HTMLInputElement): void {
    fileInput.click();
  }

  async onFileSelected(event: any): Promise<void> {
    const file: File = event.target.files[0];
    if (!file) return;

    this.uploadedFileName = file.name;
    
    if (file.type === 'application/pdf') {
      try {
        const arrayBuffer = await file.arrayBuffer();
        const pdf = await pdfjsLib.getDocument({ data: arrayBuffer }).promise;
        let fullText = '';
        
        for (let i = 1; i <= pdf.numPages; i++) {
          const page = await pdf.getPage(i);
          const content = await page.getTextContent();
          const pageText = content.items.map((item: any) => item.str).join(' ');
          fullText += pageText + '\\n\\n';
        }
        
        this.noteContent = fullText;
      } catch (error) {
        console.error('Error parsing PDF:', error);
        alert('Failed to parse PDF.');
      }
    }
  }

  removeAttachment(): void {
    this.uploadedFileName = null;
  }

  generateSummary(): void {
    if (!this.noteContent.trim() || this.isGenerating) return;

    this.isGenerating = true;
    const prompt = `Analyze the following academic notes/text. Provide a highly structured JSON or Markdown analysis.
I want EXACTLY these sections with these specific titles:
1. "Executive Summary": A concise 1-2 sentence overview of the core principle.
2. "Critical Highlights": 3 incredibly important bullet points that define the concepts.
3. "Recommended Tasks": 2 specific action items or tasks I should do to learn this better.

Here are the notes:
Title: ${this.noteTitle || 'Untitled Note'}
Content: ${this.noteContent}`;

    this.geminiService.sendMessage(prompt).subscribe({
      next: (response) => {
        this.aiInsights = response;
        this.isGenerating = false;
      },
      error: (err) => {
        console.error('Gemini Error:', err);
        this.isGenerating = false;
      }
    });
  }

  formatMessage(content: string): any {
    const rawHtml = marked.parse(content) as string;
    return this.sanitizer.bypassSecurityTrustHtml(rawHtml);
  }
}
