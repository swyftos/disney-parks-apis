package l20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0015"}, d2 = {"Ll20/h0;", "Ll20/g0;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Ll20/e;", "gamEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticaManager", "<init>", "(Lcom/disney/wdpro/httpclient/y;Ll20/e;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "id", "type", "Lcom/disney/wdpro/httpclient/f0;", "Ll20/d;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/httpclient/y;", "Ll20/e;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class h0 implements g0 {
    private final AuthenticationManager authenticaManager;
    private final e gamEnvironment;
    private final com.disney.wdpro.httpclient.y httpApiClient;
    public static final int $stable = 8;

    @Inject
    public h0(com.disney.wdpro.httpclient.y yVar, e eVar, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(eVar, "gamEnvironment");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticaManager");
        this.httpApiClient = yVar;
        this.gamEnvironment = eVar;
        this.authenticaManager = authenticationManager;
    }

    @Override // l20.g0
    public com.disney.wdpro.httpclient.f0<EntitlementResponse> a(String id, String type) throws IOException {
        Intrinsics.checkNotNullParameter(id, "id");
        com.disney.wdpro.httpclient.l.d dVarD = com.disney.wdpro.httpclient.y.a.d(this.httpApiClient.c(this.gamEnvironment.h(), EntitlementResponse.class), (List) null, 1, (Object) null).x(new com.disney.wdpro.httpclient.h.a()).t("swid", this.authenticaManager.getUserSwid()).u("id-value", id).r(EntitlementError.class).m().d();
        if (type != null) {
            dVarD.u("id-type", type);
        }
        com.disney.wdpro.httpclient.f0<EntitlementResponse> f0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }
}
