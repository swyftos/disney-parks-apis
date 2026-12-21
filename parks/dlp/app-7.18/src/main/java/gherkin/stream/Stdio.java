package gherkin.stream;

import cucumber.util.Encoding;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Stdio {
    public static final PrintWriter out = new PrintWriter((Writer) new OutputStreamWriter(System.out, Charset.forName(Encoding.DEFAULT_ENCODING)), true);
    public static final PrintWriter err = new PrintWriter((Writer) new OutputStreamWriter(System.err, Charset.forName(Encoding.DEFAULT_ENCODING)), true);
}
