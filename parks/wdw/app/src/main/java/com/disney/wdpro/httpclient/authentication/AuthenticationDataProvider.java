package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "", "isUserLoggedIn", "", "isSSOEnabled", "provideAccessToken", "", "provideRefreshToken", "provideAuthZJwtToken", "provideAccessTokenStatus", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "accessToken", "provideUserSwid", "provideTrustLevel", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "provideGuestData", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AuthenticationDataProvider {
    default boolean isSSOEnabled() {
        return false;
    }

    default boolean isUserLoggedIn() {
        return false;
    }

    @Nullable
    default String provideAccessToken() {
        return null;
    }

    @Nullable
    default AccessTokenStatus provideAccessTokenStatus(@NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return null;
    }

    @Nullable
    default String provideAuthZJwtToken() {
        return null;
    }

    @Nullable
    default String provideGuestData() {
        return null;
    }

    @Nullable
    default String provideRefreshToken() {
        return null;
    }

    @NotNull
    default TrustLevel provideTrustLevel() {
        return TrustLevel.Anonymous;
    }

    @Nullable
    default String provideUserSwid() {
        return null;
    }
}
