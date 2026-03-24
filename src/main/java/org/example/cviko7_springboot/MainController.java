package org.example.cviko7_springboot;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class MainController {

    private List<User> users = new ArrayList<>();

    public MainController() {
        users.add(new User("Albedu",true));
        users.add(new User("Balmar"));
        users.add(new User("Celder"));
        users.add(new User("Deril",true));
        users.add(new User("Ember",true));
    }

    @GetMapping ("/")
    public String index(Model model){
        model.addAttribute("users", users);
        return "index";
    }

    @GetMapping("/detail/{id}")  //{dinamicka promena}
    public String detail(@PathVariable("id") int id, Model model){  //definice toho dynamickeho
        model.addAttribute("user", users.get(id));
        return "detail";
    }

    @PostMapping("/detail/{id}")
    public String updateUserName(@PathVariable("id") int id,
                                 @RequestParam Map<String, String> param){
        User user = users.get(id);
        String name = param.get("name");

        if(name != null && !name.isBlank()){
            user.setName(name);

        }

        return "redirect:/detail/" + id;
    }

    @PostMapping("/create-user")
    public String createUser(@RequestParam String name){
        if(name != null && !name.isBlank()){
            users.add(new User(name));
        }
        return "redirect:/";
    }
}
