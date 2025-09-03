package vko2.kotitehtavat.domain;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller


public class FriendController {

    //luo friend list johon laitat ystavia
    public static List<Friend> friends = new ArrayList<>();

    //static {
      //  friends.add(new Friend("Aku", "Ankka"));
      //  friends.add(new Friend("Iines", "Ankka"));
      //  friends.add(new Friend("Hannu", "Hanhi"));

    //}


    @GetMapping("/frendit")
    public String showFriends(Model model) {
        model.addAttribute("friends", friends);
        return "friends";
    }

    @GetMapping("/addfriend")
    public String addNewFriends(Model model) {
        model.addAttribute("friend", new Friend());
        return "form";
    }

    @PostMapping("/addfriend")
    public String submitForm(@ModelAttribute Friend friend, Model model) {
        friends.add(friend);
        model.addAttribute("friends", friends);
        return "friends";
    }


    @GetMapping("/friendsform")
    public String showFriendsForm(Model model) {
        model.addAttribute("friends", friends);
        model.addAttribute("friend", new Friend());
        return "friendsform";
    }

    @PostMapping("/friendsform")
    public String submitFriendsForm(@ModelAttribute Friend friend, Model model) {
        friends.add(friend);
        model.addAttribute("friends", friends);
        model.addAttribute("friend", new Friend());
        return "friendsform";
    }

}
