package E7;

import G7.APIErrorResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import qb.D;
import qb.w;

/* JADX INFO: compiled from: ApiErrorInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LE7/d;", "Lqb/w;", "<init>", "()V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements w {
    public D a(w.a chain) throws ApiException, ServerErrorException, UnavailableException {
        t.f(chain, "chain");
        D dB = chain.b(chain.request());
        int iK = dB.k();
        if (dB.W() || iK == 304) {
            return dB;
        }
        APIErrorResponse aPIErrorResponseJ = B7.a.a.j(dB);
        dB.close();
        if (aPIErrorResponseJ != null) {
            throw new ApiException(aPIErrorResponseJ.a());
        }
        switch (iK) {
            case 502:
            case 503:
            case 504:
                throw new UnavailableException();
            default:
                throw new ServerErrorException();
        }
    }
}
