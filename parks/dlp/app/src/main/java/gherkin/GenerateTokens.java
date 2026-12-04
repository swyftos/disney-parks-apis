package gherkin;

import cucumber.util.Encoding;
import gherkin.stream.Stdio;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public class GenerateTokens {
    public static void main(String[] strArr) throws UnsupportedEncodingException, FileNotFoundException {
        Parser parser = new Parser(new TokenFormatterBuilder());
        TokenMatcher tokenMatcher = new TokenMatcher();
        for (String str : strArr) {
            String str2 = (String) parser.parse(new InputStreamReader(new FileInputStream(str), Encoding.DEFAULT_ENCODING), tokenMatcher);
            PrintWriter printWriter = Stdio.out;
            printWriter.print(str2);
            printWriter.flush();
        }
    }
}
