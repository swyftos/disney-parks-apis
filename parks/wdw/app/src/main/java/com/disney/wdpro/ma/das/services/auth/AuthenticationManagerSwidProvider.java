package com.disney.wdpro.ma.das.services.auth;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/services/auth/AuthenticationManagerSwidProvider;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "getGuestSwid", _UrlKt.FRAGMENT_ENCODE_SET, "getAccessToken", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthenticationManagerSwidProvider implements DisneyMagicAccessAuthProvider {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Inject
    public AuthenticationManagerSwidProvider(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authenticationManager = authenticationManager;
    }

    @Nullable
    public String getAccessToken() {
        return null;
    }

    @Nullable
    public String getGuestSwid() {
        return this.authenticationManager.getUserSwid();
    }
}
