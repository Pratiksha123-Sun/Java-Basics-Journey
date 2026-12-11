public class conditionals {
static void main(){
    int age=18;
     if(age>=18){
            System.out.println("Eligible to vote");
        }
    //if else statements
    int age2=17;
    if(age2>=18){
        System.out.println("Eligible to vote");
    }
    else{
        System.out.println("Not Eligible to vote");
        
    }
    // If else if statements
    int age3=20;
    if(age3>=18){
        System.out.println("Eligible to vote");
    }
    else if(age3<18 && age3>10){
        System.out.println("Not Eligible to vote");
    }
    else{
        System.out.println("Not Eligible to vote");
    }
    //Nested if else statements    
    int age4 = 20;
    char gender = 'M';
    if (gender=='M'){
        System.out.println("Male");
        if(age4>=18){
            System.out.println("Eligible to vote");
        }
        else{
            System.out.println("Not Eligible to vote");
        }
    }
    else{
        System.out.println("Female");
        
        
    }
    //ternary operator
    int age5=20;
    String result = (age5 >= 18) ? "Eligible" : "Not Eligible";
    System.out.println(result);
    // switch case statements
    int day=3;
    switch(day){
        case 1:
            System.out.println("Monday");
            break;
        case 2:
            System.out.println("Tuesday");
            break;
        case 3:
            System.out.println("Wednesday");
            break;
        case 4:
            System.out.println("Thursday");
            break;
        case 5:
            System.out.println("Friday");
            break;
        case 6:
            System.out.println("Saturday");
            break;
        case 7:
            System.out.println("Sunday");
            break;
        default:
            System.out.println("Invalid day");
    }
}
}