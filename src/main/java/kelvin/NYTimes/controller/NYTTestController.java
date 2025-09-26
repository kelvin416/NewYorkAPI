package kelvin.NYTimes.controller;

import kelvin.NYTimes.model.Article;
import kelvin.NYTimes.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class NYTTestController {

    @Autowired
    ArticleService articleService;

    @RequestMapping("/nyt/test")
    public List<Article> getMostPopular(){
        return articleService.getMostPopular();
    }
}
