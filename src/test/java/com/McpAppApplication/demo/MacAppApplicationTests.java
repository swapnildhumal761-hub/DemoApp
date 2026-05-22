package com.McpAppApplication.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;

@SpringBootTest
class MacAppApplicationTests {

	@Autowired
	private RestTemplate restTemplate;

	@Test
	void RestTemplateTest() {
		System.out.println("RestTemplateTest");
		Post post = this.restTemplate.getForObject("https://jsonplaceholder.typicode.com/post/8", Post.class);
		System.out.println(post);
		restTemplate.getForObject("https://jsonplaceholder.typicode.com/post/8", String.class);
	}

	@Test
	public void RestTemplatePost(Post post) {
		post.setId(1);
		post.setUserId(1234);
		post.setBody("This is a test");
		post.setTitle("Hello World");
		Post post1 = restTemplate.postForObject("https://localhost:8080", post, Post.class);
		System.out.println(post1);
		restTemplate.postForEntity("https://localhost:8080", post1,String.class);
	}

}
