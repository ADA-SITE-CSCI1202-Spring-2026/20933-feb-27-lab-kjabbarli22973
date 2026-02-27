class Teacher extends Person {
    private String department;
    private String[] courses;

    // Constructor
    public Teacher(String firstName, String lastName, String gender,
                   String department, String[] courses) {
        super(firstName, lastName, gender); // Person-dan gələnlər
        this.department = department;
        this.courses = courses;
    }

    // Getters
    public String getDepartment() {
        return department;
    }

    public String[] getCourses() {
        return courses;
    }

    // Setters
    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String[] courses) {
        this.courses = courses;
    }

    // toString
    public String toString() {
        String courseList = "";
        for (int i = 0; i < courses.length; i++) {
            courseList += courses[i] + " ";
        }
        return super.toString() + " | Department: " + department +
               " | Courses: " + courseList;
    }

    // equals
    public boolean equals(Teacher t) {
        if (!super.equals(t)) return false;

        if (!this.department.equals(t.department)) return false;

        if (this.courses.length != t.courses.length) return false;

        for (int i = 0; i < courses.length; i++) {
            if (!this.courses[i].equals(t.courses[i])) {
                return false;
            }
        }

        return true;
    }
}