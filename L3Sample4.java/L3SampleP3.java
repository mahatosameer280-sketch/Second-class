import java.io.*;
public class L3SampleP3 {
    public static void main(String[] args)throws IOException {
        System.out.println("円周率の値はいくつですか？");
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        double Num=Double.parseDouble(str);
        System.out.println("円周率の値は" + Num + "です。");
    }
}
