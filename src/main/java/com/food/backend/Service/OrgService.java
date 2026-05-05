package com.food.backend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.backend.DTO.OrgDTO;
import com.food.backend.Entity.Org;
import com.food.backend.Repository.OrgRepo;

@Service
public class OrgService {

    @Autowired
    private OrgRepo orgRepo;

    public void saveOrg(OrgDTO dto) {
        Org org = new Org();

        org.setAddress(dto.getAddress());
        org.setHeadName(dto.getHeadName());
        org.setName(dto.getName());
        org.setPhone(dto.getPhone());
        orgRepo.save(org);
    }

    public List<OrgDTO> getAllOrgs() {
        List<Org> orgs = orgRepo.findAll();

        List<OrgDTO> orgDTOs = orgs.stream().map(org -> {
            OrgDTO dto = new OrgDTO();
            dto.setAddress(org.getAddress());
            dto.setHeadName(org.getHeadName());
            dto.setName(org.getName());
            dto.setPhone(org.getPhone());
            return dto;
        }).toList();

        return orgDTOs;
    }

    public OrgDTO getOrgByPhone(Long phone) {
        Org org = orgRepo.findByPhone(phone).orElse(null);

        if (org == null) {
            return null;
        }

        OrgDTO dto = new OrgDTO();
        dto.setAddress(org.getAddress());
        dto.setHeadName(org.getHeadName());
        dto.setName(org.getName());
        dto.setPhone(org.getPhone());
        return dto;
    }

    public Org getOrgforMatch(Long phone){
        return orgRepo.findByPhone(phone).orElse(null);
    }
}
