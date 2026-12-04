package E7;

import io.realm.M;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.utils.c0;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import qb.B;
import qb.D;
import qb.w;
import za.G;

/* JADX INFO: compiled from: LastModifiedInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LE7/l;", "Lqb/w;", "<init>", "()V", "", "url", "c", "(Ljava/lang/String;)Ljava/lang/String;", "lastModified", "Lza/G;", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l implements w {
    private final String c(String url) {
        M mC = z0.a.c();
        try {
            LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) mC.x1(LastModifiedRealmObject.class).t("url", url).x();
            LastModifiedRealmObject lastModifiedRealmObject2 = lastModifiedRealmObject != null ? (LastModifiedRealmObject) mC.U0(lastModifiedRealmObject) : null;
            Ia.b.a(mC, (Throwable) null);
            if (lastModifiedRealmObject2 != null) {
                return lastModifiedRealmObject2.an();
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

    private final void d(final String url, final String lastModified) {
        if (lastModified != null) {
            final M mC = z0.a.c();
            try {
                mC.k1(new M.a() { // from class: E7.k
                    @Override // io.realm.M.a
                    public final void a(M m) {
                        l.e(mC, url, lastModified, m);
                    }
                });
                G g = G.a;
                Ia.b.a(mC, (Throwable) null);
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
    public static final void e(M m, String str, String str2, M m2) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject == null) {
            lastModifiedRealmObject = (LastModifiedRealmObject) m.g1(LastModifiedRealmObject.class);
        }
        lastModifiedRealmObject.dn(str);
        lastModifiedRealmObject.cn(str2);
        lastModifiedRealmObject.bn(c0.a.b());
    }

    public D a(w.a chain) {
        B b;
        t.f(chain, "chain");
        B bRequest = chain.request();
        String string = bRequest.j().toString();
        String strC = c(string);
        if (strC != null && (b = bRequest.h().e("If-Modified-Since", strC).g(bRequest.g(), bRequest.a()).b()) != null) {
            bRequest = b;
        }
        D dB = chain.b(bRequest);
        if (dB.W()) {
            d(string, D.P(dB, "Last-Modified", (String) null, 2, (Object) null));
        }
        return dB;
    }
}
