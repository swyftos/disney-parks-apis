package com.disney.wdpro.park.listeners;

import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/listeners/a;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lcom/disney/wdpro/park/adobe/q;", "mobileAdobeCampaignHelper", "<init>", "(Lcom/disney/wdpro/park/adobe/q;)V", "", "onNewUserData", "()V", "showSignIn", "onLogin", "onLogout", "onLogoutFromCurrentApp", "Lcom/disney/wdpro/park/adobe/q;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements OAuthListener {
    public static final int $stable = 8;

    @NotNull
    private final q mobileAdobeCampaignHelper;

    public a(@NotNull q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "mobileAdobeCampaignHelper");
        this.mobileAdobeCampaignHelper = qVar;
    }

    public void onLogin() {
        this.mobileAdobeCampaignHelper.u();
    }

    public void onLogout() {
        this.mobileAdobeCampaignHelper.v();
    }

    public void onLogoutFromCurrentApp() {
    }

    public void onNewUserData() {
    }

    public /* bridge */ void onStartup(boolean z, @NotNull TrustLevel trustLevel) {
        super.onStartup(z, trustLevel);
    }

    public void showSignIn() {
    }
}
