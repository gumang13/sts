package com.member.DTO;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MemberDTO {
   
	private Long id;
    private String name;
    private Integer age;
    private String email;
    private LocalDateTime createdAt;
}
