package Question3;

public class Product <T> extends Repository{
    T productname;
    Integer price;

    public Product(Object studentname, Object courses, Object product, T productname, Integer price) {
        super(studentname, courses, product);
        this.productname = productname;
        this.price = price;
    }

    public T getProductname() {
        return productname;
    }

    public void setProductname(T productname) {
        this.productname = productname;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
