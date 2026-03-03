package com.member.DTO;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardDTO {
       private long id;
       private String title;
       private String text;
       private String writer;
       private LocalDate createdAt;
}
