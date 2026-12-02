# Previously verified output

Captured from the previous implementation with OpenJDK 21. The updated Vector implementation has not been retested; the expected interaction remains the same. Run the commands in this folder. Dynamic values such as timestamps, ports, PIDs and random matrices will differ.

```bash
javac ChatServer.java ChatClient.java
# Terminal 1
java ChatServer
# Terminals 2 and 3
java ChatClient
# Type exit to disconnect
```

### Server

```text
Chat Server Started...
New client connected
New client connected
```

### Alice (inputs: Alice, Hi Bob, exit)

```text
Enter your name: Bob joined the chat
Bob: Hello Alice
Bob left the chat
```

### Bob (inputs: Bob, Hello Alice, exit)

```text
Enter your name: Alice: Hi Bob
```
