import java.io.*;
public class L3SampleP2 {
    public static void main(String[] args)throws IOException {
        System.out.println("あなたあなたは何歳ですか？");
        BufferedReader br=
        new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        int num=Integer.parseInt(str);
        System.out.println("あなたは" + num + "歳です。");
    }
}
