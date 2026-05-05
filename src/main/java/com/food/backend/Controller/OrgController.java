package com.food.backend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.backend.DTO.OrgDTO;
import com.food.backend.Service.OrgService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/org")
public class OrgController {
    @Autowired
    private OrgService orgService;

    @GetMapping
    public List<OrgDTO> getAllOrgs() {
        return orgService.getAllOrgs();
    }

    @GetMapping("/{phone}")
    public OrgDTO getOrgByPhone(@PathVariable Long phone) {
        return orgService.getOrgByPhone(phone);
    }

    @PostMapping("/add")
    public String addOrg(@RequestBody OrgDTO org) {
        orgService.saveOrg(org);
        return "Added";
    }
    
}
