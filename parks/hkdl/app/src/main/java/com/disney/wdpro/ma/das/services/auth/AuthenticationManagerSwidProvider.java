package com.disney.wdpro.ma.das.services.auth;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/auth/AuthenticationManagerSwidProvider;", "Lnx/b;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "getGuestSwid", "()Ljava/lang/String;", "getAccessToken", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthenticationManagerSwidProvider implements b {
    private final AuthenticationManager authenticationManager;

    @Inject
    public AuthenticationManagerSwidProvider(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authenticationManager = authenticationManager;
    }

    @Override // nx.b
    public String getAccessToken() {
        return null;
    }

    @Override // nx.b
    public String getGuestSwid() {
        return this.authenticationManager.getUserSwid();
    }
}
