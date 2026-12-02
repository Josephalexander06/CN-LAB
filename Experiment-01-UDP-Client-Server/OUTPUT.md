# Output reference

The original Java source was restored from commit `a12db67`. The restored version has not been retested. Earlier output notes below refer to previous implementations and may differ from the original program.

# Sample output (original version restored)

The original source was restored from commit a12db67. The following is an expected example, not a fresh execution result.

```bash
javac UDPServer.java UDPClient.java
# Terminal 1
java UDPServer
# Terminal 2
java UDPClient
```

Server:

```text
Server Started...
Received: tbh idk what to do atm
Translation Sent.
```

Client:

```text
Enter a sentence: tbh idk what to do atm

Translated Sentence:
to be honest I don't know what to do at the moment
```

The original code uses individual String.replace calls. It does not expand rn and may replace abbreviations inside other words. Restart the server for each request.
