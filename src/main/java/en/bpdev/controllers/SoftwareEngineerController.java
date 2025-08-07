package en.bpdev.controllers;

import en.bpdev.entities.SoftwareEngineer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("ap1/v1/software-engineer")
public class SoftwareEngineerController {

    @GetMapping
    public List<SoftwareEngineer> getSoftwareEngineers() {
        return List.of(
                new SoftwareEngineer(1, "Robert", " Js, node, react, tailwindcss"),
                new SoftwareEngineer(2, "carl", " Java")
        );
    }
}
