public class operators {
    static void main(){
        int number =100;
        int number2=200;
        int sum =number+number2;
        int difference =number-number2;
        int product =number*number2;
        int modulus=number%number2;
        int division=number/number2;
        System.out.println(sum);
        System.out.println(difference);
        System.out.println(product);
        System.out.println(modulus);
        System.out.println(division);
        int number3=10;
        int number4=20;
        System.out.println(number3>number4);
        System.out.println(number3<number4);
        System.out.println(number3>=number4);
        System.out.println(number3<=number4);
        System.out.println(number3==number4);
        System.out.println(number3!=number4);
        boolean isJavaFun=true;
        boolean isWinterHot=false;
        System.out.println(isJavaFun && isWinterHot);
        System.out.println(isJavaFun || isWinterHot);

        int a=10;
        System.out.println(a+=5);
        System.out.println(a-=5);
        System.out.println(a*=5);
        System.out.println(a/=5);
        System.out.println(a++);
        System.out.println(a--);
        System.out.println(++a);
        System.out.println(--a);
        int age = 18;
        String result = (age >= 18) ? "Eligible" : "Not Eligible";
        System.out.println(result);
        String name = "Java";
        System.out.println(name instanceof String);
    }

}
