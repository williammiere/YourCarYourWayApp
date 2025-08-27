import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { Message, CreateMessage } from "../interfaces/messages";
import { environment } from "../environments/environment";

@Injectable({
  providedIn: 'root',
})
export class ChatService {
  private readonly apiUrl = environment.baseUrl + 'chat';

  constructor(private readonly http: HttpClient) {}

  sendMessage(message: CreateMessage): Observable<Message> {
    return this.http.post<Message>(`${this.apiUrl}/send`, message);
  }

  getMessages(): Observable<Message[]> {
    return this.http.get<Message[]>(`${this.apiUrl}/messages`);
  }

  getConversation(userId1: number, userId2: number): Observable<Message[]> {
    return this.http.get<Message[]>(`${this.apiUrl}/conversation?userId1=${userId1}&userId2=${userId2}`);
  }
}