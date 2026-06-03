package Question2;

public class Notificationservice<T>{

    T message;
    Integer notificationcode;
    double transitionamount;


    public Notificationservice(T message, Integer notificationcode, double transitionamount) {
        this.message = message;
        this.notificationcode = notificationcode;
        this.transitionamount = transitionamount;
    }

    public T getMessage() {
        return message;
    }

    public void setMessage(T message) {
        this.message = message;
    }

    public Integer getNotificationcode() {
        return notificationcode;
    }

    public void setNotificationcode(Integer notificationcode) {
        this.notificationcode = notificationcode;
    }

    public double getTransitionamount() {
        return transitionamount;
    }

    public void setTransitionamount(double transitionamount) {
        this.transitionamount = transitionamount;
    }
    public void displayInfo(){
        System.out.println(" MESSAGE: " + getMessage());
        System.out.println("NOTIFICATIONCODE: " + getNotificationcode());
        System.out.println("TRANSITIONAMOUNT: " + transitionamount);

    }

//    @Override
//    public String toString() {
//        return "Notificationservice{" +
//                "message=" + message +
//                ", notificationcode=" + notificationcode +
//                ", transitionamount=" + transitionamount +
//                '}';
//    }
    public static void main(String[] args){
        System.out.println("========NOTIFICATION SERVICES==========");
        Notificationservice<String> notificationservice1 =new Notificationservice<>("Welcome to MTN",101,300);
        Notificationservice notificationservice2 = new Notificationservice<String>("WELCOME TO MTN",123,12);
        Notificationservice notificationservice3 =new Notificationservice<>("WELCOME TO BANK OF KIGALI",120,5000);

        notificationservice1.displayInfo();
        System.out.println();

        notificationservice2.displayInfo();
        System.out.println();

        notificationservice3.displayInfo();
    }
}
