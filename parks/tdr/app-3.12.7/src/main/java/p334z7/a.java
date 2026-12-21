package p334z7;

import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import retrofit2.Response;

/* JADX INFO: compiled from: ServerErrorException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lretrofit2/Response;", "", "cause", "Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ServerErrorException;", "a", "(Lretrofit2/Response;Ljava/lang/Throwable;)Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ServerErrorException;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final ServerErrorException a(Response<?> response, Throwable th) {
        C4448t.f(response, "<this>");
        B request = response.raw().getRequest();
        return new ServerErrorException("method=" + request.getMethod() + " endpoint=" + request.getUrl().d() + " responseCode=" + response.code(), th);
    }

    public static /* synthetic */ ServerErrorException b(Response response, Throwable th, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th = null;
        }
        return a(response, th);
    }
}
