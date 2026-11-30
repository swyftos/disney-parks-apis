package com.disney.wdpro.magicble.auth;

import com.disney.wdpro.httpclient.authentication.model.g;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/magicble/auth/MbleOAuthListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lcom/disney/wdpro/magicble/manager/MbleManager;", "manager", "<init>", "(Lcom/disney/wdpro/magicble/manager/MbleManager;)V", "", "isLoggedIn", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "trustLevel", "", "onStartup", "(ZLcom/disney/wdpro/httpclient/authentication/model/g;)V", "onLogin", "()V", "onLogout", "onLogoutFromCurrentApp", "Lcom/disney/wdpro/magicble/manager/MbleManager;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleOAuthListener implements OAuthListener {

    @NotNull
    private final MbleManager manager;

    public MbleOAuthListener(@NotNull MbleManager mbleManager) {
        Intrinsics.checkNotNullParameter(mbleManager, "manager");
        this.manager = mbleManager;
    }

    public void onLogin() {
        this.manager.start();
    }

    public void onLogout() {
        this.manager.stop();
    }

    public void onLogoutFromCurrentApp() {
        this.manager.stop();
    }

    public /* bridge */ /* synthetic */ void onNewUserData() {
        super/*com.disney.wdpro.httpclient.authentication.g*/.onNewUserData();
    }

    public void onStartup(boolean isLoggedIn, @NotNull g trustLevel) {
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        super.onStartup(isLoggedIn, trustLevel);
        this.manager.initialize();
        if (isLoggedIn) {
            this.manager.start();
        }
    }

    public /* bridge */ /* synthetic */ void showSignIn() {
        super/*com.disney.wdpro.httpclient.authentication.g*/.showSignIn();
    }
}
