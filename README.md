# tic-tac-toe

This is a simple desktop multithread <a href="https://8thlight.com/blog/uncle-bob/2012/08/13/the-clean-architecture.html">Tic-tac-toe</a> 
game made with programming language Java. The objective of it was to attend a required project
of <a href="https://en.wikipedia.org/wiki/Distributed_computing">Distributed Computing</a>
class in college.
The main requirement was to used only sockets to make communication with client and server.

## Features

<dl>
  <dt>Networking</dt>
  <dd>
    This project uses <a href="https://docs.oracle.com/javase/21/docs/api/java.base/java/net/Socket.html">Socket</a>(TCP API) from <a href="https://docs.oracle.com/javase/21/docs/api/java.base/java/net/package-summary.html">java.net</a> library.
  </dd>
  <dt>Threads</dt>
  <dd>
    Uses <a href="https://docs.oracle.com/javase/21/docs/api/java.base/java/lang/Thread.html">Thread</a> for continuos 
    execution of GUI and communication between server and client.
  </dd>
</dl>

## Preview
<img src="https://user-images.githubusercontent.com/56937223/204035798-132e5e29-993f-4649-8e79-a66fa29e53c5.png" width="45%"></img> 
<img src="https://user-images.githubusercontent.com/56937223/204036086-2f4802e1-708a-4943-a3fe-414b1451900b.png" width="45%"></img> 

## Requirements

- [SDKMAN](https://sdkman.io/) (recommended for managing Java and Ant)
- Java 21 LTS (Temurin)
- Apache Ant

### Installing requirements with SDKMAN

```bash
# Install SDKMAN (if not installed)
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"

# Install Java 21 and Ant
sdk install java 21.0.11-tem
sdk install ant
```

## Quick start

1. Clone the repository:
```bash
git clone https://github.com/matheusfcorocher/tic-tac-toe.git
cd tic-tac-toe
```

2. Make sure Java 21 is active:
```bash
sdk use java 21.0.11-tem
```

3. Open two terminal windows in the project folder.

4. In the first terminal, start the server:
```bash
ant run-server
```

5. In the second terminal, start the client:
```bash
ant run-client
```

6. On the server window, click **Iniciar** to start the server.

7. On the client window, enter the server address and click **Conectar**.

8. Open a second client (repeat step 5) for the second player.

9. Have fun!

> **Note:** Always start the server before connecting clients.
