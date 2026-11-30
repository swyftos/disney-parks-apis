package com.disney.wdpro.park.braze;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/braze/e;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/braze/c;Lcom/disney/wdpro/commons/i18n/a;)V", "", "onNewUserData", "()V", "onLogoutFromCurrentApp", "onLogout", "onLogin", "showSignIn", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/braze/c;", "Lcom/disney/wdpro/commons/i18n/a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements OAuthListener {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final c brazeHelper;

    @NotNull
    private final com.disney.wdpro.commons.i18n.a disneyLocale;

    public e(@NotNull AuthenticationManager authenticationManager, @NotNull c cVar, @NotNull com.disney.wdpro.commons.i18n.a aVar) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.authenticationManager = authenticationManager;
        this.brazeHelper = cVar;
        this.disneyLocale = aVar;
    }

    public void onLogin() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid != null) {
            this.brazeHelper.changeUser(userSwid);
            this.brazeHelper.e("loggedIn", true);
            c cVar = this.brazeHelper;
            String strA = this.disneyLocale.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getLanguage(...)");
            cVar.b("language", strA);
        }
    }

    public void onLogout() {
        this.brazeHelper.e("loggedIn", false);
    }

    public void onLogoutFromCurrentApp() {
        this.brazeHelper.e("loggedIn", false);
    }

    public void onNewUserData() {
    }

    public /* bridge */ void onStartup(boolean z, @NotNull TrustLevel trustLevel) {
        super.onStartup(z, trustLevel);
    }

    public void showSignIn() {
    }
}
