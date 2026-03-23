package com.ducami.board.crud.controller;

import com.ducami.board.crud.dto.BoardRequestDto;
import com.ducami.board.crud.dto.BoardResponseDto;
import com.ducami.board.crud.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;

    @PostMapping
    public ResponseEntity<BoardResponseDto> create(@RequestBody BoardRequestDto request) {
        BoardResponseDto response = boardService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<BoardResponseDto>> findAll() {
        List<BoardResponseDto> response = boardService.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardResponseDto> findOne(@PathVariable Long id) {
        BoardResponseDto response = boardService.findOneBoard(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Long> update(@PathVariable Long id, @RequestBody BoardRequestDto request) {
        return ResponseEntity.ok(
                boardService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Long> update(@PathVariable Long id) {
        return ResponseEntity.ok(
                boardService.delete(id)
        );
    }

    @GetMapping("/{id}/check/{inputPassword}")
    public ResponseEntity<Boolean> checkPassword(@PathVariable Long id, @PathVariable String inputPassword) {
        return ResponseEntity.ok(
                boardService.checkPassword(id, inputPassword)
        );
    }
}
