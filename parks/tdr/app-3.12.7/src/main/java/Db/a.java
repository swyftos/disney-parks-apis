package Db;

import Eb.C0797d;
import Eb.f;
import Eb.k;
import Ua.s;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p144kotlin.Metadata;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import p221qb.C;
import p221qb.D;
import p221qb.E;
import p221qb.j;
import p221qb.u;
import p221qb.w;
import p221qb.x;
import p314y0.e;
import p338zb.h;

/* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0017\u000eB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR*\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00108\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u001f\u0010#¨\u0006$"}, d2 = {"LDb/a;", "Lqb/w;", "LDb/a$b;", "logger", "<init>", "(LDb/a$b;)V", "Lqb/u;", "headers", "", "i", "Lza/G;", "d", "(Lqb/u;I)V", "", "b", "(Lqb/u;)Z", "LDb/a$a;", "level", "e", "(LDb/a$a;)LDb/a;", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "LDb/a$b;", "", "", "Ljava/util/Set;", "headersToRedact", "<set-?>", "c", "LDb/a$a;", "getLevel", "()LDb/a$a;", "(LDb/a$a;)V", "okhttp-logging-interceptor"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private volatile Set<String> headersToRedact;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private volatile EnumC0028a level;

    /* JADX INFO: renamed from: Db.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"LDb/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "okhttp-logging-interceptor"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public enum EnumC0028a {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LDb/a$b;", "", "", "message", "Lza/G;", "a", "(Ljava/lang/String;)V", "okhttp-logging-interceptor"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = Companion.f1771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f1770b = new Companion.C0030a();

        /* JADX INFO: renamed from: Db.a$b$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"LDb/a$b$a;", "", "<init>", "()V", "LDb/a$b;", "DEFAULT", "LDb/a$b;", "a", "okhttp-logging-interceptor"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f1771a = new Companion();

            /* JADX INFO: renamed from: Db.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LDb/a$b$a$a;", "LDb/a$b;", "<init>", "()V", "", "message", "Lza/G;", "a", "(Ljava/lang/String;)V", "okhttp-logging-interceptor"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
            private static final class C0030a implements b {
                @Override // Db.a.b
                public void a(String message) {
                    C4448t.f(message, "message");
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

    private final void d(u headers, int i10) {
        String strI = this.headersToRedact.contains(headers.d(i10)) ? "██" : headers.i(i10);
        this.logger.a(headers.d(i10) + ": " + strI);
    }

    @Override // p221qb.w
    public D a(w.a chain) throws Exception {
        String string;
        long j10;
        char c10;
        String string2;
        Charset UTF_8;
        Charset UTF_9;
        C4448t.f(chain, "chain");
        EnumC0028a enumC0028a = this.level;
        B bRequest = chain.request();
        if (enumC0028a == EnumC0028a.NONE) {
            return chain.b(bRequest);
        }
        boolean z10 = enumC0028a == EnumC0028a.BODY;
        boolean z11 = z10 || enumC0028a == EnumC0028a.HEADERS;
        C body = bRequest.getBody();
        j jVarA = chain.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(bRequest.getMethod());
        sb2.append(' ');
        sb2.append(bRequest.getUrl());
        if (jVarA != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            sb3.append(jVarA.a());
            string = sb3.toString();
        } else {
            string = "";
        }
        sb2.append(string);
        String string3 = sb2.toString();
        if (!z11 && body != null) {
            string3 = string3 + " (" + body.contentLength() + "-byte body)";
        }
        this.logger.a(string3);
        if (z11) {
            u headers = bRequest.getHeaders();
            j10 = -1;
            if (body != null) {
                x f50508a = body.getF50508a();
                if (f50508a != null && headers.a("Content-Type") == null) {
                    this.logger.a("Content-Type: " + f50508a);
                }
                if (body.contentLength() != -1 && headers.a("Content-Length") == null) {
                    this.logger.a("Content-Length: " + body.contentLength());
                }
            }
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                d(headers, i10);
            }
            if (!z10 || body == null) {
                this.logger.a("--> END " + bRequest.getMethod());
            } else if (b(bRequest.getHeaders())) {
                this.logger.a("--> END " + bRequest.getMethod() + " (encoded body omitted)");
            } else if (body.isDuplex()) {
                this.logger.a("--> END " + bRequest.getMethod() + " (duplex request body omitted)");
            } else if (body.isOneShot()) {
                this.logger.a("--> END " + bRequest.getMethod() + " (one-shot body omitted)");
            } else {
                C0797d c0797d = new C0797d();
                body.writeTo(c0797d);
                x f50508a2 = body.getF50508a();
                if (f50508a2 == null || (UTF_9 = f50508a2.c(StandardCharsets.UTF_8)) == null) {
                    UTF_9 = StandardCharsets.UTF_8;
                    C4448t.e(UTF_9, "UTF_8");
                }
                this.logger.a("");
                if (Db.b.a(c0797d)) {
                    this.logger.a(c0797d.E0(UTF_9));
                    this.logger.a("--> END " + bRequest.getMethod() + " (" + body.contentLength() + "-byte body)");
                } else {
                    this.logger.a("--> END " + bRequest.getMethod() + " (binary " + body.contentLength() + "-byte body omitted)");
                }
            }
        } else {
            j10 = -1;
        }
        long jNanoTime = System.nanoTime();
        try {
            D dB = chain.b(bRequest);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            E body2 = dB.getBody();
            C4448t.c(body2);
            long f50544b = body2.getF50544b();
            String str = f50544b != j10 ? f50544b + "-byte" : "unknown-length";
            b bVar = this.logger;
            StringBuilder sb4 = new StringBuilder();
            boolean z12 = z11;
            sb4.append("<-- ");
            sb4.append(dB.getCode());
            if (dB.getMessage().length() == 0) {
                string2 = "";
                c10 = ' ';
            } else {
                String message = dB.getMessage();
                StringBuilder sb5 = new StringBuilder();
                c10 = ' ';
                sb5.append(' ');
                sb5.append(message);
                string2 = sb5.toString();
            }
            sb4.append(string2);
            sb4.append(c10);
            sb4.append(dB.getRequest().getUrl());
            sb4.append(" (");
            sb4.append(millis);
            sb4.append("ms");
            sb4.append(z12 ? "" : ", " + str + " body");
            sb4.append(')');
            bVar.a(sb4.toString());
            if (z12) {
                u headers2 = dB.getHeaders();
                int size2 = headers2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    d(headers2, i11);
                }
                if (z10 && p299wb.e.b(dB)) {
                    if (b(dB.getHeaders())) {
                        this.logger.a("<-- END HTTP (encoded body omitted)");
                        return dB;
                    }
                    f f50545c = body2.getF50545c();
                    f50545c.f(Long.MAX_VALUE);
                    C0797d c0797dB = f50545c.b();
                    Long l10 = null;
                    if (s.z("gzip", headers2.a("Content-Encoding"), true)) {
                        Long lValueOf = Long.valueOf(c0797dB.getSize());
                        k kVar = new k(c0797dB.clone());
                        try {
                            c0797dB = new C0797d();
                            c0797dB.k0(kVar);
                            Ia.b.a(kVar, null);
                            l10 = lValueOf;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                Ia.b.a(kVar, th);
                                throw th2;
                            }
                        }
                    }
                    x f50543a = body2.getF50543a();
                    if (f50543a == null || (UTF_8 = f50543a.c(StandardCharsets.UTF_8)) == null) {
                        UTF_8 = StandardCharsets.UTF_8;
                        C4448t.e(UTF_8, "UTF_8");
                    }
                    if (!Db.b.a(c0797dB)) {
                        this.logger.a("");
                        this.logger.a("<-- END HTTP (binary " + c0797dB.getSize() + "-byte body omitted)");
                        return dB;
                    }
                    if (f50544b != 0) {
                        this.logger.a("");
                        this.logger.a(c0797dB.clone().E0(UTF_8));
                    }
                    if (l10 == null) {
                        this.logger.a("<-- END HTTP (" + c0797dB.getSize() + "-byte body)");
                        return dB;
                    }
                    this.logger.a("<-- END HTTP (" + c0797dB.getSize() + "-byte, " + l10 + "-gzipped-byte body)");
                    return dB;
                }
                this.logger.a("<-- END HTTP");
            }
            return dB;
        } catch (Exception e10) {
            this.logger.a("<-- HTTP FAILED: " + e10);
            throw e10;
        }
    }

    public final void c(EnumC0028a enumC0028a) {
        C4448t.f(enumC0028a, "<set-?>");
        this.level = enumC0028a;
    }

    public final a e(EnumC0028a level) {
        C4448t.f(level, "level");
        this.level = level;
        return this;
    }

    public a(b logger) {
        C4448t.f(logger, "logger");
        this.logger = logger;
        this.headersToRedact = U.d();
        this.level = EnumC0028a.NONE;
    }

    public /* synthetic */ a(b bVar, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? b.f1770b : bVar);
    }
}
