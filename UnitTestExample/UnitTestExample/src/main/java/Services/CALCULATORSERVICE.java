package Services;

public class CALCULATORSERVICE {
    public static int addtwonumber(int a,int b)
    {
        return a+b;

    }
    public static int subtwonumber(int a,int b)
    {
        return a-b;

    }
    public static int multitwonumber(int a,int b)
    {
        return a*b;

    }
    public static int divtwonumber(int a,int b)
    {
        return a/b;
    }
    public static int sumanynumber(int ...numbers){
        int sum=0;
        for(int i=0;i<numbers.length;i++){
            sum+=numbers[i];
        }
        return sum;
    }

    }
