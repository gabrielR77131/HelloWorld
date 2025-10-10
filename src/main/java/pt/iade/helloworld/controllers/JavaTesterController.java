package pt.iade.helloworld.controllers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping(path="/api/java/tester")
public class JavaTesterController {
    private Logger logger = LoggerFactory.getLogger(JavaTesterController.class);

    @GetMapping(path = "/author", produces = MediaType.APPLICATION_JSON_VALUE)
    public String getAuthor() {
        logger.info("Sending the author of this code");
        String name = "Gabriel Rezende";
        int number = 20240343;
        String nationality = "Japanese";
        boolean isFootballFan = true;
        String favoriteClub = "Porto";

        String res = "";

        res += "Done by " + name + " with number " + number + ".\n";
        res += "I am " + nationality + " and ";
        if (isFootballFan) {
            res += "I am a fan of football.\n";
            res += "My favorite club is " + favoriteClub + ".\n";
        } else {
            res += "I am not a fan of football.\n";
        }
        return res;
    
    }
}