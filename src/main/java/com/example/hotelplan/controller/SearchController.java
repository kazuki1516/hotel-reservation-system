//同期済み
package com.example.hotelplan.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.hotelplan.entity.HotelPlan;
import com.example.hotelplan.entity.Prefecture;
import com.example.hotelplan.form.SearchForm;
import com.example.hotelplan.security.CustomUserDetails;
import com.example.hotelplan.service.SearchService;

@Controller
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public String showSearchForm(Model model) {
        SearchForm searchForm = new SearchForm();
        List<Prefecture> prefectures = searchService.getPrefectureAll();
        model.addAttribute("prefectures", prefectures);
        model.addAttribute("searchForm", searchForm);
        return "search";
    }

    @GetMapping("/list")
    public String searchHotelPlans(
            SearchForm searchForm,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            Model model) {
        try {
            List<HotelPlan> plans = searchService.searchHotelPlans(searchForm, userDetails.getUserId());
            if (plans.isEmpty()) {
                model.addAttribute("none", "プランが見つかりませんでした。");
            } else {
                model.addAttribute("plans", plans);
                model.addAttribute("searchForm", searchForm);
            }
            return "list";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "チェックイン日をチェックアウト日の前日より前にしてください。");
            return "redirect:/search?error";
        }
    }
}
