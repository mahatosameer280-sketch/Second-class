import java.io.*;

public class L5SampleP2 {
    public static void main(String[] args) throws IOException {
        System.out.println("２つの整数を入力してくだ。");
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str1=br.readLine();
        String str2=br.readLine();
        int res1=Integer.parseInt(str1);
        int res2=Integer.parseInt(str2);
        if(res1 == res2){
            System.out.println("２つの数は同じあたいです。");
        }
        else{
            if(res1>res2){
                System.out.println(res1+"のほうが大きいです。");
            }
            else{
                System.out.println(res2+"のほうが大きいです。");
            }
        }
    }
}
