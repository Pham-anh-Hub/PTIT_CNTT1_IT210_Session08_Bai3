package org.example.ptit_cntt1_it210_session08_bai3.controller;


import jakarta.validation.Valid;
import org.example.ptit_cntt1_it210_session08_bai3.dto.WithDrawDTO;
import org.example.ptit_cntt1_it210_session08_bai3.model.WithDraw;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("")
public class WithdrawController {

    public List<WithDraw> withDraws = new ArrayList<>();


    @GetMapping("/withdraw-form")
    public String formWithDraw(
            Model model
    ){
        model.addAttribute("withdrawDTO", new WithDrawDTO());
        return "withdraw-form";

    }

    @PostMapping("/input-withdraw")
    public String getWithDraw(
        @Valid @ModelAttribute(name = "withdrawDTO") WithDrawDTO withDrawDTO,
        BindingResult bindingResult,
        Model model
        ){
        if (bindingResult.hasErrors()){
            return "withdraw-form";
        }

        WithDraw withDraw = withDraws.stream().max(Comparator.comparingLong(WithDraw::getId)).orElse(null);
        Long withDrawId = withDraw == null ? 1 : withDraw.getId() + 1;

        WithDraw newWithDraw = new WithDraw(
                withDrawId,
                withDrawDTO.getWithDraw()
        );

        withDraws.add(newWithDraw);
        return "redirect:/";

    }
}
