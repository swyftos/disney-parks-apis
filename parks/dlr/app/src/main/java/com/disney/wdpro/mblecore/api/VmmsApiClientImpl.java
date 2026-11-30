package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.mblecore.api.model.VmmsTokenListResponse;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mblecore/api/VmmsApiClientImpl;", "Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "Lcom/disney/wdpro/mblecore/api/UrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "userInfo", "<init>", "(Lcom/disney/wdpro/mblecore/api/UrlBuilder;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/mblecore/common/MbleUserInfo;)V", "", "swid", "Lcom/disney/wdpro/mblecore/api/model/VmmsTokenListResponse;", "getTokens", "(Ljava/lang/String;)Lcom/disney/wdpro/mblecore/api/model/VmmsTokenListResponse;", "Lcom/disney/wdpro/mblecore/api/UrlBuilder;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VmmsApiClientImpl implements VmmsApiClient {

    @NotNull
    private final l httpApiClient;

    @NotNull
    private final UrlBuilder urlBuilder;

    @NotNull
    private final MbleUserInfo userInfo;

    @Inject
    public VmmsApiClientImpl(@NotNull UrlBuilder urlBuilder, @NotNull l lVar, @NotNull MbleUserInfo mbleUserInfo) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(mbleUserInfo, "userInfo");
        this.urlBuilder = urlBuilder;
        this.httpApiClient = lVar;
        this.userInfo = mbleUserInfo;
    }

    @Override // com.disney.wdpro.mblecore.api.VmmsApiClient
    @NotNull
    public VmmsTokenListResponse getTokens(@NotNull String swid) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        l.d dVarR = this.httpApiClient.g(this.urlBuilder.buildTokenListUrl(swid), VmmsTokenListResponse.class).r(i0.class);
        w mbleAuthInterceptor = this.userInfo.getMbleAuthInterceptor();
        if (mbleAuthInterceptor != null) {
            dVarR.x(mbleAuthInterceptor);
            dVarR.z(mbleAuthInterceptor);
        }
        Object objC = dVarR.i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (VmmsTokenListResponse) objC;
    }
}
