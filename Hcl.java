public class Hcl {
    private String name;
    private Integer id;
    private String dept;
    private  Float salary;
    public Hcl(String name, Integer id, String dept, Float salary) {
        this.name = name;
        this.id = id;
        this.dept = dept;
        this.salary = salary;
    }
    public String getName() {
        return name;
    }
    public Integer getId() {
        return id;
    }
    public String getDept() {
        return dept;
    }
    public Float getSalary() {
        return salary;
    }
    @Override
    public String toString() {
        return "Hcl [name=" + name + ", id=" + id + ", dept=" + dept + ", salary=" + salary + "]";
    }
    
}
