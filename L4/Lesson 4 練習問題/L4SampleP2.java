import java.io.*;

public class L4SampleP2 {
    public static void main(String[] args) throws IOException{
        System.out.println("正方形の辺の長さを入力してください。");
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        int num=Integer.parseInt(str);
        System.out.println("正方形の面積面積は"+(num*num) + "です。");
    }
}
