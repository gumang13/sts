package com.member.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.member.DTO.MemberDTO;

@Mapper
public interface MemberRepository {
        
	public void save(MemberDTO memberDTO);
	
	public List<MemberDTO> selectAll();
}
