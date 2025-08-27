export interface Message {
  id?: number;
  senderName: string;
  receiverName: string;
  content: string;
  createdAt?: string;
}

export interface CreateMessage {
  senderId: number;
  receiverId: number;
  content: string;
}
