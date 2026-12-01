# Verified output

Tested with OpenJDK 21.0.12.1 on localhost. Four clients ran concurrently. The PID and request order may differ on another run.

## Compile and run

```bash
javac FileServer.java FileClient.java
# Terminal 1
java FileServer
# Terminal 2 (and additional terminals)
java FileClient
```

Use IP `127.0.0.1` and port `6000`. Request the included `notes.txt` file.

## Server output

```text
File Server Started...
Requested file: ../outside.txt
Requested file: notes.txt
Requested file: notes.txt
Requested file: missing.txt
```

## Client 1 — existing file (notes.txt)

```text
Enter server IP: Enter port: Enter file name: PID:440
File Contents:
Computer Networks Lab
Concurrent programming using sockets and threads.
<<END>>
Last line.
```

## Client 2 — missing file (missing.txt)

```text
Enter server IP: Enter port: Enter file name: PID:440
File not found: missing.txt
```

## Client 3 — outside server directory (../outside.txt)

```text
Enter server IP: Enter port: Enter file name: PID:440
File not found: ../outside.txt
```

## Client 4 — existing file again (notes.txt)

```text
Enter server IP: Enter port: Enter file name: PID:440
File Contents:
Computer Networks Lab
Concurrent programming using sockets and threads.
<<END>>
Last line.
```

Input was piped into the clients during automated testing, so prompts appear together and typed input is not echoed. All four requests passed. The outside file existed during the test but was correctly refused. The literal <<END>> line was transferred without truncation.

## Remember

Server: accept → start thread → read filename → send PID → check file → send lines.

Client: connect → send filename → read PID and status → print remaining lines.
