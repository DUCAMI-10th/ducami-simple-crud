package com.ducami.board.crud.repository;

import com.ducami.board.crud.dto.BoardResponseDto;
import com.ducami.board.crud.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoardRepository extends JpaRepository<Board, Long> {
    List<BoardResponseDto> findAllByOrderByUpdatedAtDesc();
}
