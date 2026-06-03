package Question1;

class Container<T> {
    T studentname;
    Integer age;

    public Container(T studentname, Integer age) {
        this.studentname = studentname;
        this.age = age;
    }

    public T getStudentname() {
        return studentname;
    }

    public void setStudentname(T studentname) {
        this.studentname = studentname;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
    public void displayInfo() {
        System.out.println("Student Name: " + studentname);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Container<String> student1 =new Container<>("Cynthia",30);
        Container<String> student2 =new Container<>("rosine",31);
        Container<String> student3 =new Container<>("Kamana",40);

        student1.displayInfo();
        System.out.println();

        student2.displayInfo();
        System.out.println();

        student3.displayInfo();


    }




}
