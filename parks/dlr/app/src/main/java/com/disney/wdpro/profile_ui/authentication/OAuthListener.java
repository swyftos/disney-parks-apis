package com.disney.wdpro.profile_ui.authentication;

import com.disney.wdpro.httpclient.authentication.g;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lcom/disney/wdpro/httpclient/authentication/g;", "", "isLoggedIn", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "trustLevel", "", "onStartup", "(ZLcom/disney/wdpro/httpclient/authentication/model/g;)V", "onLogin", "()V", "onLogout", "onLogoutFromCurrentApp", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OAuthListener extends g {
    void onLogin();

    void onLogout();

    void onLogoutFromCurrentApp();

    /* bridge */ /* synthetic */ default void onNewUserData() {
        super.onNewUserData();
    }

    default void onStartup(boolean isLoggedIn, @NotNull com.disney.wdpro.httpclient.authentication.model.g trustLevel) {
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        Objects.toString(trustLevel);
    }

    /* bridge */ /* synthetic */ default void showSignIn() {
        super.showSignIn();
    }
}
