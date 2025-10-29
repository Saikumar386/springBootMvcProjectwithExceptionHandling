package com.nit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nit.entity.manager;
import com.nit.service.IMangService;
@Controller
public class controllerOperations {
    @Autowired
	private IMangService ims;
    
    @GetMapping("/")
    public String ShowHomePage()
    {
    	return "welcome";
    }
    @GetMapping("/report")
    public String SaveData(@ModelAttribute("manager")manager man)
    {
    	System.out.println("manager data register");
    	return "register_data";
    }
    @PostMapping("/data")
    public String registerdata(@ModelAttribute("manager") manager man,Map<String,Object>map)
    {
    String res=ims.SaveData(man);
    map.put("result", res);
    System.out.println("register successfully");
   List<manager>list= ims.showallData();
   map.put("resultmang", list);
    return "show_Data";
    }
    @GetMapping("/show")
    public String ShowAllData(Map<String,Object>map)
    {
    	 List<manager>list= ims.showallData();
    	   map.put("resultmang", list);
    	   return "show_mana";
    }
    @GetMapping("/edit")
    public String updateData(@ModelAttribute("manager") manager mang,@RequestParam("no")Integer id)
    {
    	System.out.println("=======");
    	manager man=ims.findData(id);
    	BeanUtils.copyProperties(man, mang);
    	System.out.println("-----");
    	return "update_data";
    }
    @PostMapping("/edit")
    public String managerDataUpdate(@ModelAttribute("manager") manager mang,RedirectAttributes attr)
    {
    	String res=ims.SaveData(mang);
    	attr.addFlashAttribute("result",res);
    	return "redirect:show";
    }
    @GetMapping("/delete")
    public String deleteData(@ModelAttribute("manager")manager man,@RequestParam("no")Integer id,RedirectAttributes attr,Map<String,Object>map)
    {
    	String del=ims.DeleteData(id);
    	map.put("msg", del);
    	System.out.println("deleted successfully");
    	return "delete_data";
    }
}
