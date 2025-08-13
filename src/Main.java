public class Main {
    public static void main(String[] args){

        int ticket = 32700; // стоимоисть билета
        int mile = 20;  // количества рублей для одной бонусной мили

        int bonus = ticket / mile; // количество начисленных миль за купленный билет.

        System.out.println("Начислено: " + bonus + " миль(я/и)");
    }
}
