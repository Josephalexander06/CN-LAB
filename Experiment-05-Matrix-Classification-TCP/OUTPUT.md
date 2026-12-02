# Output reference

The original Java source was restored from commit `a12db67`. The restored version has not been retested. Earlier output notes below refer to previous implementations and may differ from the original program.

# Previously verified output

Captured from the simplified version with OpenJDK 21. The original code has been restored and these examples illustrate the same matrix types; the restored version has not been rerun. Run the commands in this folder. Dynamic values such as timestamps, ports, PIDs and random matrices will differ.

```bash
javac Server.java Client.java
# Terminal 1 (restart for each request)
java Server
# Terminal 2 (input: 3)
java Client
```

### Lower Triangular Matrix — server

```text
Server waiting for connection...
Client Connected.

Received Matrix:
4 0 0 
32 2 0 
23 28 49 

Matrix Type : Lower Triangular Matrix
```

### Lower Triangular Matrix — client

```text
Enter order of matrix : 
Generated Matrix
4 0 0 
32 2 0 
23 28 49 

Matrix Type : Lower Triangular Matrix
```

### Normal Matrix — server

```text
Server waiting for connection...
Client Connected.

Received Matrix:
41 40 34 
35 31 22 
16 40 41 

Matrix Type : Normal Matrix
```

### Normal Matrix — client

```text
Enter order of matrix : 
Generated Matrix
41 40 34 
35 31 22 
16 40 41 

Matrix Type : Normal Matrix
```

### Upper Triangular Matrix — server

```text
Server waiting for connection...
Client Connected.

Received Matrix:
4 22 29 
0 20 30 
0 0 45 

Matrix Type : Upper Triangular Matrix
```

### Upper Triangular Matrix — client

```text
Enter order of matrix : 
Generated Matrix
4 22 29 
0 20 30 
0 0 45 

Matrix Type : Upper Triangular Matrix
```

### Diagonal Matrix — server

```text
Server waiting for connection...
Client Connected.

Received Matrix:
46 0 0 
0 50 0 
0 0 31 

Matrix Type : Diagonal Matrix
```

### Diagonal Matrix — client

```text
Enter order of matrix : 
Generated Matrix
46 0 0 
0 50 0 
0 0 31 

Matrix Type : Diagonal Matrix
```
