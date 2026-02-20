public class Stepcounter_test {
    public static void main(String[] args){
        Stepcounter n1=new Stepcounter();
        Stepcounter n2=new Stepcounter();
        n1.walk(500);
        System.out.println("one user steps: "+n1.getOne_user_steps());
        n2.walk(700);
        System.out.println("second user steps: "+n2.getOne_user_steps());
        System.out.println("global steps: "+Stepcounter.getAll_user_steps());
        Stepcounter.resetGlobalSteps();
        System.out.println("global steps: "+Stepcounter.getAll_user_steps());
    }
}
