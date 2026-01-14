class Student {

    static String college = "SPPU";
    int roll;

    Student(int r) {
        roll = r;
    }

    void display() {
        System.out.println("Roll No: " + roll + "  College: " + college);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101);
        Student s2 = new Student(102);
        Student s3 = new Student(103);

        s1.display();
        s2.display();
        s3.display();
    }
}
