import { Routes } from '@angular/router';
import { MainLayoutComponent } from './layout/main-layout/main-layout.component';
import { AuthLayoutComponent } from './layout/auth-layout/auth-layout.component';

export const routes: Routes = [
  {
    path: '',
    component: AuthLayoutComponent,
    children: [
      { path: 'login', loadComponent: () => import('./pages/login/login.component').then(m => m.LoginComponent) },
      { path: 'register', loadComponent: () => import('./pages/register/register.component').then(m => m.RegisterComponent) },
    ]
  },
  {
    path: '',
    component: MainLayoutComponent,
    children: [
      { path: 'dashboard', loadComponent: () => import('./pages/dashboard/dashboard.component').then(m => m.DashboardComponent) },
      { path: 'courses', loadComponent: () => import('./pages/course-catalog/course-catalog.component').then(m => m.CourseCatalogComponent) },
      { path: 'courses/:id', loadComponent: () => import('./pages/course-details/course-details.component').then(m => m.CourseDetailsComponent) },
      { path: 'ai-assistant', loadComponent: () => import('./pages/ai-assistant/ai-assistant.component').then(m => m.AiAssistantComponent) },
      { path: 'quiz/:id', loadComponent: () => import('./pages/ai-quiz/ai-quiz.component').then(m => m.AiQuizComponent) },
      { path: 'my-learning', loadComponent: () => import('./pages/notes-summary/notes-summary.component').then(m => m.NotesSummaryComponent) },
      { path: 'profile', loadComponent: () => import('./pages/user-profile/user-profile.component').then(m => m.UserProfileComponent) },
    ]
  },
  { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
  { path: '**', redirectTo: '/dashboard' }
];
