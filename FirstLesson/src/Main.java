import javax.naming.Name;
import java.time.Month;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        // byte < short < int < long < float < double
        /** Data Types
        int num1 , num2 ;
        num1 = 18;
        num2 = 47;
        int num3 = num1 + num2;

        short num4 = 2345; // -32.000 <> 32.000

        char gender = '\u0005';
        char alphabet = 75;

        float wheigt = 23.45F;
        boolean isOnline = true ;
        // boolean isOnline = null; ERROR !!!
        Boolean isMarried = false;
        isMarried = null;

        // boolen null olmur lakin class olaraq Boolen null olur !
        //Java-da boolean tipinin nullable olması üçün onu primitive (boolean) kimi yox, wrapper class (Boolean) kimi istifadə etməlisən.
        System.out.print(wheigt);
    **/


        //Operators

//        boolean result = (11 < 23) && ((22 < 65) ||!(11 < 16));
//        System.out.println(result);
//
//        int x = 10;
//
//        x =- 55;
//        System.out.println(x);
//
//        x+=100;
//        System.out.println(x);
//
//        long y = 2344;
//        double z = 2.4;
//        double sum = y + z;
//        System.out.println(sum);

//        Boolean isCheck = false;
//        if (isCheck != null && isCheck ) {
//            System.out.println("True");
//        }else if(isCheck != null && !isCheck)
//        {
//            System.out.println("False");
//        }else
//        {
//            System.out.println("Null");
//        }
//        int month = 9;
//        switch (month){
//            case 1:
//                System.out.println("January");
//                break;
//                case 2:
//                    System.out.println("February");
//                    break;
//                    case 3,4,5:
//                        System.out.println("March");
//                        break;
//                    default:
//                        System.out.println("Invalid month");
//        };
//
//        int season = switch (month){
//            case 1,2,3 -> {
//                System.out.println("Winter");
//                yield 1; // Yield geriye deyer qaytarir !
//            }
//            case 4,5,6 -> 2;
//            case 7,8,9 -> 3;
//            default -> 0;
//        };
//
//        int num = 3;

//        while (true){
//            System.out.println("Loop - While");
//            num++;
//            if(num == 7){
//                break;
//            }
//        }
//
//        do {
//            System.out.println("Loop - While");
//            num++;
//            if(num == 7){
//                break;
//            }
//        }while(true);

//        int count = 0;
//        for(int i = 0; i < 10 ; i++){
//          //  count++;
//            if(i < 5)
//                continue;
//
//            System.out.println(i);
//        }


        //ARRAY
        //


     //   Scanner scan = new Scanner(System.in);
      //  System.err.println("Error");

//        System.out.print("String daxil edin : ");
//        String text = scan.next(); // Ilk olan sozu ve ya tek herf yazilibsa ilk herfi goturur.
//       // String text = scan.nextLine(); // Enter basilana qeder yazilmis butun metni goturur.
//        System.out.println(text);


        Integer a = 6;
        Integer b = 7;
        System.out.println(a.compareTo(b));

        NameWrite("Parvin");
    }

    public static void NameWrite(String sentences){
        System.out.println(sentences);
        return;

    }
}