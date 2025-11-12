package test;

import java.io.*;

public class tst {
    public static void main(String[] args) throws Exception {
        try (Writer w = new OutputStreamWriter(new FileOutputStream("output.txt"), "UTF-8")) {
            w.write("✅ In ra file: Tài khoản của Xuân Sơn còn lại là 1000.0\n");
        }
        System.out.println("Đã ghi vào file output.txt, hãy mở bằng Notepad.");
    }
}
