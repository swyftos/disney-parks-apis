package xn0;

import java.nio.charset.Charset;
import java.util.Objects;
import org.json.HTTP;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public enum h {
    CR("\r"),
    CRLF(HTTP.CRLF),
    LF("\n");

    private final String lineSeparator;

    h(String str) {
        Objects.requireNonNull(str, "lineSeparator");
        this.lineSeparator = str;
    }

    public byte[] getBytes(Charset charset) {
        return this.lineSeparator.getBytes(charset);
    }

    public String getString() {
        return this.lineSeparator;
    }
}
