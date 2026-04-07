import { Component, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-register',
  imports: [RouterLink, FormsModule, CommonModule],
  templateUrl: './register.component.html'
})
export class RegisterComponent {
  userData = { name: '', email: '', password: '' };
  errorMessage = '';
  isLoading = false;
  
  private authService = inject(AuthService);

  onSubmit() {
    this.isLoading = true;
    this.errorMessage = '';
    
    this.authService.register(this.userData).subscribe({
      next: () => {
        this.isLoading = false;
        // Navigation handled in service
      },
      error: (err) => {
        this.isLoading = false;
        this.errorMessage = err.error || 'Registration failed. Please check your details.';
      }
    });
  }
}
