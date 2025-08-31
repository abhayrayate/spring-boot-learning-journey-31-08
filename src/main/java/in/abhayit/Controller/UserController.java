package in.abhayit.Controller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.abhayit.Entity.Kids;
import in.abhayit.Formbinding.User;
import in.abhayit.Repository.KidRepository;

@Controller
public class UserController {
	
	@Autowired
	private KidRepository kidrepo;

	@GetMapping("/")
	public String Loadform()
	{
	
		return "index";
	}
	
	@PostMapping("/register")
	public String submitFormDetails(User user, Model model)
	{
		System.out.println(user);
		Kids kid = new Kids();
		BeanUtils.copyProperties(user, kid);
		kidrepo.save(kid);
		model.addAttribute("msg","Data Submitted SuccessFully");
		return "index";
	}
	
}
