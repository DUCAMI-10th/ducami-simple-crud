package com.ducami.board.crud.service;

import com.ducami.board.crud.dto.BoardRequestDto;
import com.ducami.board.crud.dto.BoardResponseDto;
import com.ducami.board.crud.entity.Board;
import com.ducami.board.crud.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BoardService {
    private final BoardRepository boardRepository;

    // 글 생성
    @Transactional
    public BoardResponseDto create(BoardRequestDto request) {
        Board board = new Board(request);
        boardRepository.save(board);
        return new BoardResponseDto(board);
    }

    // 모든 글 조회
    public List<BoardResponseDto> findAll() {
        List<Board> boards = boardRepository.findAll();
        return boards.stream()
                .map(BoardResponseDto::new)
                .collect(Collectors.toList());
    }


    // 글 조회
    public BoardResponseDto findOneBoard(Long id) {
        Board board = boardRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("조회 실패")
        );
        return new BoardResponseDto(board);
    }

    // 글 수정
    public Long update(Long id, BoardRequestDto request) {
        Board board = boardRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("조회 실패")
        );
        board.update(request);
        return board.getId();
    }

    // 삭제
    @Transactional
    public Long delete(Long id) {
        boardRepository.deleteById(id);
        return id;
    }

    public Boolean checkPassword(Long id, String inputPassword) {
        Board board = boardRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("조회 실패")
        );
        return board.getPassword().equals(inputPassword);
    }
}
