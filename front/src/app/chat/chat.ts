import { Component, OnInit } from '@angular/core';
import { Message } from '../interfaces/messages';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ChatService } from '../services/chat.service';
import { User } from '../interfaces/user';
import { UserService } from '../services/user.service';

@Component({
  selector: 'app-chat',
  templateUrl: './chat.html',
  imports: [CommonModule, FormsModule],
  styleUrl: './chat.css'
})
export class Chat implements OnInit {
  public messages: Message[] = [];
  public newMessage: string = '';
  public users: User[] = [];
  public selectedUserId: number | null = null;
  public currentUserName: string = '';

  constructor(
    private readonly chatService: ChatService,
    private readonly userService: UserService
  ) {}

  ngOnInit() {
    this.loadUsers();
    this.loadMessages();
    // Rafraîchir les messages toutes les 2 secondes
    setInterval(() => {
      this.loadMessages();
    }, 2000);
  }

  loadUsers() {
    this.userService.getUsers().subscribe({
      next: (users) => {
        this.users = users;
      },
      error: (error) => console.error('Erreur lors du chargement des utilisateurs:', error)
    });
  }

  loadMessages() {
    this.chatService.getMessages().subscribe({
      next: (messages) => {
        this.messages = messages;
      },
      error: (error) => console.error('Erreur lors du chargement des messages:', error)
    });
  }

  selectUser(userId: number) {
    this.selectedUserId = userId;
    const user = this.users.find(u => u.id === userId);
    this.currentUserName = user ? user.name : '';
  }

  sendMessage() {
    if (this.newMessage.trim() && this.selectedUserId) {
      // Pour la POC, on envoie à l'autre utilisateur (1 -> 2, 2 -> 1)
      const receiverId = this.selectedUserId === 1 ? 2 : 1;
      
      this.chatService.sendMessage({
        senderId: this.selectedUserId,
        receiverId: receiverId,
        content: this.newMessage
      }).subscribe({
        next: () => {
          this.newMessage = '';
          this.loadMessages();
        },
        error: (error) => console.error('Erreur lors de l\'envoi du message:', error)
      });
    }
  }

  // Méthode de debugging
  debugInfo() {
    console.log('users array:', this.users);
    console.log('messages array:', this.messages);
    console.log('selectedUserId:', this.selectedUserId);
    console.log('currentUserName:', this.currentUserName);
  }

  // TrackBy function pour optimiser les ngFor
  trackByUserId(index: number, user: User): number {
    return user.id;
  }

  trackByMessageId(index: number, message: Message): number {
    return message.id || index;
  }
}

