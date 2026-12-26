# HTMX calculator tutorial

This project is a small tutorial demonstrating [HTMX](https://htmx.org/) with a
server-side calculator. The browser sends button presses to a Java application;
Spring Boot performs the calculations and returns updates without reloading the
page. Thymeleaf renders the initial HTML, and HTMX handles the interactions
without custom client-side JavaScript.

## What you'll learn

- **Partial page updates:** calculator buttons use `hx-get` to call server
  endpoints and `hx-target` to replace the calculator display with the response.
- **Request feedback:** `hx-indicator` shows a spinner while a request is in
  progress.
- **Server-sent events (SSE):** the HTMX SSE extension connects to server
  streams using `hx-ext`, `sse-connect`, and `sse-swap`. The clock updates
  periodically, and the last equals value updates when `=` is pressed.

The calculator state is scoped to the browser session. The last equals event
stream is shared across connected clients, so another user's result can appear.
The HTMX, SSE extension, and Bootstrap assets are loaded from a CDN, so the
browser needs internet access.

## Run locally

Install Java Development Kit 27, then run:

```sh
./gradlew bootRun
```

Open http://localhost:8080. Press Ctrl+C to stop the application.

## Run with Docker

With Docker installed and its daemon running, build the image (which also runs
the tests) and start the application:

```sh
./docker-build.sh
./docker-run.sh
```

Open http://localhost:8080 and press Ctrl+C to stop the container. The
application is exposed only on the local machine.

## Explore the tutorial

1. Press calculator buttons and watch the display update without a page reload.
   The clock updates automatically; press `=` to publish the last equals value.
2. Read `src/main/resources/templates/calculator.html` to see the HTMX
   attributes, and `src/main/resources/templates/main.html` to see how HTMX and
   its SSE extension are loaded.
3. Follow the endpoints in
   `src/main/java/com/pycloux/webtest/htmxdemo/controller/MainController.java`
   to see how button responses and SSE streams are produced.

For more details, see the [HTMX documentation](https://htmx.org/docs/) and
the [SSE extension documentation](https://htmx.org/extensions/sse/).
