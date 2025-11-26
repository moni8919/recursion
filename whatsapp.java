 class whatsap{
    public static void aa() {
        System.out.println("chatting");
        bb();
    }
    public static void bb() {
        System.out.println("calls");
        cc();
    }
    
    public static void cc() {
        System.out.println("status");
        dd();
    }
    
    public static void dd() {
        System.out.println("cmeta ai");
        aa();
    }
}
class whatsapp{
    public static void main(String[]args){
        whatsap wp=new whatsap();
        wp.aa();

    }
}
