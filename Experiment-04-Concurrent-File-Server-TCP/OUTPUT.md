# Verified output

Compiled and tested with OpenJDK 21.0.12.1 on localhost. Four clients were launched concurrently.

## Compile and run

```bash
javac FileServer.java FileClient.java
# Terminal 1
java FileServer
# Terminal 2 and additional terminals
java FileClient
```

Enter IP 127.0.0.1, port 6000 and a filename (notes.txt or missing.txt).

## Server output

```text
Server Started. PID: 741
Requested file: notes.txt
Requested file: missing.txt
Requested file: ../outside.txt
Requested file: notes.txt
```

## Existing file (two clients returned this output)

```text
Enter server IP: Enter port: Enter file name: PID:741
File Contents:
Computer Networks Lab
Concurrent programming using sockets and threads.
```

## Missing file

```text
Enter server IP: Enter port: Enter file name: PID:741
File not found: missing.txt
```

## Outside-folder request

```text
Enter server IP: Enter port: Enter file name: PID:741
File not found: ../outside.txt
```

Inputs were piped during testing, so prompts appear together. PID and request order vary. The outside-folder request was refused; the test did not establish whether that outside file existed.

## Manual alignment

FileHandler extends Thread, constructor receives socket and PID, handler.start() launches each thread. Responses contain PID, FOUND/NOTFOUND, text lines, and the fixed <<END>> marker. Scanner is used instead of BufferedReader for simpler reading. Files must be directly inside the server working folder. As in the manual, a standalone <<END>> line is reserved and must not appear in file contents.

Server: accept → handler.start() → read filename → PID → status → text → END → close.

Client: connect → filename → PID → status → read until END → close.
