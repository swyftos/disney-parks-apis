package H7;

import io.realm.M;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.AppVersionService;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: AppVersionLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LH7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/AppVersionService;", "appVersionService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/AppVersionService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationUpdateResponse;", "response", "Lza/G;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationUpdateResponse;)V", "c", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationUpdateResponse;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/AppVersionService;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/apis/AppVersionService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AppVersionService appVersionService;

    @p139k7.a
    public b(AppVersionService appVersionService) {
        C4448t.f(appVersionService, "appVersionService");
        this.appVersionService = appVersionService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m10, ApplicationUpdateResponse applicationUpdateResponse, M m11) {
        m10.x1(ApplicationUpdateResponse.class).w().a();
        m10.r1(applicationUpdateResponse);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AppVersionService getAppVersionService() {
        return this.appVersionService;
    }

    public final ApplicationUpdateResponse c() throws IOException {
        M mC = B0.f46809a.c();
        try {
            ApplicationUpdateResponse applicationUpdateResponse = (ApplicationUpdateResponse) mC.x1(ApplicationUpdateResponse.class).x();
            ApplicationUpdateResponse applicationUpdateResponse2 = applicationUpdateResponse != null ? (ApplicationUpdateResponse) mC.N0(applicationUpdateResponse) : null;
            Ia.b.a(mC, null);
            return applicationUpdateResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void d(final ApplicationUpdateResponse response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: H7.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    b.e(mC, response, m10);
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
