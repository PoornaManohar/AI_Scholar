import { Component, OnInit, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { CourseService, Course, Question } from '../../services/course.service';

@Component({
  selector: 'app-ai-quiz',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './ai-quiz.component.html'
})
export class AiQuizComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private courseService = inject(CourseService);
  private cdr = inject(ChangeDetectorRef);

  course: Course | null = null;
  questions: Question[] = [];
  selectedAnswers: { [questionId: number]: number } = {};
  isSubmitted = false;
  score = 0;
  isLoading = true;
  Math = Math;
  
  timeRemaining = 900;
  timerInterval: any;
  formattedTime = '15:00';

  ngOnInit() {
    this.route.paramMap.subscribe(params => {
      const id = Number(params.get('id'));
      if (id) {
        this.loadQuizData(id);
      }
    });
    this.startTimer();
  }

  ngOnDestroy() {
    if (this.timerInterval) {
      clearInterval(this.timerInterval);
    }
  }

  startTimer() {
    this.timerInterval = setInterval(() => {
      if (this.isSubmitted) {
        clearInterval(this.timerInterval);
        return;
      }
      if (this.timeRemaining > 0) {
        this.timeRemaining--;
        const minutes = Math.floor(this.timeRemaining / 60);
        const seconds = this.timeRemaining % 60;
        this.formattedTime = `${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}`;
        this.cdr.detectChanges();
      } else {
        clearInterval(this.timerInterval);
        this.submitAssessment(); // auto submit when time is up
      }
    }, 1000);
  }

  loadQuizData(courseId: number) {
    this.courseService.getCourseById(courseId).subscribe({
      next: (course) => {
        this.course = course;
        this.courseService.getCourseQuestions(courseId).subscribe({
          next: (qs) => {
            this.questions = qs;
            this.isLoading = false;
            this.cdr.detectChanges();
          },
          error: (err) => {
            console.error('Failed to load questions', err);
            this.isLoading = false;
            this.cdr.detectChanges();
          }
        });
      },
      error: (err) => {
        console.error('Failed to load course', err);
        this.isLoading = false;
        this.cdr.detectChanges();
      }
    });
  }

  selectOption(questionId: number, optionIndex: number) {
    if (this.isSubmitted) return;
    this.selectedAnswers[questionId] = optionIndex;
  }

  submitAssessment() {
    if (this.isSubmitted || this.questions.length === 0) return;
    
    let correctCount = 0;
    for (const q of this.questions) {
      if (this.selectedAnswers[q.id] === q.correctOptionIndex) {
        correctCount++;
      }
    }
    
    this.score = Math.round((correctCount / this.questions.length) * 100);
    this.isSubmitted = true;
  }
}
