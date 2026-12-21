package com.go.disney.disneycruise.athome.hybrid.plugin;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthTokenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;", "", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "accessToken", "", "getAccessToken", "()Ljava/lang/String;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AuthTokenStore {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AuthenticationManager authenticationManager;

    @Inject
    public AuthTokenStore(AuthenticationManager authenticationManager, AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.authenticationManager = authenticationManager;
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public final String getAccessToken() {
        if (!this.authenticationManager.isUserAuthenticated()) {
            return null;
        }
        try {
            AuthenticationManager authenticationManager = this.authenticationManager;
            return authenticationManager.getAuthToken("com.disney.android.guest", authenticationManager.getUserSwid(), false);
        } catch (Exception e) {
            this.atHomeAnalytics.recordHandledException(e);
            return null;
        }
    }
}
