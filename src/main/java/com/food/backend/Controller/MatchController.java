package com.food.backend.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.backend.DTO.MatchDTO;
import com.food.backend.Service.MatchService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/match")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @GetMapping("/{phone}")
    public MatchDTO getMatchByOrgPhone(@PathVariable Long phone) {
        return matchService.getMatchByOrgPhone(phone);
    }

    @PostMapping("/add")
    public String addMatch(@RequestBody MatchDTO dto) {
        matchService.saveMatch(dto);
        return "Added";
    }
}
