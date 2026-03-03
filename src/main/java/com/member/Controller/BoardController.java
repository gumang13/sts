package com.member.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.member.DTO.BoardDTO;
import com.member.Repository.BoardRepository;

@Controller
public class BoardController {
              
	@Autowired
	BoardRepository boardRepository;
	
	@GetMapping("/selectOne")
	public String selectOne(@RequestParam("id") Long id,Model model,RedirectAttributes rttr) {
		BoardDTO board = (BoardDTO) boardRepository.selectById(id);
		if(board==null) {
			rttr.addFlashAttribute("msg", "잘못된 게시글 접근입니다.");
	        return "redirect:/List"; // 목록 페이지로 튕겨내기
	    }
		
		model.addAttribute("board", board);
		
		return "board/selectOne";
	}
	@GetMapping("/List")
	public String blist(Model model){
		List<BoardDTO> list= boardRepository.selectAll();
		if(list.isEmpty() || list==null) {	model.addAttribute("msg","조회된 게시물이 없습니다");				}
		else {		model.addAttribute("list",list);		}
		return "/board/selectList";
	}
	
	
	@PostMapping("/insert")
	public String insertt(BoardDTO boardDTO) {
          boardRepository.insert(boardDTO);
           
		
		return "redirect:/insert";
	}
	
	@GetMapping("/insert")
	public String insert(Model model) {
	    model.addAttribute("boardDTO",new BoardDTO());	
		
		return "board/insert";
	}
}
