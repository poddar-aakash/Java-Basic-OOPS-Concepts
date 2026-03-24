package oops.concept;

class Student extends Person {
    private int marks;

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    // Method Overriding (Polymorphism)
    public void display() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Marks: " + marks);
    }
}