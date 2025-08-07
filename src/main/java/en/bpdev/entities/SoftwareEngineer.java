package en.bpdev.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SoftwareEngineer {
    private int id;
    private String name;
    private String techStack;


}
