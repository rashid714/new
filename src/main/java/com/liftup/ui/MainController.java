package com.liftup.ui;

import com.liftup.domain.*;
import com.liftup.repo.*;
import com.liftup.service.MatchingService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {
    private final AppUserRepo userRepo; private final DonationRepo donationRepo; private final AidRequestRepo requestRepo; private final MatchingService matchingService;
    public MainController(AppUserRepo u, DonationRepo d, AidRequestRepo r, MatchingService m){ this.userRepo=u; this.donationRepo=d; this.requestRepo=r; this.matchingService=m; }

    @GetMapping("/")
    public String dashboard(Model model){
        model.addAttribute("donorCount", userRepo.findByRole("DONOR").size());
        model.addAttribute("recipientCount", userRepo.findByRole("RECIPIENT").size());
        model.addAttribute("donations", donationRepo.findAll());
        model.addAttribute("requests", requestRepo.findAll());
        model.addAttribute("monthly", matchingService.getMonthlyMatches());
        return "dashboard";
    }

    @GetMapping("/users/new")
    public String newUser(Model model){ model.addAttribute("user", new AppUser()); return "user_form"; }
    @PostMapping("/users")
    public String createUser(@Valid @ModelAttribute("user") AppUser u, BindingResult br){ if (br.hasErrors()) return "user_form"; userRepo.save(u); return "redirect:/"; }

    @GetMapping("/donations/new")
    public String newDonation(Model model){ model.addAttribute("donation", new Donation()); model.addAttribute("donors", userRepo.findByRole("DONOR")); return "donation_form"; }
    @PostMapping("/donations")
    public String createDonation(@Valid @ModelAttribute("donation") Donation d, BindingResult br, Model model){ if (br.hasErrors()){ model.addAttribute("donors", userRepo.findByRole("DONOR")); return "donation_form";} donationRepo.save(d); return "redirect:/"; }

    @GetMapping("/requests/new")
    public String newRequest(Model model){ model.addAttribute("request", new AidRequest()); model.addAttribute("recipients", userRepo.findByRole("RECIPIENT")); return "request_form"; }
    @PostMapping("/requests")
    public String createRequest(@Valid @ModelAttribute("request") AidRequest r, BindingResult br, Model model){ if (br.hasErrors()){ model.addAttribute("recipients", userRepo.findByRole("RECIPIENT")); return "request_form";} requestRepo.save(r); return "redirect:/"; }

    @PostMapping("/match")
    public String match(){ matchingService.autoMatch(); return "redirect:/"; }
}
