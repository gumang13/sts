package com.member.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.member.DTO.BoardDTO;

@Mapper
public interface BoardRepository {
        public void insert(BoardDTO boardDTO);
        
        public List<BoardDTO> selectAll();
        
        public BoardDTO selectById(Long id);
        	
        
}
