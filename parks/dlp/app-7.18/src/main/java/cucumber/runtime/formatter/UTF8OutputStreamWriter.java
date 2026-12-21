package cucumber.runtime.formatter;

import cucumber.util.Encoding;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class UTF8OutputStreamWriter extends OutputStreamWriter {
    UTF8OutputStreamWriter(OutputStream outputStream) {
        super(outputStream, Charset.forName(Encoding.DEFAULT_ENCODING));
    }
}
