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

- Experiments 1, 3, 4 and 5 use the exact original Java source from commit `a12db67`.
- Experiment 2 retains its current simplified implementation unchanged.
- The restored programs have not been retested. Output notes may refer to earlier implementations.
- Use these educational programs only in trusted lab environments.
