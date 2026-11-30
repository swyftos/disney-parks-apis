package com.disney.wdpro.profile_ui.wallet.rest;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.virtualqueue.service.VirtualQueueConstants;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import ke.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/WalletIdApiClient;", "", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfig", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData;", "tokenData", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletTokenResponse;", "getWalletToken$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData;)Lcom/disney/wdpro/profile_ui/wallet/rest/WalletTokenResponse;", "getWalletToken", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "Lcom/disney/wdpro/commons/n;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalletIdApiClient {
    public static final String SENSOR_DATA_HEADER = "X-acf-sensor-data";
    public static final String USER_AGENT_VALUE = "%s/%s/Android";
    private final y oAuthApiClient;
    private final n parkAppConfiguration;
    private final ProfileConfiguration profileConfig;

    @Inject
    public WalletIdApiClient(y yVar, ProfileConfiguration profileConfiguration, n nVar) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfig");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.oAuthApiClient = yVar;
        this.profileConfig = profileConfiguration;
        this.parkAppConfiguration = nVar;
    }

    public final WalletTokenResponse getWalletToken$profile_ui_release(TokenData tokenData) {
        Intrinsics.checkNotNullParameter(tokenData, "tokenData");
        String str = String.format(USER_AGENT_VALUE, Arrays.copyOf(new Object[]{this.parkAppConfiguration.c(), this.parkAppConfiguration.f()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Object objC = y.a.d(this.oAuthApiClient.d(this.profileConfig.getWalletIdConfig().getTokenUrl(), WalletTokenResponse.class), (List) null, 1, (Object) null).g("wallet").g("token").t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, "no-store").t("User-Agent", str).t(SENSOR_DATA_HEADER, a.a()).d().m().p(tokenData).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (WalletTokenResponse) objC;
    }
}
