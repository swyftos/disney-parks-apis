package kb0;

import com.google.common.base.p;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d {
    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    public static long b(Readable readable, Appendable appendable) throws IOException {
        if (readable instanceof Reader) {
            return appendable instanceof StringBuilder ? c((Reader) readable, (StringBuilder) appendable) : d((Reader) readable, a(appendable));
        }
        p.s(readable);
        p.s(appendable);
        CharBuffer charBufferE = e();
        long jRemaining = 0;
        while (readable.read(charBufferE) != -1) {
            f.b(charBufferE);
            appendable.append(charBufferE);
            jRemaining += (long) charBufferE.remaining();
            f.a(charBufferE);
        }
        return jRemaining;
    }

    static long c(Reader reader, StringBuilder sb) throws IOException {
        p.s(reader);
        p.s(sb);
        char[] cArr = new char[2048];
        long j = 0;
        while (true) {
            int i = reader.read(cArr);
            if (i == -1) {
                return j;
            }
            sb.append(cArr, 0, i);
            j += (long) i;
        }
    }

    static long d(Reader reader, Writer writer) throws IOException {
        p.s(reader);
        p.s(writer);
        char[] cArr = new char[2048];
        long j = 0;
        while (true) {
            int i = reader.read(cArr);
            if (i == -1) {
                return j;
            }
            writer.write(cArr, 0, i);
            j += (long) i;
        }
    }

    static CharBuffer e() {
        return CharBuffer.allocate(2048);
    }

    public static String f(Readable readable) throws IOException {
        return g(readable).toString();
    }

    private static StringBuilder g(Readable readable) throws IOException {
        StringBuilder sb = new StringBuilder();
        if (readable instanceof Reader) {
            c((Reader) readable, sb);
            return sb;
        }
        b(readable, sb);
        return sb;
    }
}
