package com.book.book_ms.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.book.book_ms.constant.Message;

@RestController
public class BookController {
	
	@GetMapping("/book")
	public Map<String, Object> getBook(){
		HashMap<String, Object> map= new HashMap<>();
		List<String> of = List.of("Java","Python","Go lang");
		map.put("status", Message.SUCCESS);
		map.put("content", of);
		map.put("statusCode", org.apache.http.HttpStatus.SC_OK);
		return map;
	}

}
