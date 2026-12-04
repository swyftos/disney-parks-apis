package Y7;

import io.realm.M;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: LocationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LY7/b;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/realm/LatestLatLng;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/realm/LatestLatLng;", "latestLatLng", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/realm/LatestLatLng;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    @p042o7.a
    public b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(M m, LatestLatLng latestLatLng, M m2) {
        m.x1(LatestLatLng.class).w().a();
        m.r1(latestLatLng);
    }

    public final LatestLatLng b() {
        LatestLatLng latestLatLng;
        M mC = z0.a.c();
        try {
            LatestLatLng latestLatLng2 = (LatestLatLng) mC.x1(LatestLatLng.class).x();
            if (latestLatLng2 == null || (latestLatLng = (LatestLatLng) mC.U0(latestLatLng2)) == null) {
                latestLatLng = new LatestLatLng(0.0d, 0.0d, new Date(0L));
            }
            Ia.b.a(mC, (Throwable) null);
            return latestLatLng;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void c(final LatestLatLng latestLatLng) {
        t.f(latestLatLng, "latestLatLng");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: Y7.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    b.d(mC, latestLatLng, m);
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
