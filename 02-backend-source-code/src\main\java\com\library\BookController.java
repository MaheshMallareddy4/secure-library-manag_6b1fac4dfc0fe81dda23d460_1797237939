package com.library;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/books")
public class BookController {
  @GetMapping
  public String listBooks() { return "[]"; }
}
