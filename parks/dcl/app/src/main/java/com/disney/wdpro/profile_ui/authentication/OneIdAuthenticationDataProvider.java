package com.disney.wdpro.profile_ui.authentication;

import com.disney.id.android.Token;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSession;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIdAuthenticationDataProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OneIdAuthenticationDataProvider;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;", "lightBoxSession", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;)V", "", "timestamp", "secondsUntilExpiration", "(Ljava/lang/Long;)J", "", "isUserLoggedIn", "()Z", "isSSOEnabled", "", "provideAccessToken", "()Ljava/lang/String;", "provideRefreshToken", "provideAuthZJwtToken", "accessToken", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "provideAccessTokenStatus", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "provideUserSwid", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;", "Lcom/disney/id/android/Token;", "getToken", "()Lcom/disney/id/android/Token;", "token", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OneIdAuthenticationDataProvider implements AuthenticationDataProvider {
    private final LightBoxSession lightBoxSession;

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public boolean isSSOEnabled() {
        return false;
    }

    public OneIdAuthenticationDataProvider(LightBoxSession lightBoxSession) {
        Intrinsics.checkNotNullParameter(lightBoxSession, "lightBoxSession");
        this.lightBoxSession = lightBoxSession;
    }

    private final Token getToken() {
        return this.lightBoxSession.getToken$profile_ui_release();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public boolean isUserLoggedIn() {
        return this.lightBoxSession.isLoggedIn$profile_ui_release();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public String provideAccessToken() {
        Token token = getToken();
        if (token != null) {
            return token.getAccessToken();
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public String provideRefreshToken() {
        Token token = getToken();
        if (token != null) {
            return token.getRefreshToken();
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public String provideAuthZJwtToken() {
        Token token = getToken();
        if (token != null) {
            return token.getIdToken();
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public AccessTokenStatus provideAccessTokenStatus(String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Token token = getToken();
        if (token != null) {
            String accessToken2 = token.getAccessToken();
            Long accessTokenTTL = token.getAccessTokenTTL();
            int iLongValue = accessTokenTTL != null ? (int) accessTokenTTL.longValue() : 0;
            Long refreshTokenTTL = token.getRefreshTokenTTL();
            return new AccessTokenStatus(accessToken2, iLongValue, refreshTokenTTL != null ? (int) refreshTokenTTL.longValue() : 0, (int) secondsUntilExpiration(token.getHighTrustExp()), null);
        }
        return new AccessTokenStatus(accessToken, AccessTokenStatus.MISSING_TOKEN_ERROR);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public String provideUserSwid() {
        if (this.lightBoxSession.isLoggedIn$profile_ui_release()) {
            return this.lightBoxSession.getSwid$profile_ui_release();
        }
        return null;
    }

    private final long secondsUntilExpiration(Long timestamp) {
        if (timestamp != null) {
            return (new Date(timestamp.longValue()).getTime() - new Date().getTime()) / 1000;
        }
        return 0L;
    }
}
