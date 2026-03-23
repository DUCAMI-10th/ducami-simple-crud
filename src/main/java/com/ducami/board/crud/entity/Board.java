package com.ducami.board.crud.entity;

import com.ducami.board.crud.dto.BoardRequestDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "tb_users")
public class Board extends Timestamped{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private String password;

    // request dto에서 정보를 가져와 Entity를 생성
    public Board(BoardRequestDto request) {
        this.title = request.getTitle();
        this.content = request.getContent();
        this.password = request.getPassword();
    }

    // 업데이트 메소드
    public void update(BoardRequestDto request) {
        this.title = request.getTitle();
        this.content = request.getContent();
        this.password = request.getPassword();
    }
}
