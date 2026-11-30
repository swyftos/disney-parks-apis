package com.disney.wdpro.shdr.deeplink;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.shdr.deeplink.di.DeepLinkEnvironment;
import com.disney.wdpro.shdr.deeplink.model.DeepLinkResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/shdr/deeplink/AppLinkApiImpl;", "", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/shdr/deeplink/di/DeepLinkEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/shdr/deeplink/di/DeepLinkEnvironment;)V", "requestDeepLinkPath", "Lcom/disney/wdpro/shdr/deeplink/model/DeepLinkResponse;", "appLinkContainUUIDUrl", "", "deeplink_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppLinkApiImpl {
    private final DeepLinkEnvironment environment;
    private final OAuthApiClient oAuthApiClient;

    @Inject
    public AppLinkApiImpl(OAuthApiClient oAuthApiClient, DeepLinkEnvironment environment) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.oAuthApiClient = oAuthApiClient;
        this.environment = environment;
    }

    public final DeepLinkResponse requestDeepLinkPath(String appLinkContainUUIDUrl) {
        Intrinsics.checkNotNullParameter(appLinkContainUUIDUrl, "appLinkContainUUIDUrl");
        Object payload = this.oAuthApiClient.get(this.environment.getAppLinkBaseUrl(), DeepLinkResponse.class).withPublicAuthentication().appendEncodedPath("app-admin-service/api/v1/deeplink").withParam("linkUrl", appLinkContainUUIDUrl).acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (DeepLinkResponse) payload;
    }
}
