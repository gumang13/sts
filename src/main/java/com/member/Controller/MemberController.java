package com.member.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.book.Entity.User;
import com.member.DTO.MemberDTO;
import com.member.Repository.MemberRepository;

@Controller
public class MemberController {
	
	
	@Autowired
	MemberRepository memberRepository;
	
	@GetMapping("/member/show")
	public String show(Model model) {
         List<MemberDTO> list=memberRepository.selectAll();
		 
		 model.addAttribute("list",list);
		
		return"member/show";
	}
	
	@GetMapping("/member/add")
	public String joinSave( MemberDTO memberDTO) {
	     memberRepository.save(memberDTO);
	          
	    
	     
	     return "redirect:/member/form";     // 회원가입 처리후 보여줄 페이지 주소
		// redirect: 여기 뒤에는 주소만 작성
	}

	@GetMapping("/member/form")
     public String main(Model model) {
		model.addAttribute("memberInfo",new MemberDTO());
		
		  
		
		return "member/form";
	}
	
	
	
}
