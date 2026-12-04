package cucumber.runtime.formatter;

import cucumber.util.Encoding;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
class UTF8OutputStreamWriter extends OutputStreamWriter {
    UTF8OutputStreamWriter(OutputStream outputStream) {
        super(outputStream, Charset.forName(Encoding.DEFAULT_ENCODING));
    }
}
