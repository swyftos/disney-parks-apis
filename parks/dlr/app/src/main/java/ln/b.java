package ln;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b implements e<a> {
    private final j<f> authenticationManagerProvider;
    private final j<c> dlrParkReservationEnvironmentProvider;
    private final j<y> httpApiClientProvider;

    private b(j<c> jVar, j<y> jVar2, j<f> jVar3) {
        this.dlrParkReservationEnvironmentProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static b a(j<c> jVar, j<y> jVar2, j<f> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(c cVar, y yVar, f fVar) {
        return new a(cVar, yVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((c) this.dlrParkReservationEnvironmentProvider.get(), (y) this.httpApiClientProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
