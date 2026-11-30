package xn0;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class g {
    public static final char a = File.separatorChar;
    public static final byte[] b = new byte[0];

    @Deprecated
    public static final String c = System.lineSeparator();
    public static final String d = h.LF.getString();
    public static final String e = h.CRLF.getString();
    private static final ThreadLocal<byte[]> f = ThreadLocal.withInitial(new Supplier() { // from class: xn0.e
        @Override // java.util.function.Supplier
        public final Object get() {
            return g.d();
        }
    });
    private static final byte[] g = d();
    private static final ThreadLocal<char[]> h = ThreadLocal.withInitial(new Supplier() { // from class: xn0.f
        @Override // java.util.function.Supplier
        public final Object get() {
            return g.f();
        }
    });
    private static final char[] i = f();

    @Deprecated
    public static String A(InputStream inputStream) throws IOException {
        return B(inputStream, Charset.defaultCharset());
    }

    public static String B(InputStream inputStream, Charset charset) throws IOException {
        bo0.c cVar = new bo0.c();
        try {
            r(inputStream, cVar, charset);
            String string = cVar.toString();
            cVar.close();
            return string;
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static /* synthetic */ OutputStream a(bo0.f fVar, bo0.e eVar) {
        return fVar;
    }

    public static /* synthetic */ void b(bo0.e eVar) {
        throw new IllegalArgumentException(String.format("Cannot read more than %,d into a byte array", Integer.valueOf(IntCompanionObject.MAX_VALUE)));
    }

    public static byte[] d() {
        return e(ConstantsKt.DEFAULT_BUFFER_SIZE);
    }

    public static byte[] e(int i2) {
        return new byte[i2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static char[] f() {
        return g(ConstantsKt.DEFAULT_BUFFER_SIZE);
    }

    private static char[] g(int i2) {
        return new char[i2];
    }

    public static void h(Closeable closeable, ao0.c<IOException> cVar) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
                if (cVar != null) {
                    cVar.accept(e2);
                }
            } catch (Exception e3) {
                if (cVar != null) {
                    cVar.accept(new IOException(e3));
                }
            }
        }
    }

    private static void i(Closeable closeable) {
        k(closeable, null);
    }

    public static void j(Closeable closeable) {
        k(closeable, null);
    }

    public static void k(Closeable closeable, Consumer<Exception> consumer) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e2) {
                if (consumer != null) {
                    consumer.accept(e2);
                }
            }
        }
    }

    public static void l(InputStream inputStream) {
        i(inputStream);
    }

    public static void m(OutputStream outputStream) {
        i(outputStream);
    }

    public static void n(Reader reader) {
        i(reader);
    }

    public static int o(InputStream inputStream, OutputStream outputStream) throws IOException {
        long jS = s(inputStream, outputStream);
        if (jS > 2147483647L) {
            return -1;
        }
        return (int) jS;
    }

    public static int p(Reader reader, Writer writer) throws IOException {
        long jU = u(reader, writer);
        if (jU > 2147483647L) {
            return -1;
        }
        return (int) jU;
    }

    public static long q(InputStream inputStream, OutputStream outputStream, int i2) throws IOException {
        return t(inputStream, outputStream, e(i2));
    }

    public static void r(InputStream inputStream, Writer writer, Charset charset) throws IOException {
        p(new InputStreamReader(inputStream, a.a(charset)), writer);
    }

    public static long s(InputStream inputStream, OutputStream outputStream) throws IOException {
        return q(inputStream, outputStream, ConstantsKt.DEFAULT_BUFFER_SIZE);
    }

    public static long t(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        Objects.requireNonNull(inputStream, "inputStream");
        Objects.requireNonNull(outputStream, "outputStream");
        long j = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (-1 == i2) {
                return j;
            }
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
        }
    }

    public static long u(Reader reader, Writer writer) throws IOException {
        return v(reader, writer, x());
    }

    public static long v(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j = 0;
        while (true) {
            int i2 = reader.read(cArr);
            if (-1 == i2) {
                return j;
            }
            writer.write(cArr, 0, i2);
            j += (long) i2;
        }
    }

    private static char[] w(char[] cArr) {
        Arrays.fill(cArr, (char) 0);
        return cArr;
    }

    static char[] x() {
        return w(h.get());
    }

    public static int y(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public static byte[] z(InputStream inputStream) throws IOException {
        final bo0.f fVarK = bo0.f.s().k();
        try {
            bo0.e eVar = new bo0.e(IntCompanionObject.MAX_VALUE, new ao0.c() { // from class: xn0.c
                @Override // ao0.c
                public final void accept(Object obj) {
                    g.b((bo0.e) obj);
                }
            }, new ao0.d() { // from class: xn0.d
                @Override // ao0.d
                public final Object apply(Object obj) {
                    return g.a(fVarK, (bo0.e) obj);
                }
            });
            try {
                o(inputStream, eVar);
                byte[] bArrB = fVarK.b();
                eVar.close();
                fVarK.close();
                return bArrB;
            } catch (Throwable th) {
                try {
                    eVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (fVarK != null) {
                try {
                    fVarK.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }
}
