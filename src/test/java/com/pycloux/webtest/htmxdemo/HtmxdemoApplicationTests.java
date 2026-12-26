package com.pycloux.webtest.htmxdemo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class HtmxdemoApplicationTests {

	@LocalServerPort
	private int port;

	@Test
	void contextLoads() {
	}

	@Test
	void calculatorPageConnectsBothEventStreamsWithSseExtension() throws Exception {
		var request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/")).build();
		try (var client = HttpClient.newHttpClient()) {
			var response = client.send(request, HttpResponse.BodyHandlers.ofString());
			assertThat(response.statusCode()).isEqualTo(200);
			assertThat(response.body())
				.contains("hx-ext=\"sse\" sse-connect=\"/time_of_day\" sse-swap=\"message\"")
				.contains("hx-ext=\"sse\" sse-connect=\"/last_equals_pressed\" sse-swap=\"message\"")
				.contains("htmx-ext-sse@")
				.doesNotContain("hx-sse=");
			assertThat(response.body().indexOf("htmx.min.js"))
				.isGreaterThanOrEqualTo(0)
				.isLessThan(response.body().indexOf("htmx-ext-sse@"));
		}
	}

}
