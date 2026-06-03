package Question3;

public class Course <T> extends Repository{
    T coursename;
    T courseid;

    public Course(Object studentname, Object courses, Object product, T coursename, T courseid) {
        super(studentname, courses, product);
        this.coursename = coursename;
        this.courseid = courseid;
    }

    public T getCoursename() {
        return coursename;
    }

    public void setCoursename(T coursename) {
        this.coursename = coursename;
    }

    public T getCourseid() {
        return courseid;
    }

    public void setCourseid(T courseid) {
        this.courseid = courseid;
    }
}
