package winich_careers_api.com.winichfarms.careers.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootRedirectController {

    // Redirects root and /swagger-ui.html to the custom Swagger UI page without the topbar
    @GetMapping({"/", "/swagger-ui.html"})
    public String redirectToSwagger() {
        return "redirect:/swagger-custom.html";
    }
}
