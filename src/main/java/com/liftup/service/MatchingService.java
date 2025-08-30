package com.liftup.service;

import com.liftup.domain.*;
import com.liftup.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

@Service
public class MatchingService {
    private final DonationRepo donationRepo;
    private final AidRequestRepo requestRepo;

    private final int[] monthlyMatches = new int[12];

    public MatchingService(DonationRepo donationRepo, AidRequestRepo requestRepo){
        this.donationRepo = donationRepo; this.requestRepo = requestRepo;
    }

    @Transactional
    public int autoMatch(){
        int created = 0;
        List<AidRequest> requests = requestRepo.findAll();
        List<Donation> donations = donationRepo.findAll();
        for (AidRequest r : requests){
            int need = r.getRemaining();
            if (need<=0) continue;
            for (Donation d : donations){
                if (need<=0) break;
                if (!Objects.equals(d.getCategory(), r.getCategory())) continue;
                int avail = d.getRemaining();
                if (avail<=0) continue;
                int take = Math.min(avail, need);
                d.setMatchedQty(d.getMatchedQty()+take);
                r.setFulfilledQty(r.getFulfilledQty()+take);
                created++;
                need -= take;
                monthlyMatches[LocalDate.now().getMonthValue()-1] += take;
            }
        }
        return created;
    }

    public int[] getMonthlyMatches(){ return monthlyMatches; }
}
