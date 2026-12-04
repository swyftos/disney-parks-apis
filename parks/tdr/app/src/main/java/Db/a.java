package Db;

import Eb.C0325d;
import Eb.f;
import Eb.k;
import Ua.s;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.U;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.C;
import p050qb.D;
import p050qb.E;
import p050qb.j;
import p050qb.u;
import p050qb.w;
import p050qb.x;
import p069wb.e;
import p080zb.h;

/* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0017\u000eB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR*\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00108\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u001f\u0010#¨\u0006$"}, d2 = {"LDb/a;", "Lqb/w;", "LDb/a$b;", "logger", "<init>", "(LDb/a$b;)V", "Lqb/u;", "headers", "", "i", "Lza/G;", "d", "(Lqb/u;I)V", "", "b", "(Lqb/u;)Z", "LDb/a$a;", "level", "e", "(LDb/a$a;)LDb/a;", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "LDb/a$b;", "", "", "Ljava/util/Set;", "headersToRedact", "<set-?>", "c", "LDb/a$a;", "getLevel", "()LDb/a$a;", "(LDb/a$a;)V", "okhttp-logging-interceptor"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private volatile Set<String> headersToRedact;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private volatile EnumC0016a level;

    /* JADX INFO: renamed from: Db.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"LDb/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "okhttp-logging-interceptor"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum EnumC0016a {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LDb/a$b;", "", "", "message", "Lza/G;", "a", "(Ljava/lang/String;)V", "okhttp-logging-interceptor"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.a;
        public static final b b = new Companion.C0018a();

        /* JADX INFO: renamed from: Db.a$b$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"LDb/a$b$a;", "", "<init>", "()V", "LDb/a$b;", "DEFAULT", "LDb/a$b;", "a", "okhttp-logging-interceptor"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion a = new Companion();

            /* JADX INFO: renamed from: Db.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LDb/a$b$a$a;", "LDb/a$b;", "<init>", "()V", "", "message", "Lza/G;", "a", "(Ljava/lang/String;)V", "okhttp-logging-interceptor"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            private static final class C0018a implements b {
                @Override // Db.a.b
                public void a(String message) {
                    C1346t.f(message, "message");
                    h.k(h.INSTANCE.g(), message, 0, null, 6, null);
                }
            }

            private Companion() {
            }
        }

        void a(String message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final boolean b(u headers) {
        String strA = headers.a("Content-Encoding");
        return (strA == null || s.z(strA, "identity", true) || s.z(strA, "gzip", true)) ? false : true;
    }

    private final void d(u headers, int i) {
        String strI = this.headersToRedact.contains(headers.d(i)) ? "██" : headers.i(i);
        this.logger.a(headers.d(i) + ": " + strI);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x021e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0230  */
    /* JADX WARN: Code duplicated, block: B:77:0x0251  */
    /* JADX WARN: Code duplicated, block: B:78:0x025a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0291  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:85:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c6 A[LOOP:1: B:86:0x02c4->B:87:0x02c6, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x021e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0291, please report this as an issue */
    @Override // p050qb.w
    public D a(w.a chain) throws Exception {
        long j;
        D dB;
        long contentLength;
        String str;
        char c;
        String string;
        String str2;
        u headers;
        int size;
        int i;
        Charset charset;
        Long lValueOf;
        C1346t.f(chain, "chain");
        EnumC0016a enumC0016a = this.level;
        B bRequest = chain.request();
        if (enumC0016a == EnumC0016a.NONE) {
            return chain.b(bRequest);
        }
        boolean z = enumC0016a == EnumC0016a.BODY;
        boolean z2 = z || enumC0016a == EnumC0016a.HEADERS;
        C body = bRequest.getBody();
        j jVarA = chain.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(bRequest.getMethod());
        sb2.append(' ');
        sb2.append(bRequest.getUrl());
        String str3 = "";
        sb2.append(jVarA != null ? C1346t.n(" ", jVarA.a()) : "");
        String string2 = sb2.toString();
        if (!z2 && body != null) {
            string2 = string2 + " (" + body.contentLength() + "-byte body)";
        }
        this.logger.a(string2);
        try {
            if (z2) {
                j = -1;
                u headers2 = bRequest.getHeaders();
                if (body != null) {
                    x contentType = body.getContentType();
                    if (contentType != null && headers2.a("Content-Type") == null) {
                        this.logger.a(C1346t.n("Content-Type: ", contentType));
                    }
                    if (body.contentLength() != -1 && headers2.a("Content-Length") == null) {
                        this.logger.a(C1346t.n("Content-Length: ", Long.valueOf(body.contentLength())));
                    }
                }
                int size2 = headers2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    d(headers2, i2);
                }
                if (!z || body == null) {
                    str3 = "";
                    this.logger.a(C1346t.n("--> END ", bRequest.getMethod()));
                } else if (b(bRequest.getHeaders())) {
                    this.logger.a("--> END " + bRequest.getMethod() + " (encoded body omitted)");
                } else if (body.isDuplex()) {
                    this.logger.a("--> END " + bRequest.getMethod() + " (duplex request body omitted)");
                } else if (body.isOneShot()) {
                    this.logger.a("--> END " + bRequest.getMethod() + " (one-shot body omitted)");
                } else {
                    C0325d c0325d = new C0325d();
                    body.writeTo(c0325d);
                    x contentType2 = body.getContentType();
                    Charset UTF_8 = contentType2 == null ? null : contentType2.c(StandardCharsets.UTF_8);
                    if (UTF_8 == null) {
                        UTF_8 = StandardCharsets.UTF_8;
                        C1346t.e(UTF_8, "UTF_8");
                    }
                    this.logger.a("");
                    if (Db.b.a(c0325d)) {
                        this.logger.a(c0325d.B0(UTF_8));
                        this.logger.a("--> END " + bRequest.getMethod() + " (" + body.contentLength() + "-byte body)");
                    } else {
                        str3 = "";
                        this.logger.a("--> END " + bRequest.getMethod() + " (binary " + body.contentLength() + "-byte body omitted)");
                    }
                }
                long jNanoTime = System.nanoTime();
                dB = chain.b(bRequest);
                long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                E body2 = dB.getBody();
                C1346t.c(body2);
                contentLength = body2.getContentLength();
                if (contentLength != j) {
                    str = contentLength + "-byte";
                } else {
                    str = "unknown-length";
                }
                b bVar = this.logger;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("<-- ");
                sb3.append(dB.getCode());
                if (dB.getMessage().length() == 0) {
                    string = str3;
                    c = ' ';
                } else {
                    String message = dB.getMessage();
                    StringBuilder sb4 = new StringBuilder();
                    c = ' ';
                    sb4.append(' ');
                    sb4.append(message);
                    string = sb4.toString();
                }
                sb3.append(string);
                sb3.append(c);
                sb3.append(dB.getRequest().getUrl());
                sb3.append(" (");
                sb3.append(millis);
                sb3.append("ms");
                if (z2 == 0) {
                    str2 = ", " + str + " body";
                } else {
                    str2 = str3;
                }
                sb3.append(str2);
                sb3.append(')');
                bVar.a(sb3.toString());
                if (z2) {
                    headers = dB.getHeaders();
                    size = headers.size();
                    for (i = 0; i < size; i++) {
                        d(headers, i);
                    }
                    if (!z && e.b(dB)) {
                        if (b(dB.getHeaders())) {
                            this.logger.a("<-- END HTTP (encoded body omitted)");
                            return dB;
                        }
                        f source = body2.getSource();
                        source.f(Long.MAX_VALUE);
                        C0325d bufferField = source.getBufferField();
                        if (s.z("gzip", headers.a("Content-Encoding"), true)) {
                            lValueOf = Long.valueOf(bufferField.getSize());
                            k kVar = new k(bufferField.clone());
                            try {
                                bufferField = new C0325d();
                                bufferField.h0(kVar);
                                charset = null;
                                Ia.b.a(kVar, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    Ia.b.a(kVar, th);
                                    throw th2;
                                }
                            }
                        } else {
                            charset = null;
                            lValueOf = null;
                        }
                        x a = body2.getA();
                        Charset UTF_9 = a == null ? charset : a.c(StandardCharsets.UTF_8);
                        if (UTF_9 == null) {
                            UTF_9 = StandardCharsets.UTF_8;
                            C1346t.e(UTF_9, "UTF_8");
                        }
                        if (!Db.b.a(bufferField)) {
                            this.logger.a(str3);
                            this.logger.a("<-- END HTTP (binary " + bufferField.getSize() + "-byte body omitted)");
                            return dB;
                        }
                        String str4 = str3;
                        if (contentLength != 0) {
                            this.logger.a(str4);
                            this.logger.a(bufferField.clone().B0(UTF_9));
                        }
                        if (lValueOf == null) {
                            this.logger.a("<-- END HTTP (" + bufferField.getSize() + "-byte body)");
                            return dB;
                        }
                        this.logger.a("<-- END HTTP (" + bufferField.getSize() + "-byte, " + lValueOf + "-gzipped-byte body)");
                        return dB;
                    }
                    this.logger.a("<-- END HTTP");
                }
                return dB;
            }
            j = -1;
            dB = chain.b(bRequest);
            long millis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            E body3 = dB.getBody();
            C1346t.c(body3);
            contentLength = body3.getContentLength();
            if (contentLength != j) {
                str = contentLength + "-byte";
            } else {
                str = "unknown-length";
            }
            b bVar2 = this.logger;
            StringBuilder sb5 = new StringBuilder();
            sb5.append("<-- ");
            sb5.append(dB.getCode());
            if (dB.getMessage().length() == 0) {
                string = str3;
                c = ' ';
            } else {
                String message2 = dB.getMessage();
                StringBuilder sb6 = new StringBuilder();
                c = ' ';
                sb6.append(' ');
                sb6.append(message2);
                string = sb6.toString();
            }
            sb5.append(string);
            sb5.append(c);
            sb5.append(dB.getRequest().getUrl());
            sb5.append(" (");
            sb5.append(millis2);
            sb5.append("ms");
            if (z2 == 0) {
                str2 = ", " + str + " body";
            } else {
                str2 = str3;
            }
            sb5.append(str2);
            sb5.append(')');
            bVar2.a(sb5.toString());
            if (z2) {
                headers = dB.getHeaders();
                size = headers.size();
                while (i < size) {
                    d(headers, i);
                }
                if (!z) {
                }
                this.logger.a("<-- END HTTP");
            }
            return dB;
        } catch (Exception e) {
            this.logger.a(C1346t.n("<-- HTTP FAILED: ", e));
            throw e;
        }
        long jNanoTime2 = System.nanoTime();
    }

    public final void c(EnumC0016a enumC0016a) {
        C1346t.f(enumC0016a, "<set-?>");
        this.level = enumC0016a;
    }

    public final a e(EnumC0016a level) {
        C1346t.f(level, "level");
        c(level);
        return this;
    }

    public a(b logger) {
        C1346t.f(logger, "logger");
        this.logger = logger;
        this.headersToRedact = U.d();
        this.level = EnumC0016a.NONE;
    }

    public /* synthetic */ a(b bVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? b.b : bVar);
    }
}
