package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.Interceptor;
import com.disney.wdpro.httpclient.ServerError;
import com.disney.wdpro.mblecore.api.model.VmmsTokenListResponse;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VmmsApiClientImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mblecore/api/VmmsApiClientImpl;", "Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "urlBuilder", "Lcom/disney/wdpro/mblecore/api/UrlBuilder;", "httpApiClient", "Lcom/disney/wdpro/httpclient/HttpApiClient;", "userInfo", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "<init>", "(Lcom/disney/wdpro/mblecore/api/UrlBuilder;Lcom/disney/wdpro/httpclient/HttpApiClient;Lcom/disney/wdpro/mblecore/common/MbleUserInfo;)V", "getTokens", "Lcom/disney/wdpro/mblecore/api/model/VmmsTokenListResponse;", "swid", "", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VmmsApiClientImpl implements VmmsApiClient {
    private final HttpApiClient httpApiClient;
    private final UrlBuilder urlBuilder;
    private final MbleUserInfo userInfo;

    @Inject
    public VmmsApiClientImpl(UrlBuilder urlBuilder, HttpApiClient httpApiClient, MbleUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.urlBuilder = urlBuilder;
        this.httpApiClient = httpApiClient;
        this.userInfo = userInfo;
    }

    @Override // com.disney.wdpro.mblecore.api.VmmsApiClient
    public VmmsTokenListResponse getTokens(String swid) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        HttpApiClient.RequestBuilder requestBuilderWithErrorPayload = this.httpApiClient.get(this.urlBuilder.buildTokenListUrl(swid), VmmsTokenListResponse.class).withErrorPayload(ServerError.class);
        Interceptor mbleAuthInterceptor = this.userInfo.getMbleAuthInterceptor();
        if (mbleAuthInterceptor != null) {
            requestBuilderWithErrorPayload.withRequestInterceptor(mbleAuthInterceptor);
            requestBuilderWithErrorPayload.withResponseInterceptor(mbleAuthInterceptor);
        }
        Object payload = requestBuilderWithErrorPayload.execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (VmmsTokenListResponse) payload;
    }
}
