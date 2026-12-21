package com.disney.wdpro.profile_ui.wallet.rest;

import com.akamai.botman.CYFMonitor;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalletIdApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/WalletIdApiClient;", "", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "profileConfig", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "getWalletToken", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletTokenResponse;", "tokenData", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData;", "getWalletToken$profile_ui_release", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class WalletIdApiClient {
    private final OAuthApiClient oAuthApiClient;
    private final ParkAppConfiguration parkAppConfiguration;
    private final ProfileConfiguration profileConfig;

    @Inject
    public WalletIdApiClient(OAuthApiClient oAuthApiClient, ProfileConfiguration profileConfiguration, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfig");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.oAuthApiClient = oAuthApiClient;
        this.profileConfig = profileConfiguration;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public final WalletTokenResponse getWalletToken$profile_ui_release(TokenData tokenData) {
        Intrinsics.checkNotNullParameter(tokenData, "tokenData");
        String str = String.format("%s/%s/Android", Arrays.copyOf(new Object[]{this.parkAppConfiguration.getAppIdentifier(), this.parkAppConfiguration.getAppVersionName()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Object payload = this.oAuthApiClient.post(this.profileConfig.getWalletIdConfig().getTokenUrl(), WalletTokenResponse.class).withGuestAuthentication().appendPath("wallet").appendPath(C4Replicator.REPLICATOR_AUTH_TOKEN).withHeader("Cache-Control", "no-store").withHeader(AbstractCBLWebSocket.HEADER_USER_AGENT, str).withHeader("X-acf-sensor-data", CYFMonitor.getSensorData()).acceptsJson().setJsonContentType().withBody(tokenData).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "oAuthApiClient.post(prof…       .execute().payload");
        return (WalletTokenResponse) payload;
    }
}
