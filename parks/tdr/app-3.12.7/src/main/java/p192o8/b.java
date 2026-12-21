package p192o8;

import io.realm.M;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;
import jp.tokyodisneyresort.portalapp.domain.spotlight.SpotlightService;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: SpotlightLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo8/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;", "spotlightService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;)V", "Lretrofit2/Response;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "d", "()Lretrofit2/Response;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "spotlightResponse", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;)V", "b", "a", "Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SpotlightService spotlightService;

    @a
    public b(SpotlightService spotlightService) {
        C4448t.f(spotlightService, "spotlightService");
        this.spotlightService = spotlightService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(M m10, SpotlightResponse spotlightResponse, M m11) {
        m10.x1(SpotlightBanner.class).w().a();
        m10.x1(SpotlightButton.class).w().a();
        m10.x1(Spotlight.class).w().a();
        m10.x1(SpotlightResponse.class).w().a();
        m10.r1(spotlightResponse);
    }

    public final SpotlightResponse b() throws IOException {
        M mC = B0.f46809a.c();
        try {
            SpotlightResponse spotlightResponse = (SpotlightResponse) mC.x1(SpotlightResponse.class).x();
            SpotlightResponse spotlightResponse2 = spotlightResponse != null ? (SpotlightResponse) mC.N0(spotlightResponse) : null;
            Ia.b.a(mC, null);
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
        return d().body();
    }

    public final Response<SpotlightResponse> d() throws IOException {
        Response<SpotlightResponse> responseExecute = this.spotlightService.requestSpotlight().execute();
        C4448t.e(responseExecute, "execute(...)");
        return responseExecute;
    }

    public final void e(final SpotlightResponse spotlightResponse) throws IOException {
        C4448t.f(spotlightResponse, "spotlightResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: o8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    b.f(mC, spotlightResponse, m10);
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
