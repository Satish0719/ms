package com.book.book_ms.service;

import org.springframework.stereotype.Service;

import com.book.book_ms.model.User;


@Service
public interface UserService {

	User addUser(User user);
}
