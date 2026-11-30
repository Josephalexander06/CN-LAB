# Verified output

Executed locally with OpenJDK 21. Run the commands in this folder. Dynamic values such as timestamps, ports, PIDs and random matrices will differ.

```bash
javac TimeServer.java TimeClient.java
# Terminal 1
java TimeServer
# Terminals 2–5 (input: 127.0.0.1, 9876)
java TimeClient
```

### Server (4 concurrent requests)

```text
Concurrent UDP Time Server Started...
Time sent to /127.0.0.1:48769 -> Mon Nov 30 02:42:54 UTC 2026
Time sent to /127.0.0.1:55774 -> Mon Nov 30 02:42:54 UTC 2026
Time sent to /127.0.0.1:41544 -> Mon Nov 30 02:42:54 UTC 2026
Time sent to /127.0.0.1:44679 -> Mon Nov 30 02:42:54 UTC 2026
```

### Client 1

```text
Enter server IP address: Enter server port number: Time received from server: Mon Nov 30 02:42:54 UTC 2026
```

### Client 2

```text
Enter server IP address: Enter server port number: Time received from server: Mon Nov 30 02:42:54 UTC 2026
```

### Client 3

```text
Enter server IP address: Enter server port number: Time received from server: Mon Nov 30 02:42:54 UTC 2026
```

### Client 4

```text
Enter server IP address: Enter server port number: Time received from server: Mon Nov 30 02:42:54 UTC 2026
```
