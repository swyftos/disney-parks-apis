package V7;

import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import retrofit2.Response;

/* JADX INFO: compiled from: StartupResponseBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"T", "Lretrofit2/Response;", "response", "a", "(Lretrofit2/Response;)Ljava/lang/Object;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class P {
    public static final <T> T a(Response<T> response) throws ServerErrorException {
        C4448t.f(response, "response");
        T tBody = response.body();
        if (response.code() != 200 || tBody == null) {
            throw p334z7.a.b(response, null, 1, null);
        }
        return tBody;
    }
}
