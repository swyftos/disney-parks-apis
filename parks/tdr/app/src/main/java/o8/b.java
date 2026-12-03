package o8;

import io.realm.M;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;
import jp.tokyodisneyresort.portalapp.domain.spotlight.SpotlightService;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: SpotlightLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo8/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;", "spotlightService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "spotlightResponse", "Lza/G;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;)V", "b", "a", "Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SpotlightService spotlightService;

    @p042o7.a
    public b(SpotlightService spotlightService) {
        t.f(spotlightService, "spotlightService");
        this.spotlightService = spotlightService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m, SpotlightResponse spotlightResponse, M m2) {
        m.x1(SpotlightBanner.class).w().a();
        m.x1(SpotlightButton.class).w().a();
        m.x1(Spotlight.class).w().a();
        m.x1(SpotlightResponse.class).w().a();
        m.r1(spotlightResponse);
    }

    public final SpotlightResponse b() {
        M mC = z0.a.c();
        try {
            SpotlightResponse spotlightResponse = (SpotlightResponse) mC.x1(SpotlightResponse.class).x();
            SpotlightResponse spotlightResponse2 = spotlightResponse != null ? (SpotlightResponse) mC.U0(spotlightResponse) : null;
            Ia.b.a(mC, (Throwable) null);
            return spotlightResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final SpotlightResponse c() {
        return (SpotlightResponse) this.spotlightService.requestSpotlight().execute().body();
    }

    public final void d(final SpotlightResponse spotlightResponse) {
        t.f(spotlightResponse, "spotlightResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: o8.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    b.e(mC, spotlightResponse, m);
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
