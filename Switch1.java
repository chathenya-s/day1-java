public class Switch1 {
    public static void main(String[] args) {
        String s = "Red";
        switch(s) {
            case "Red" :
            System.out.println("Stop");
            break;
            case "Green":
            System.out.println("Go");
            break;
            case "Yellow" :
            System.out.println("Ready");
            break;
            default:
            System.out.println("not exist");
            break;
        }
    }
}

