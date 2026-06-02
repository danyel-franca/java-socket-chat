# Java Socket Chat

A multithreaded client-server chat application developed in Java, focused on network programming, real-time communication, and concurrent processing using sockets and threads.

---

## About the Project

This project simulates a real-time chat system where multiple clients can connect to a central server and exchange messages instantly.

The application follows a client-server architecture and demonstrates fundamental networking concepts commonly used in distributed systems.

Users can:

- Connect to a chat server
- Choose a nickname
- Send and receive messages in real time
- Join and leave the chat dynamically
- Communicate with multiple connected users simultaneously

---

## Features

- Real-time messaging
- Client-server architecture
- Multiple client support
- Nickname identification
- Multithreading
- User connection and disconnection notifications
- Terminal-based interface
- Concurrent message broadcasting

---

## Technologies Used

- Java
- Socket Programming
- ServerSocket
- Multithreading
- BufferedReader
- PrintWriter
- Collections Framework
- CLI (Command Line Interface)

---

## Project Structure

```bash
src/
│
├── client/
│   └── ChatClient.java
│
└── server/
    ├── ChatServer.java
    └── ClientHandler.java
```

---

## System Architecture

The application follows a client-server model:

```text
           Chat Server
                │
      ┌─────────┼─────────┐
      │         │         │
  Client A   Client B   Client C
```

### ChatServer

Responsible for:

- Opening the server port
- Accepting client connections
- Creating a dedicated thread for each client

### ClientHandler

Responsible for:

- Managing a connected client
- Receiving messages
- Broadcasting messages to all connected users
- Handling client disconnections

### ChatClient

Responsible for:

- Connecting to the server
- Sending messages
- Receiving messages asynchronously
- Displaying chat updates in real time

---

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/java-socket-chat.git

cd java-socket-chat/src
```

---

### 2. Compile the project

```bash
javac client/*.java server/*.java
```

---

### 3. Start the server

```bash
java server.ChatServer
```

---

### 4. Open a new terminal and start a client

```bash
java client.ChatClient
```

---

### 5. Connect additional clients

Open additional terminals and run:

```bash
java client.ChatClient
```

Each user can enter a unique nickname and begin chatting.

---

## Example

### User 1

```text
Enter your nickname:
Danyel
```

### User 2

```text
Enter your nickname:
Maria
```

### Chat

```text
Danyel joined the chat.

Maria joined the chat.

Danyel: Hello everyone!

Maria: Hi Danyel!
```

---

## Concepts Practiced

- Network Programming
- Client-Server Architecture
- Socket Communication
- Concurrent Programming
- Multithreading
- Real-Time Communication
- Input and Output Streams
- Java Collections
- Separation of Responsibilities

---

## Author

Developed by Danyel França