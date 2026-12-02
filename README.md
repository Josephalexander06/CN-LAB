# Computer Networks Laboratory (CN-LAB)

Exam-friendly Java programs with readable variable names, consistent spacing, and actual terminal outputs from local OpenJDK 21 tests.

## Experiments

| Experiment | Protocol | Port | Source and output |
|---|---|---:|---|
| 1. UDP abbreviation translation | UDP | 9876 | [Code](Experiment-01-UDP-Client-Server/) · [Output](Experiment-01-UDP-Client-Server/OUTPUT.md) |
| 2. Concurrent UDP time server | UDP | 9876 | [Code](Experiment-02-Concurrent-UDP-Time-Server/) · [Output](Experiment-02-Concurrent-UDP-Time-Server/OUTPUT.md) |
| 3. Multi-user TCP chat | TCP | 5000 | [Code](Experiment-03-Multi-User-Chat-Server-TCP/) · [Output](Experiment-03-Multi-User-Chat-Server-TCP/OUTPUT.md) |
| 4. Concurrent TCP file server | TCP | 6000 | [Code](Experiment-04-Concurrent-File-Server-TCP/) · [Output](Experiment-04-Concurrent-File-Server-TCP/OUTPUT.md) |
| 5. TCP matrix classification | TCP | 9002 | [Code](Experiment-05-Matrix-Classification-TCP/) · [Output](Experiment-05-Matrix-Classification-TCP/OUTPUT.md) |

## Run each experiment

Open two terminals in the same experiment folder. Compile both Java files with `javac *.java`, start the server first and then the client. Use a third terminal to demonstrate multiple clients. Stop the running server with Ctrl+C before moving to another experiment (experiments 1 and 2 share port 9876).

### Experiment 1

```bash
cd Experiment-01-UDP-Client-Server
javac UDPServer.java UDPClient.java
# Terminal 1
java UDPServer
# Terminal 2
java UDPClient
```

### Experiment 2

```bash
cd Experiment-02-Concurrent-UDP-Time-Server
javac TimeServer.java TimeClient.java
# Terminal 1
java TimeServer
# Terminal 2
java TimeClient
```

### Experiment 3

```bash
cd Experiment-03-Multi-User-Chat-Server-TCP
javac ChatServer.java ChatClient.java
# Terminal 1
java ChatServer
# Terminal 2
java ChatClient
```

### Experiment 4

```bash
cd Experiment-04-Concurrent-File-Server-TCP
javac FileServer.java FileClient.java
# Terminal 1
java FileServer
# Terminal 2
java FileClient
```

### Experiment 5

```bash
cd Experiment-05-Matrix-Classification-TCP
javac Server.java Client.java
# Terminal 1
java Server
# Terminal 2
java Client
```

## Study order

1 → 2 → 5 → 4 → 3. Learn UDP packet send/receive first, then TCP sockets, text streams and threads. Experiment 5 uses object streams for matrices.

## Notes

- Experiment 1 restores the original individual `sentence.replace()` statements from the lab manual (no `rn` expansion or whole-word matching).
- Experiment 2 uses an independent packet buffer per request.
- Experiment 3 follows the manual with `Vector<ClientHandler>`, a handler constructor, `clients.add(handler)` and `handler.start()`. The broadcast loop is synchronized to prevent concurrent modification. The client supports `exit`. The latest server revision has not been retested.
- Experiment 4 keeps PID and FOUND/NOTFOUND responses; uses FileHandler extends Thread with socket and PID constructor, and the paired client reads until the fixed `<<END>>` sentinel, as required by the lab manual. The sentinel must not appear as a standalone line in the file. Uses a simple `File.isFile()` check, as an exam-friendly alternative to directory validation; `notes.txt` is included. Only use with trusted clients, since requests can access other readable paths. This latest simplification has not been retested.
- Experiment 5 restores the original switch-based matrix generation and three Boolean flags (`upper`, `lower`, `diagonal`), following the lab manual.
- These are trusted local-network lab examples, not production internet-facing services. Do not expose the file server or Java object deserialization to untrusted clients.

Earlier versions of all ten Java files compiled and all five client/server pairs passed local runtime checks. The restored Experiment 1 and 5 versions have not been retested. See each OUTPUT.md for sample or previously captured terminal output. Dynamic output values differ on subsequent runs.
