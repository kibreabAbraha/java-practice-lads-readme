public class Fish implements Predator,Prey{
    @Override
    public void flee(){
        System.out.println("The fis is swimming Away ****");
    }
    public void hunt(){
        System.out.println("The fish HunTing!!!");
    }
}
