public class Chef extends Staff {
    private String spec;

    public Chef(int id, String name, String dept, String spec) {
        super(id, name, dept);
        this.spec = spec;
    }

    public String getSpecialization() { return spec; }
    public void setSpecialization(String spec) { this.spec = spec; }

    @Override
    public void performDuty() {
        System.out.println("Chef " + name + " is preparing food (Specialty: " + spec + ")");
    }

    public void prepareFood(MenuItem item) {
        System.out.println("Chef " + name + " is preparing " + item.getItemName() + " (Specialty: " + spec + ")");
    }

    public void displayChef() {
        displayStaff();
        System.out.println("Specialization: " + spec);
    }
}