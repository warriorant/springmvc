package hello.springmvc.basic.requestmapping;

import org.springframework.web.bind.annotation.*;

@RestController//return으로 바로 출력할수있음 html특정 view안거치고
@RequestMapping("/mapping/users")//prefix설정해주는거임
public class MappingClassController {


    @GetMapping()
    public String user(){
        return "get users";
    }
    @PostMapping()
    public String adduser(){
        return "post user";
    }

    @GetMapping("/{userId}")
    public String findUser(@PathVariable String userId){
        return "get userId="+userId;
    }
    @PatchMapping("/{userId}")
    public String updateUser(@PathVariable String userId){//파라미터랑 차이점은 / 이후냐 ? 이후냐 차이
        return "update userId="+userId;
    }
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable String userId){
        return "delete user="+userId;
    }

}
