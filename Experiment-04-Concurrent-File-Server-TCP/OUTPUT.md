# Verified output

Executed locally with OpenJDK 21. Run the commands in this folder. Dynamic values such as timestamps, ports, PIDs and random matrices will differ.

```bash
javac FileServer.java FileClient.java
# Terminal 1
java FileServer
# Terminal 2 (input: 127.0.0.1, 6000, notes.txt)
java FileClient
```

### Server

```text
Concurrent File Server Started on port 6000 (PID: 828)
Requested file: ../test.py
Requested file: notes.txt
Requested file: missing.txt
```

### Existing file: notes.txt

```text
Enter server IP address: Enter server port number: Enter the name of the file to request: Response from server (PID:828)
----- File Contents -----
Computer Networks Lab
Concurrent programming using sockets and threads.
<<END>>
Last line.
```

### Missing file: missing.txt

```text
Enter server IP address: Enter server port number: Enter the name of the file to request: Response from server (PID:828)
Requested file "missing.txt" does not exist on the server.
```

### Outside server folder: ../test.py

```text
Enter server IP address: Enter server port number: Enter the name of the file to request: Response from server (PID:828)
Requested file "../test.py" does not exist on the server.
```
