package com.disney.wdpro.magicble.auth;

import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/magicble/auth/MbleOAuthListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "manager", "Lcom/disney/wdpro/magicble/manager/MbleManager;", "<init>", "(Lcom/disney/wdpro/magicble/manager/MbleManager;)V", "onStartup", "", "isLoggedIn", "", "trustLevel", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "onLogin", "onLogout", "onLogoutFromCurrentApp", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public void onStartup(boolean isLoggedIn, @NotNull TrustLevel trustLevel) {
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        super.onStartup(isLoggedIn, trustLevel);
        this.manager.initialize();
        if (isLoggedIn) {
            this.manager.start();
        }
    }
}
