import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { DomSanitizer, SafeResourceUrl } from '@angular/platform-browser';
import { CourseService, Course, Lesson } from '../../services/course.service';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ChangeDetectorRef } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { GeminiService } from '../../services/gemini.service';
import { marked } from 'marked';

@Component({
  selector: 'app-course-details',
  standalone: true,
  imports: [CommonModule, RouterLink, FormsModule],
  templateUrl: './course-details.component.html',
  styles: [`
    @keyframes chatExpand {
      from { transform: scale(0.5) translateY(20px); opacity: 0; }
      to { transform: scale(1) translateY(0); opacity: 1; }
    }
    .animate-chat-expand {
      animation: chatExpand 0.3s cubic-bezier(0.34, 1.56, 0.64, 1) forwards;
    }
  `]
})
export class CourseDetailsComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private courseService = inject(CourseService);
  private sanitizer = inject(DomSanitizer);
  private cdr = inject(ChangeDetectorRef);
  private geminiService = inject(GeminiService);

  course: Course | undefined;
  activeLessonIndex = 0;
  
  // Chat state
  isChatOpen = false;
  chatMessages: { role: 'user' | 'ai', content: string }[] = [];
  newChatMessage = '';
  isChatLoading = false;

  formatMessage(content: string): any {
    const rawHtml = marked.parse(content) as string;
    return this.sanitizer.bypassSecurityTrustHtml(rawHtml);
  }

  ngOnInit(): void {
    console.log('[DEBUG CourseDetails] ngOnInit triggered');
    this.route.paramMap.subscribe(params => {
      console.log('[DEBUG CourseDetails] paramMap fired! Raw ID param:', params.get('id'));
      const courseId = Number(params.get('id'));
      
      if (courseId) {
        console.log('[DEBUG CourseDetails] courseId is valid:', courseId);
        this.activeLessonIndex = 0; // Reset for new course
        
        console.log('[DEBUG CourseDetails] Making HTTP request to backend...');
        this.courseService.getCourseById(courseId).subscribe({
          next: (data) => {
            console.log('[DEBUG CourseDetails] SUCCESS! Data received:', data);
            this.course = data;
            this.cdr.detectChanges(); // Force view update explicitly
          },
          error: (err) => console.error('[DEBUG CourseDetails] API ERROR:', err)
        });
      } else {
        console.error('[DEBUG CourseDetails] Invalid or missing courseId:', courseId);
      }
    });
  }

  get activeLesson(): Lesson | undefined {
    return this.course?.lessons[this.activeLessonIndex];
  }

  getSafeVideoUrl(videoId: string): SafeResourceUrl {
    return this.sanitizer.bypassSecurityTrustResourceUrl(`https://www.youtube.com/embed/${videoId}?autoplay=1&rel=0`);
  }

  setActiveLesson(index: number): void {
    this.activeLessonIndex = index;
    this.chatMessages = []; // Reset chat context for new lesson
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  nextLesson(): void {
    if (this.course && this.activeLessonIndex < this.course.lessons.length - 1) {
      this.activeLessonIndex++;
      this.chatMessages = []; // Reset chat context for new lesson
    }
  }

  prevLesson(): void {
    if (this.activeLessonIndex > 0) {
      this.activeLessonIndex--;
      this.chatMessages = []; // Reset chat context for new lesson
    }
  }

  toggleChat(): void {
    this.isChatOpen = !this.isChatOpen;
    if (this.isChatOpen && this.chatMessages.length === 0 && this.activeLesson) {
      const prompt = `Can you explain the main idea of "${this.activeLesson.title}" very simply?`;
      this.chatMessages.push({ role: 'user', content: prompt });
      this.isChatLoading = true;
      this.geminiService.sendMessage(prompt).subscribe({
        next: (response) => {
          this.chatMessages.push({ role: 'ai', content: response });
          this.isChatLoading = false;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error(err);
          this.isChatLoading = false;
          this.cdr.detectChanges();
        }
      });
    }
  }

  sendMessage(): void {
    if (!this.newChatMessage.trim() || this.isChatLoading) return;
    
    const message = this.newChatMessage;
    this.newChatMessage = '';
    this.chatMessages.push({ role: 'user', content: message });
    this.isChatLoading = true;
    
    this.geminiService.sendMessage(message).subscribe({
      next: (response) => {
        this.chatMessages.push({ role: 'ai', content: response });
        this.isChatLoading = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error(err);
        this.isChatLoading = false;
        this.cdr.detectChanges();
      }
    });
  }
}
