# htmxdemo
A simple web calculator to demonstrate HTMX.
See https://github.com/bigskysoftware/htmx

## Requirements

Java Development Kit 27+

## Run

Command line:
```
./gradlew bootRun
```

Open a browser to : http://localhost:8080

## Run with Docker

With Docker installed and its daemon running, build the image (which also runs
the tests) and start the application:

```sh
./docker-build.sh
./docker-run.sh
```

Open http://localhost:8080 and press Ctrl+C to stop the container. The
application is exposed only on the local machine.

