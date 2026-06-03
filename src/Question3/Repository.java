package Question3;




public class Repository <T>{
    T studentname;
    T courses;
    T product;

    public Repository(T studentname, T courses, T product) {
        this.studentname = studentname;
        this.courses = courses;
        this.product = product;
    }

    public T getStudentname() {
        return studentname;
    }

    public void setStudentname(T studentname) {
        this.studentname = studentname;
    }

    public T getCourses() {
        return courses;
    }

    public void setCourses(T courses) {
        this.courses = courses;
    }

    public T getProduct() {
        return product;
    }

    public void setProduct(T product) {
        this.product = product;
    }


    public void dispayinfo(){
        System.out.println("STUDENTNAME:" +studentname);
        System.out.println("COURSES:" + courses);
        System.out.println("PRODUCTS:" + product);

    }



}
