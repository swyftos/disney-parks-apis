package p050qb;

import Eb.C0325d;
import Eb.f;
import Eb.g;
import Ia.b;
import Ka.l;
import Ua.C0462d;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.r;
import p053rb.d;
import p079za.G;

/* JADX INFO: compiled from: ResponseBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 +2\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0006H\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H&¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010\u0003R\u0018\u0010)\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lqb/E;", "Ljava/io/Closeable;", "<init>", "()V", "", "T", "Lkotlin/Function1;", "LEb/f;", "consumer", "", "sizeMapper", "consumeSource", "(LKa/l;LKa/l;)Ljava/lang/Object;", "Ljava/nio/charset/Charset;", "charset", "()Ljava/nio/charset/Charset;", "Lqb/x;", "contentType", "()Lqb/x;", "", "contentLength", "()J", "Ljava/io/InputStream;", "byteStream", "()Ljava/io/InputStream;", "source", "()LEb/f;", "", "bytes", "()[B", "LEb/g;", "byteString", "()LEb/g;", "Ljava/io/Reader;", "charStream", "()Ljava/io/Reader;", "", "string", "()Ljava/lang/String;", "Lza/G;", "close", "reader", "Ljava/io/Reader;", "Companion", "a", "b", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class E implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Reader reader;

    /* JADX INFO: compiled from: ResponseBody.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lqb/E$a;", "Ljava/io/Reader;", "LEb/f;", "source", "Ljava/nio/charset/Charset;", "charset", "<init>", "(LEb/f;Ljava/nio/charset/Charset;)V", "", "cbuf", "", "off", "len", "read", "([CII)I", "Lza/G;", "close", "()V", "a", "LEb/f;", "b", "Ljava/nio/charset/Charset;", "", "c", "Z", "closed", "d", "Ljava/io/Reader;", "delegate", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends Reader {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final f source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Charset charset;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean closed;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Reader delegate;

        public a(f source, Charset charset) {
            C1346t.f(source, "source");
            C1346t.f(charset, "charset");
            this.source = source;
            this.charset = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            G g;
            this.closed = true;
            Reader reader = this.delegate;
            if (reader == null) {
                g = null;
            } else {
                reader.close();
                g = G.a;
            }
            if (g == null) {
                this.source.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int off, int len) throws IOException {
            C1346t.f(cbuf, "cbuf");
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.delegate;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.source.T0(), d.I(this.source, this.charset));
                this.delegate = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, off, len);
        }
    }

    /* JADX INFO: renamed from: qb.E$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ResponseBody.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u0007*\u00020\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lqb/E$b;", "", "<init>", "()V", "", "Lqb/x;", "contentType", "Lqb/E;", "c", "(Ljava/lang/String;Lqb/x;)Lqb/E;", "", "h", "([BLqb/x;)Lqb/E;", "LEb/g;", "b", "(LEb/g;Lqb/x;)Lqb/E;", "LEb/f;", "", "contentLength", "a", "(LEb/f;Lqb/x;J)Lqb/E;", "content", "f", "(Lqb/x;Ljava/lang/String;)Lqb/E;", "g", "(Lqb/x;[B)Lqb/E;", "e", "(Lqb/x;LEb/g;)Lqb/E;", "d", "(Lqb/x;JLEb/f;)Lqb/E;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: qb.E$b$a */
        /* JADX INFO: compiled from: ResponseBody.kt */
        @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"qb/E$b$a", "Lqb/E;", "Lqb/x;", "contentType", "()Lqb/x;", "", "contentLength", "()J", "LEb/f;", "source", "()LEb/f;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a extends E {
            final /* synthetic */ x a;
            final /* synthetic */ long b;
            final /* synthetic */ f c;

            a(x xVar, long j, f fVar) {
                this.a = xVar;
                this.b = j;
                this.c = fVar;
            }

            @Override // p050qb.E
            /* JADX INFO: renamed from: contentLength, reason: from getter */
            public long getB() {
                return this.b;
            }

            @Override // p050qb.E
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public x getA() {
                return this.a;
            }

            @Override // p050qb.E
            /* JADX INFO: renamed from: source, reason: from getter */
            public f getC() {
                return this.c;
            }
        }

        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ E i(Companion companion, byte[] bArr, x xVar, int i, Object obj) {
            if ((i & 1) != 0) {
                xVar = null;
            }
            return companion.h(bArr, xVar);
        }

        public final E a(f fVar, x xVar, long j) {
            C1346t.f(fVar, "<this>");
            return new a(xVar, j, fVar);
        }

        public final E b(g gVar, x xVar) {
            C1346t.f(gVar, "<this>");
            return a(new C0325d().x(gVar), xVar, gVar.x());
        }

        public final E c(String str, x xVar) {
            C1346t.f(str, "<this>");
            Charset charset = C0462d.UTF_8;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.INSTANCE.b(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            C0325d c0325dP1 = new C0325d().p1(str, charset);
            return a(c0325dP1, xVar, c0325dP1.getSize());
        }

        public final E d(x contentType, long contentLength, f content) {
            C1346t.f(content, "content");
            return a(content, contentType, contentLength);
        }

        public final E e(x contentType, g content) {
            C1346t.f(content, "content");
            return b(content, contentType);
        }

        public final E f(x contentType, String content) {
            C1346t.f(content, "content");
            return c(content, contentType);
        }

        public final E g(x contentType, byte[] content) {
            C1346t.f(content, "content");
            return h(content, contentType);
        }

        public final E h(byte[] bArr, x xVar) {
            C1346t.f(bArr, "<this>");
            return a(new C0325d().X(bArr), xVar, bArr.length);
        }

        private Companion() {
        }
    }

    private final Charset charset() {
        x a2 = getA();
        Charset charsetC = a2 == null ? null : a2.c(C0462d.UTF_8);
        return charsetC == null ? C0462d.UTF_8 : charsetC;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    private final <T> T consumeSource(l<? super f, ? extends T> consumer, l<? super T, Integer> sizeMapper) throws IOException {
        long b = getB();
        if (b > 2147483647L) {
            throw new IOException(C1346t.n("Cannot buffer entire body for content length: ", Long.valueOf(b)));
        }
        f c = getC();
        try {
            T tInvoke = consumer.invoke(c);
            r.b(1);
            b.a(c, null);
            r.a(1);
            int iIntValue = sizeMapper.invoke(tInvoke).intValue();
            if (b == -1 || b == iIntValue) {
                return tInvoke;
            }
            throw new IOException("Content-Length (" + b + ") and stream length (" + iIntValue + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                r.b(1);
                b.a(c, th);
                r.a(1);
                throw th2;
            }
        }
    }

    public static final E create(f fVar, x xVar, long j) {
        return INSTANCE.a(fVar, xVar, j);
    }

    public final InputStream byteStream() {
        return getC().T0();
    }

    public final g byteString() throws IOException {
        long b = getB();
        if (b > 2147483647L) {
            throw new IOException(C1346t.n("Cannot buffer entire body for content length: ", Long.valueOf(b)));
        }
        f c = getC();
        try {
            g gVarH0 = c.H0();
            b.a(c, null);
            int iX = gVarH0.x();
            if (b == -1 || b == iX) {
                return gVarH0;
            }
            throw new IOException("Content-Length (" + b + ") and stream length (" + iX + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(c, th);
                throw th2;
            }
        }
    }

    public final byte[] bytes() throws IOException {
        long b = getB();
        if (b > 2147483647L) {
            throw new IOException(C1346t.n("Cannot buffer entire body for content length: ", Long.valueOf(b)));
        }
        f c = getC();
        try {
            byte[] bArrP0 = c.p0();
            b.a(c, null);
            int length = bArrP0.length;
            if (b == -1 || b == length) {
                return bArrP0;
            }
            throw new IOException("Content-Length (" + b + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(c, th);
                throw th2;
            }
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(getC(), charset());
        this.reader = aVar;
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        d.m(getC());
    }

    /* JADX INFO: renamed from: contentLength */
    public abstract long getB();

    /* JADX INFO: renamed from: contentType */
    public abstract x getA();

    /* JADX INFO: renamed from: source */
    public abstract f getC();

    public final String string() throws IOException {
        f c = getC();
        try {
            String strB0 = c.B0(d.I(c, charset()));
            b.a(c, null);
            return strB0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(c, th);
                throw th2;
            }
        }
    }

    public static final E create(g gVar, x xVar) {
        return INSTANCE.b(gVar, xVar);
    }

    public static final E create(String str, x xVar) {
        return INSTANCE.c(str, xVar);
    }

    public static final E create(x xVar, long j, f fVar) {
        return INSTANCE.d(xVar, j, fVar);
    }

    public static final E create(x xVar, g gVar) {
        return INSTANCE.e(xVar, gVar);
    }

    public static final E create(x xVar, String str) {
        return INSTANCE.f(xVar, str);
    }

    public static final E create(x xVar, byte[] bArr) {
        return INSTANCE.g(xVar, bArr);
    }

    public static final E create(byte[] bArr, x xVar) {
        return INSTANCE.h(bArr, xVar);
    }
}
