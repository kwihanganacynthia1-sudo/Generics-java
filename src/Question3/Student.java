package Question3;

public class Student <T> extends Repository{
    T name;
    Integer age;

    public Student(Object studentname, Object courses, Object product, T name, Integer age) {

        super(studentname, courses, product);
        this.name = name;
        this.age = age;
    }

    public T getName() {
        return name;
    }

    public void setName(T name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

}
