import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-user-profile',
  imports: [CommonModule],
  templateUrl: './user-profile.component.html'
})
export class UserProfileComponent {
  private authService = inject(AuthService);
  
  get user() {
    return this.authService.currentUser;
  }
}
