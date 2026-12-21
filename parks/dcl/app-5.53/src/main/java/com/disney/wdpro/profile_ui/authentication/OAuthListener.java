package com.disney.wdpro.profile_ui.authentication;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "onLogin", "", "onLogout", "onLogoutFromCurrentApp", "onStartup", "isLoggedIn", "", "trustLevel", "Lcom/disney/wdpro/profile_ui/authentication/TrustLevel;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface OAuthListener extends AuthenticatorListener {
    void onLogin();

    void onLogout();

    void onLogoutFromCurrentApp();

    default void onStartup(boolean isLoggedIn, TrustLevel trustLevel) {
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        DLog.d("OAuthListener onStartup(" + isLoggedIn + ", " + trustLevel + ")", new Object[0]);
    }
}
