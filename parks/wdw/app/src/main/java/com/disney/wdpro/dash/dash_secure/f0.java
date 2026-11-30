package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/f0;", "", "Lcom/disney/wdpro/dash/dash_secure/a;", "dashSecureApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/dash/dash_secure/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "a", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/dash_secure/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f0 {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final a dashSecureApiClient;

    @Inject
    public f0(@NotNull a aVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(aVar, "dashSecureApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.dashSecureApiClient = aVar;
        this.authenticationManager = authenticationManager;
    }

    @Nullable
    public final String a() {
        try {
            if (!this.authenticationManager.isUserAuthenticated() || this.authenticationManager.getUserSwid() == null) {
                return null;
            }
            return this.dashSecureApiClient.getSessionId();
        } catch (Exception unused) {
            return null;
        }
    }
}
