public class Stepcounter {
private int one_user_steps=0;
private static int all_user_steps=0;
public void walk(int steps){
    one_user_steps+=steps;
    all_user_steps+=steps;
}
public static void resetGlobalSteps(){
    all_user_steps=0;
}
public int getOne_user_steps(){
    return one_user_steps;
}
public static int getAll_user_steps(){
    return all_user_steps;
}
}
