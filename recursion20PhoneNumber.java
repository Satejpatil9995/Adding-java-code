
import java.util.ArrayList;

public class recursion20PhoneNumber {
    public static void main(String[] args) {
        System.out.println(digits("","11"));
    }
    static void digit(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        int digit=up.charAt(0)-'0';
        for(int i=(digit-1)*3;i<digit*3;i++){
            char ch=(char)('a'+i);
            digit(p+ch,up.substring(1));
        }
    }
    static ArrayList<String> digits(String p, String up){
        if(up.isEmpty()){
           ArrayList<String>str=new ArrayList<>();
           str.add(p);
            return str;
        }
        int digit=up.charAt(0)-'0';
        ArrayList<String>ans=new ArrayList<>();
        for(int i=(digit-1)*3;i<digit*3;i++){
            char ch=(char)('a'+i);
            ans.addAll(digits(p+ch,up.substring(1)));
                   }
        return ans;
    }
}

