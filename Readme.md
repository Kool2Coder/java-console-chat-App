# 🚀 Java Multi-Client Chat System (TCP/IP)

A robust, multi-threaded **Console Chat Application** built with Java. This project demonstrates core networking principles, asynchronous message handling, and scalable server architecture using **TCP Sockets**.



---

## 🛠️ Tech Stack & Core Concepts

* **Language:** Java 8+
* **Networking:** `java.net.Socket`, `java.net.ServerSocket`
* **Concurrency:** Multi-threading (Thread-per-client model)
* **I/O Stream:** `BufferedReader`, `PrintWriter` (UTF-8)
* **Architecture:** Client-Server (Centralized Hub)

---

## ✨ Key Features

* **Multi-Client Support:** Server handles multiple simultaneous connections using a thread pool/individual threads.
* **Real-Time Bidirectional Communication:** Users can send and receive messages instantly without waiting for their turn (Full-Duplex).
* **Broadcast Messaging:** Messages sent by one client are relayed to all other connected participants.
* **Graceful Shutdown:** Implements `try-with-resources` for automatic socket closure and an `exit` command for clean disconnects.
* **Robust Error Handling:** Manages connection drops and server timeouts without crashing the client.

---

## 📁 Project Structure

```text
JavaConsoleChat/
├── scripts/                # Automation scripts for quick startup
│   ├── run_server.sh/bat
│   └── run_client.sh/bat
├── src/
│   ├── com.tata.chat.server/
│   │   ├── ChatServer.java  # Main Server Logic
│   │   └── ClientHandler.java # Runnable thread for each client
│   └── com.tata.chat.client/
│       └── ChatClient.java  # Client Logic & UI Thread
└── README.md