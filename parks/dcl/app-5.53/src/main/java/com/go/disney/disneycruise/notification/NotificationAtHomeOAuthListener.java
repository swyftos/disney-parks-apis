package com.go.disney.disneycruise.notification;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationAtHomeOAuthListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/notification/NotificationAtHomeOAuthListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "notificationAuthenticationListener", "Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/authentication/AuthenticationListener;)V", "onNewUserData", "", "onLogoutFromCurrentApp", "onLogout", "onLogin", "showSignIn", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class NotificationAtHomeOAuthListener implements OAuthListener {
    private final AuthenticationManager authenticationManager;
    private final AuthenticationListener notificationAuthenticationListener;

    public void showSignIn() {
    }

    public NotificationAtHomeOAuthListener(AuthenticationManager authenticationManager, AuthenticationListener authenticationListener) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(authenticationListener, "notificationAuthenticationListener");
        this.authenticationManager = authenticationManager;
        this.notificationAuthenticationListener = authenticationListener;
    }

    public void onNewUserData() {
        AuthenticationListener authenticationListener = this.notificationAuthenticationListener;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        authenticationListener.onLogin(userSwid);
    }

    public void onLogoutFromCurrentApp() {
        this.notificationAuthenticationListener.onLogout();
    }

    public void onLogout() {
        this.notificationAuthenticationListener.onLogout();
    }

    public void onLogin() {
        AuthenticationListener authenticationListener = this.notificationAuthenticationListener;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        authenticationListener.onLogin(userSwid);
    }
}
