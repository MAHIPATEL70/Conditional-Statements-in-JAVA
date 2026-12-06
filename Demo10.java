public class Demo10 {
    public static void main(String[] args) {
        // Switch statement
     /*    int i = 2;
        switch(i) { // switch(expresion) --> byte,short,int,char,Enumeration
            case 1:
                System.out.println("i is 1");
                break;
            case 2:
                System.out.println("i is 2");
                break;
            case 3:
                System.out.println("i is 3");
                break;
            case 4:
                System.out.println("i is 4");
                break;
            default:
                System.out.println("i is grater than 4");
                break; 
        } */

        // switch --> limited use case --> should evaluate to byte,short,int,char,Enumeration
        // No duplicate case allowed

        // if-else-if lader
    /*     int i = 5;
        if (i == 1){
            System.out.println("i is 1");
        } else if (i == 2) {
            System.out.println("i is 2");
        } else if (i == 3) {
            System.out.println("i is 3");
        } else if (i == 4) {
            System.out.println("i is 4");
        } else {
            System.out.println("i is grater then 4");
        } */

    //  switch-case lader
        int j = 5;
        int k = 1;
        switch(j) {
            case 4:
                System.out.println("j is 4");
                break;
            case 5:
                switch(k) {
                    case 1:
                        System.out.println("k is 1");
                        break;
                    case 2:
                        switch (j) {
                            case 1:
                                System.out.println("i is 1");
                                break;
                        }
                }
                break;
            default:
                System.out.println("j is not 4 && 5");
                break;
        } 
    }
}
