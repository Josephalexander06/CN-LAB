# Output reference

The original Java source was restored from commit `a12db67`. The restored version has not been retested. Earlier output notes below refer to previous implementations and may differ from the original program.

# Previous verified output (before file-check simplification)

The previous version was compiled and tested with OpenJDK 21.0.12.1 on localhost. Four clients were launched concurrently.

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

Inputs were piped during previous testing. PID and request order vary. The simplified file check has not been retested.

## Manual alignment

FileHandler extends Thread, constructor receives socket and PID, handler.start() launches each thread. Responses contain PID, FOUND/NOTFOUND, text lines, and the fixed <<END>> marker. Scanner is used instead of BufferedReader for simpler reading. Use only trusted local lab clients: the simplified file check does not restrict requested paths to the server working folder. As in the manual, a standalone <<END>> line is reserved and must not appear in file contents.

Server: accept → handler.start() → read filename → PID → status → text → END → close.

Client: connect → filename → PID → status → read until END → close.
