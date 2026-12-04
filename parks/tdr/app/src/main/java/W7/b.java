package W7;

import D7.FutureMultiAssignRequest;
import io.realm.C1508f0;
import io.realm.M;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.FutureMultiAssignService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: FutureMultiAssignLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LW7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;", "futureMultiAssignService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;)V", "", "ticketNo", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "e", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "response", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;)V", "d", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "LD7/i;", "request", "f", "(Ljava/lang/String;LD7/i;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FutureMultiAssignService futureMultiAssignService;

    @p042o7.a
    public b(FutureMultiAssignService futureMultiAssignService) {
        t.f(futureMultiAssignService, "futureMultiAssignService");
        this.futureMultiAssignService = futureMultiAssignService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(M m, FutureMultiAssignResponse futureMultiAssignResponse, M m2) {
        C1508f0<FutureMultiAssignResponse> c1508f0W = m.x1(FutureMultiAssignResponse.class).w();
        t.c(c1508f0W);
        for (FutureMultiAssignResponse futureMultiAssignResponse2 : c1508f0W) {
            FutureMultiAssignUser futureMultiAssignUserBn = futureMultiAssignResponse2.bn();
            if (futureMultiAssignUserBn != null) {
                futureMultiAssignUserBn.Tm();
            }
            FutureMultiAssignedMember futureMultiAssignedMemberZm = futureMultiAssignResponse2.Zm();
            if (futureMultiAssignedMemberZm != null) {
                futureMultiAssignedMemberZm.Tm();
            }
            Iterator<FutureMultiAssignableGroup> it = futureMultiAssignResponse2.an().iterator();
            while (it.hasNext()) {
                it.next().an().n();
            }
        }
        c1508f0W.a();
        m.t1(futureMultiAssignResponse);
    }

    public final void b(final FutureMultiAssignResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: W7.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    b.c(mC, response, m);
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

    public final FutureMultiAssignResponse d() {
        M mC = z0.a.c();
        try {
            FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) mC.x1(FutureMultiAssignResponse.class).x();
            FutureMultiAssignResponse futureMultiAssignResponse2 = futureMultiAssignResponse != null ? (FutureMultiAssignResponse) mC.U0(futureMultiAssignResponse) : null;
            Ia.b.a(mC, (Throwable) null);
            return futureMultiAssignResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final FutureMultiAssignResponse e(String ticketNo) throws ServerErrorException {
        t.f(ticketNo, "ticketNo");
        FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) this.futureMultiAssignService.requestFutureMultiAssignInformation(ticketNo).execute().body();
        if (futureMultiAssignResponse != null) {
            return futureMultiAssignResponse;
        }
        throw new ServerErrorException();
    }

    public final FutureMultiAssignResponse f(String ticketNo, FutureMultiAssignRequest request) throws ServerErrorException {
        t.f(ticketNo, "ticketNo");
        t.f(request, "request");
        FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) this.futureMultiAssignService.requestFutureMultiAssignRegister(ticketNo, request).execute().body();
        if (futureMultiAssignResponse != null) {
            return futureMultiAssignResponse;
        }
        throw new ServerErrorException();
    }
}
