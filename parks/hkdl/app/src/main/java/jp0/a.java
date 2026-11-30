package jp0;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a extends ArrayList implements b, d {
    private static final long serialVersionUID = 3957988303675231981L;

    public static String a(Collection collection) {
        StringWriter stringWriter = new StringWriter();
        try {
            d(collection, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void d(Collection collection, Writer writer) throws IOException {
        if (collection == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        writer.write(91);
        boolean z = true;
        for (Object obj : collection) {
            if (z) {
                z = false;
            } else {
                writer.write(44);
            }
            if (obj == null) {
                writer.write(AbstractJsonLexerKt.NULL);
            } else {
                e.d(obj, writer);
            }
        }
        writer.write(93);
    }

    public static void e(byte[] bArr, Writer writer) throws IOException {
        if (bArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (bArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        writer.write(String.valueOf((int) bArr[0]));
        for (int i = 1; i < bArr.length; i++) {
            writer.write(",");
            writer.write(String.valueOf((int) bArr[i]));
        }
        writer.write("]");
    }

    public static void g(char[] cArr, Writer writer) throws IOException {
        if (cArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (cArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[\"");
        writer.write(e.a(String.valueOf(cArr[0])));
        for (int i = 1; i < cArr.length; i++) {
            writer.write("\",\"");
            writer.write(e.a(String.valueOf(cArr[i])));
        }
        writer.write("\"]");
    }

    public static void h(double[] dArr, Writer writer) throws IOException {
        if (dArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (dArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(dArr[0]));
        for (int i = 1; i < dArr.length; i++) {
            writer.write(",");
            writer.write(String.valueOf(dArr[i]));
        }
        writer.write("]");
    }

    public static void j(float[] fArr, Writer writer) throws IOException {
        if (fArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (fArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(fArr[0]));
        for (int i = 1; i < fArr.length; i++) {
            writer.write(",");
            writer.write(String.valueOf(fArr[i]));
        }
        writer.write("]");
    }

    public static void m(int[] iArr, Writer writer) throws IOException {
        if (iArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (iArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(iArr[0]));
        for (int i = 1; i < iArr.length; i++) {
            writer.write(",");
            writer.write(String.valueOf(iArr[i]));
        }
        writer.write("]");
    }

    public static void n(long[] jArr, Writer writer) throws IOException {
        if (jArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (jArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(jArr[0]));
        for (int i = 1; i < jArr.length; i++) {
            writer.write(",");
            writer.write(String.valueOf(jArr[i]));
        }
        writer.write("]");
    }

    public static void o(Object[] objArr, Writer writer) throws IOException {
        if (objArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (objArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        e.d(objArr[0], writer);
        for (int i = 1; i < objArr.length; i++) {
            writer.write(",");
            e.d(objArr[i], writer);
        }
        writer.write("]");
    }

    public static void p(short[] sArr, Writer writer) throws IOException {
        if (sArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (sArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        writer.write(String.valueOf((int) sArr[0]));
        for (int i = 1; i < sArr.length; i++) {
            writer.write(",");
            writer.write(String.valueOf((int) sArr[i]));
        }
        writer.write("]");
    }

    public static void r(boolean[] zArr, Writer writer) throws IOException {
        if (zArr == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (zArr.length == 0) {
            writer.write(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        writer.write("[");
        writer.write(String.valueOf(zArr[0]));
        for (int i = 1; i < zArr.length; i++) {
            writer.write(",");
            writer.write(String.valueOf(zArr[i]));
        }
        writer.write("]");
    }

    @Override // jp0.d
    public void c(Writer writer) throws IOException {
        d(this, writer);
    }

    @Override // jp0.b
    public String toJSONString() {
        return a(this);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return toJSONString();
    }
}
