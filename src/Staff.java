public abstract class Staff {
    protected int id;
    protected String name;
    protected String dept;

    public Staff(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }

    public abstract void performDuty();

    public int getEmployeeID() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return dept; }

    public void displayStaff() {
        System.out.println("ID: " + id + " | Name: " + name + " | Dept: " + dept);
    }
}