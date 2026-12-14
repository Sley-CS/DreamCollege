public class Department {
    
    private String departmentName;
    private String departmentCode;

    /*______________________DEPARTMENT CONSTRUCTOR___________________________*/
    
    public Department(String departmentName, String departmentCode) {
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    /*______________________DEPARTMENT GETTERS_______________________________*/
    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    /*______ TEST____________ */
    /*
    public static void main(String[] args) {
        // Create a new department
        Department department = new Department(
            "Computer Science", "CS");

        // Print department details
        System.out.println(
            "Department Name: " + department.getDepartmentName());

        System.out.println(
            "Department Code: " + department.getDepartmentCode());
    }
    */
}