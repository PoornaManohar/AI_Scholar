import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { CourseService, Course } from '../../services/course.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [RouterLink, CommonModule],
  templateUrl: './dashboard.component.html'
})
export class DashboardComponent implements OnInit {
  private authService = inject(AuthService);
  private courseService = inject(CourseService);
  private cdr = inject(ChangeDetectorRef);

  courses: Course[] = [];
  isLoading = true;

  ngOnInit(): void {
    this.courseService.getCourses().subscribe({
      next: (data) => {
        this.courses = data;
        this.isLoading = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Failed to load courses', err);
        this.isLoading = false;
        this.cdr.detectChanges();
      }
    });
  }

  get user() {
    return this.authService.currentUser;
  }

  get firstName() {
    const name = this.user?.name;
    return name ? name.split(' ')[0] : 'Scholar';
  }
}
