package oauth2.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class GreetController {

    @GetMapping("/hello")
    public String hello() {
        return "hello ahmad";
    }

    @GetMapping("/session")
    public Map<String, Object> sessionInfo(HttpSession session) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", session.getId());
        map.put("creationTime", session.getCreationTime());
        map.put("lastAccessedTime", session.getLastAccessedTime());
        return map;
    }

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal OAuth2User principal) {
        return principal.getAttributes();
    }

}
