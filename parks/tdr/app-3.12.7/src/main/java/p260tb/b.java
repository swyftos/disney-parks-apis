package p260tb;

import Ua.s;
import com.disney.id.android.Guest;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import p221qb.C4864d;
import p221qb.D;
import p221qb.u;
import p234rb.d;
import p299wb.c;
import p314y0.e;

/* JADX INFO: compiled from: CacheStrategy.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0002\b\nB\u001d\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Ltb/b;", "", "Lqb/B;", "networkRequest", "Lqb/D;", "cacheResponse", "<init>", "(Lqb/B;Lqb/D;)V", "a", "Lqb/B;", "b", "()Lqb/B;", "Lqb/D;", "()Lqb/D;", "c", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final B networkRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final D cacheResponse;

    /* JADX INFO: renamed from: tb.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ltb/b$a;", "", "<init>", "()V", "Lqb/D;", "response", "Lqb/B;", "request", "", "a", "(Lqb/D;Lqb/B;)Z", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        public final boolean a(D response, B request) {
            C4448t.f(response, "response");
            C4448t.f(request, "request");
            int code = response.getCode();
            if (code != 200 && code != 410 && code != 414 && code != 501 && code != 203 && code != 204) {
                if (code == 307) {
                    if (D.K(response, "Expires", null, 2, null) == null && response.c().getMaxAgeSeconds() == -1 && !response.c().getIsPublic() && !response.c().getIsPrivate()) {
                        return false;
                    }
                } else if (code != 308 && code != 404 && code != 405) {
                    switch (code) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (D.K(response, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.c().getNoStore() || request.b().getNoStore()) ? false : true;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: tb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0018\u0010%\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0016R\u0018\u0010+\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Ltb/b$b;", "", "", "nowMillis", "Lqb/B;", "request", "Lqb/D;", "cacheResponse", "<init>", "(JLqb/B;Lqb/D;)V", "", "f", "()Z", "Ltb/b;", "c", "()Ltb/b;", "d", "()J", "a", "e", "(Lqb/B;)Z", "b", "J", "Lqb/B;", "getRequest$okhttp", "()Lqb/B;", "Lqb/D;", "Ljava/util/Date;", "Ljava/util/Date;", "servedDate", "", "Ljava/lang/String;", "servedDateString", "lastModified", "g", "lastModifiedString", "h", "expires", "i", "sentRequestMillis", "j", "receivedResponseMillis", "k", Guest.ETAG, "", "l", "I", "ageSeconds", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class C0503b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long nowMillis;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final B request;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final D cacheResponse;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private Date servedDate;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private String servedDateString;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private Date lastModified;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private String lastModifiedString;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Date expires;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private long sentRequestMillis;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private long receivedResponseMillis;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private String etag;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private int ageSeconds;

        public C0503b(long j10, B request, D d10) {
            C4448t.f(request, "request");
            this.nowMillis = j10;
            this.request = request;
            this.cacheResponse = d10;
            this.ageSeconds = -1;
            if (d10 != null) {
                this.sentRequestMillis = d10.getSentRequestAtMillis();
                this.receivedResponseMillis = d10.getReceivedResponseAtMillis();
                u headers = d10.getHeaders();
                int size = headers.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strD = headers.d(i10);
                    String strI = headers.i(i10);
                    if (s.z(strD, "Date", true)) {
                        this.servedDate = c.a(strI);
                        this.servedDateString = strI;
                    } else if (s.z(strD, "Expires", true)) {
                        this.expires = c.a(strI);
                    } else if (s.z(strD, "Last-Modified", true)) {
                        this.lastModified = c.a(strI);
                        this.lastModifiedString = strI;
                    } else if (s.z(strD, "ETag", true)) {
                        this.etag = strI;
                    } else if (s.z(strD, "Age", true)) {
                        this.ageSeconds = d.V(strI, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.servedDate;
            long jMax = date != null ? Math.max(0L, this.receivedResponseMillis - date.getTime()) : 0L;
            int i10 = this.ageSeconds;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.receivedResponseMillis;
            return jMax + (j10 - this.sentRequestMillis) + (this.nowMillis - j10);
        }

        private final b c() {
            String str;
            if (this.cacheResponse == null) {
                return new b(this.request, null);
            }
            if (this.request.f() && this.cacheResponse.getHandshake() == null) {
                return new b(this.request, null);
            }
            if (!b.INSTANCE.a(this.cacheResponse, this.request)) {
                return new b(this.request, null);
            }
            C4864d c4864dB = this.request.b();
            if (c4864dB.getNoCache() || e(this.request)) {
                return new b(this.request, null);
            }
            C4864d c4864dC = this.cacheResponse.c();
            long jA = a();
            long jD = d();
            if (c4864dB.getMaxAgeSeconds() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(c4864dB.getMaxAgeSeconds()));
            }
            long millis = 0;
            long millis2 = c4864dB.getMinFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(c4864dB.getMinFreshSeconds()) : 0L;
            if (!c4864dC.getMustRevalidate() && c4864dB.getMaxStaleSeconds() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c4864dB.getMaxStaleSeconds());
            }
            if (!c4864dC.getNoCache()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jD) {
                    D.a aVarU = this.cacheResponse.U();
                    if (j10 >= jD) {
                        aVarU.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarU.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new b(null, aVarU.c());
                }
            }
            String str2 = this.etag;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.lastModified != null) {
                    str2 = this.lastModifiedString;
                } else {
                    if (this.servedDate == null) {
                        return new b(this.request, null);
                    }
                    str2 = this.servedDateString;
                }
                str = "If-Modified-Since";
            }
            u.a aVarG = this.request.getHeaders().g();
            C4448t.c(str2);
            aVarG.d(str, str2);
            return new b(this.request.h().d(aVarG.e()).b(), this.cacheResponse);
        }

        private final long d() {
            D d10 = this.cacheResponse;
            C4448t.c(d10);
            C4864d c4864dC = d10.c();
            if (c4864dC.getMaxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(c4864dC.getMaxAgeSeconds());
            }
            Date date = this.expires;
            if (date != null) {
                Date date2 = this.servedDate;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.receivedResponseMillis);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.lastModified != null && this.cacheResponse.getRequest().getUrl().o() == null) {
                Date date3 = this.servedDate;
                long time2 = date3 != null ? date3.getTime() : this.sentRequestMillis;
                Date date4 = this.lastModified;
                C4448t.c(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        private final boolean e(B request) {
            return (request.d("If-Modified-Since") == null && request.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            D d10 = this.cacheResponse;
            C4448t.c(d10);
            return d10.c().getMaxAgeSeconds() == -1 && this.expires == null;
        }

        public final b b() {
            b bVarC = c();
            return (bVarC.getNetworkRequest() == null || !this.request.b().getOnlyIfCached()) ? bVarC : new b(null, null);
        }
    }

    public b(B b10, D d10) {
        this.networkRequest = b10;
        this.cacheResponse = d10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final D getCacheResponse() {
        return this.cacheResponse;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final B getNetworkRequest() {
        return this.networkRequest;
    }
}
