package com.disney.wdpro.park.contentsquare;

import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/contentsquare/l;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Ldn/b;", "screenReporter", "<init>", "(Ldn/b;)V", "", "isLoggedIn", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "", "onStartup", "(ZLcom/disney/wdpro/httpclient/authentication/model/TrustLevel;)V", "onLogin", "()V", "onLogout", "onLogoutFromCurrentApp", "onNewUserData", "showSignIn", "Ldn/b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l implements OAuthListener {
    public static final int $stable = 8;

    @NotNull
    private final dn.b screenReporter;

    @Inject
    public l(@NotNull dn.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "screenReporter");
        this.screenReporter = bVar;
    }

    public void onLogin() {
        this.screenReporter.onLogin();
    }

    public void onLogout() {
        this.screenReporter.onLogout();
    }

    public void onLogoutFromCurrentApp() {
        this.screenReporter.onLogout();
    }

    public void onNewUserData() {
    }

    public void onStartup(boolean isLoggedIn, @NotNull TrustLevel trustLevel) {
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        Objects.toString(trustLevel);
        this.screenReporter.init();
    }

    public void showSignIn() {
    }
}
