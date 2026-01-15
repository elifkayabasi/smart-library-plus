package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String department;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Loan> loans = new ArrayList<>();

    public Student() {}

    public Student(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public List<Loan> getLoans() { return loans; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
}
