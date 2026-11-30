package com.disney.wdpro.park.linking;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/linking/h0;", "Lcom/disney/wdpro/park/linking/g0;", "Lcom/disney/wdpro/httpclient/x;", "httpApiClient", "Lcom/disney/wdpro/park/linking/e;", "gamEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticaManager", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/park/linking/e;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "id", com.disney.wdpro.park.r.DLR_ENTITY_TYPE_KEY, "Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/park/linking/d;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/park/linking/e;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h0 implements g0 {

    @NotNull
    private static final String ID_PARAM_NAME = "id-value";

    @NotNull
    private static final String SWID_PARAM_NAME = "swid";

    @NotNull
    private static final String TYPE_PARAM_NAME = "id-type";

    @NotNull
    private final AuthenticationManager authenticaManager;

    @NotNull
    private final e gamEnvironment;

    @NotNull
    private final com.disney.wdpro.httpclient.x httpApiClient;
    public static final int $stable = 8;

    @Inject
    public h0(@NotNull com.disney.wdpro.httpclient.x xVar, @NotNull e eVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(xVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(eVar, "gamEnvironment");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticaManager");
        this.httpApiClient = xVar;
        this.gamEnvironment = eVar;
        this.authenticaManager = authenticationManager;
    }

    @Override // com.disney.wdpro.park.linking.g0
    @NotNull
    public com.disney.wdpro.httpclient.e0<EntitlementResponse> a(@NotNull String id, @Nullable String type) throws IOException {
        Intrinsics.checkNotNullParameter(id, "id");
        com.disney.wdpro.httpclient.l.d dVarD = com.disney.wdpro.httpclient.x.a.d(this.httpApiClient.c(this.gamEnvironment.p(), EntitlementResponse.class), (List) null, 1, (Object) null).y(new com.disney.wdpro.httpclient.h.a()).t("swid", this.authenticaManager.getUserSwid()).u(ID_PARAM_NAME, id).r(EntitlementError.class).m().d();
        if (type != null) {
            dVarD.u(TYPE_PARAM_NAME, type);
        }
        com.disney.wdpro.httpclient.e0<EntitlementResponse> e0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }
}
