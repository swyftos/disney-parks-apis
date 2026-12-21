package B7;

import io.realm.M;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import p221qb.D;
import p221qb.w;
import p337za.G;

/* JADX INFO: compiled from: LastModifiedInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LB7/l;", "Lqb/w;", "<init>", "()V", "", "url", "c", "(Ljava/lang/String;)Ljava/lang/String;", "lastModified", "Lza/G;", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l implements w {
    private final String c(String url) throws IOException {
        M mC = B0.f46809a.c();
        try {
            LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) mC.x1(LastModifiedRealmObject.class).t("url", url).x();
            LastModifiedRealmObject lastModifiedRealmObject2 = lastModifiedRealmObject != null ? (LastModifiedRealmObject) mC.N0(lastModifiedRealmObject) : null;
            Ia.b.a(mC, null);
            if (lastModifiedRealmObject2 != null) {
                return lastModifiedRealmObject2.Gn();
            }
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    private final void d(final String url, final String lastModified) throws IOException {
        if (lastModified != null) {
            final M mC = B0.f46809a.c();
            try {
                mC.k1(new M.a() { // from class: B7.k
                    @Override // io.realm.M.a
                    public final void a(M m10) {
                        l.e(mC, url, lastModified, m10);
                    }
                });
                G g10 = G.f62060a;
                Ia.b.a(mC, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m10, String str, String str2, M m11) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m10.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject == null) {
            lastModifiedRealmObject = (LastModifiedRealmObject) m10.g1(LastModifiedRealmObject.class);
        }
        lastModifiedRealmObject.Jn(str);
        lastModifiedRealmObject.In(str2);
        lastModifiedRealmObject.Hn(C4369e0.f46862a.b());
    }

    @Override // p221qb.w
    public D a(w.a chain) throws IOException {
        B b10;
        C4448t.f(chain, "chain");
        B bRequest = chain.request();
        String url = bRequest.getUrl().getUrl();
        String strC = c(url);
        if (strC != null && (b10 = bRequest.h().c("If-Modified-Since", strC).e(bRequest.getMethod(), bRequest.getBody()).b()) != null) {
            bRequest = b10;
        }
        D dB = chain.b(bRequest);
        if (dB.Z()) {
            d(url, D.K(dB, "Last-Modified", null, 2, null));
        }
        return dB;
    }
}
