package T7;

import A7.FutureMultiAssignRequest;
import io.realm.C3483f0;
import io.realm.M;
import java.io.IOException;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.FutureMultiAssignService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: FutureMultiAssignLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LT7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;", "futureMultiAssignService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;)V", "", "ticketNo", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "e", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "response", "Lza/G;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;)V", "d", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "LA7/i;", "request", "f", "(Ljava/lang/String;LA7/i;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FutureMultiAssignService futureMultiAssignService;

    @p139k7.a
    public b(FutureMultiAssignService futureMultiAssignService) {
        C4448t.f(futureMultiAssignService, "futureMultiAssignService");
        this.futureMultiAssignService = futureMultiAssignService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(M m10, FutureMultiAssignResponse futureMultiAssignResponse, M m11) {
        C3483f0<FutureMultiAssignResponse> c3483f0W = m10.x1(FutureMultiAssignResponse.class).w();
        C4448t.c(c3483f0W);
        for (FutureMultiAssignResponse futureMultiAssignResponse2 : c3483f0W) {
            FutureMultiAssignUser futureMultiAssignUserHn = futureMultiAssignResponse2.Hn();
            if (futureMultiAssignUserHn != null) {
                futureMultiAssignUserHn.zn();
            }
            FutureMultiAssignedMember futureMultiAssignedMemberFn = futureMultiAssignResponse2.Fn();
            if (futureMultiAssignedMemberFn != null) {
                futureMultiAssignedMemberFn.zn();
            }
            Iterator<FutureMultiAssignableGroup> it = futureMultiAssignResponse2.Gn().iterator();
            while (it.hasNext()) {
                it.next().Gn().n();
            }
        }
        c3483f0W.a();
        m10.t1(futureMultiAssignResponse);
    }

    public final void b(final FutureMultiAssignResponse response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: T7.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    b.c(mC, response, m10);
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

    public final FutureMultiAssignResponse d() throws IOException {
        M mC = B0.f46809a.c();
        try {
            FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) mC.x1(FutureMultiAssignResponse.class).x();
            FutureMultiAssignResponse futureMultiAssignResponse2 = futureMultiAssignResponse != null ? (FutureMultiAssignResponse) mC.N0(futureMultiAssignResponse) : null;
            Ia.b.a(mC, null);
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
        C4448t.f(ticketNo, "ticketNo");
        FutureMultiAssignResponse futureMultiAssignResponseBody = this.futureMultiAssignService.requestFutureMultiAssignInformation(ticketNo).execute().body();
        if (futureMultiAssignResponseBody != null) {
            return futureMultiAssignResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final FutureMultiAssignResponse f(String ticketNo, FutureMultiAssignRequest request) throws ServerErrorException {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(request, "request");
        FutureMultiAssignResponse futureMultiAssignResponseBody = this.futureMultiAssignService.requestFutureMultiAssignRegister(ticketNo, request).execute().body();
        if (futureMultiAssignResponseBody != null) {
            return futureMultiAssignResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }
}
