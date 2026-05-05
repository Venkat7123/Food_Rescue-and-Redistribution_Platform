package com.food.backend.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.backend.Common.Role;
import com.food.backend.DTO.MatchDTO;
import com.food.backend.Entity.Food;
import com.food.backend.Entity.Match;
import com.food.backend.Entity.Org;
import com.food.backend.Entity.Users;
import com.food.backend.Entity.Receiptent;
import com.food.backend.Repository.FoodRepo;
import com.food.backend.Repository.MatchRepo;
import com.food.backend.Repository.OrgRepo;
import com.food.backend.Repository.ReceiptantRepo;
import com.food.backend.Repository.UserRepo;

@Service
public class MatchService {
    @Autowired
    private MatchRepo matchRepo;

    @Autowired
    private OrgService orgService;
    
    @Autowired
    private UsersService usersService;

    @Autowired
    private ReceiptantService receiptantService;

    @Autowired
    private OrgRepo orgRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ReceiptantRepo receiptantRepo;

    @Autowired
    private FoodRepo foodRepo;

    public MatchDTO getMatchByOrgPhone(Long phone) {
        Match match = matchRepo.findByOrgPhone(phone).orElse(null);

        if (match == null) {
            return null;
        }

        MatchDTO dto = new MatchDTO();
        dto.setOrgs(match.getOrgs());
        dto.setReceiptents(match.getReceiptents());
        dto.setFoodItems(match.getFoodItems());
        dto.setUsers(match.getUsers());
        return dto;
    }

    public void saveMatch(MatchDTO dto) {
        if (dto.getOrgs() == null || dto.getOrgs().isEmpty()) {
            return;
        }
        if (dto.getReceiptents() == null || dto.getReceiptents().isEmpty()) {
            return;
        }

        Long phone = dto.getOrgs().get(0).getPhone();
        Org org = orgService.getOrgforMatch(phone);
        if (org == null) {
            return;
        }

        List<Users> users = usersService.getAllUsersforMatch();
        Receiptent receiptant = receiptantService.getReceiptantsforMatch(dto.getReceiptents().get(0).getPhone());
        if (receiptant == null) {
            return;
        }

        List<Users> matchedUsers = new ArrayList<>();
        for(Users user : users) {
            if (user.getRole() == Role.VOLUNTEER
                    && user.getOrganization() != null
                    && user.getOrganization().getAddress() != null
                    && user.getOrganization().getAddress().equals(receiptant.getAddress())) {
                matchedUsers.add(user);
            }
        }

        if (matchedUsers.isEmpty()) {
            return;
        }

        Match match = matchRepo.save(new Match());

        org.setMatching(match);
        orgRepo.save(org);

        for (Users user : matchedUsers) {
            user.setMatching(match);
            userRepo.save(user);
        }

        if (dto.getFoodItems() != null) {
            for (Food food : dto.getFoodItems()) {
                food.setMatching(match);
                foodRepo.save(food);
            }
        }

        receiptant.setMatch(match);
        receiptantRepo.save(receiptant);
    }
}
