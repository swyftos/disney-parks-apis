package com.disney.wdpro.httpclient.authentication;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/e;", "", "", "isUserLoggedIn", "()Z", "", "provideAccessToken", "()Ljava/lang/String;", "provideRefreshToken", "provideAuthZJwtToken", "accessToken", "Lcom/disney/wdpro/httpclient/authentication/model/a;", "provideAccessTokenStatus", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/a;", "provideUserSwid", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "provideTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/g;", "provideGuestData", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface e {
    default boolean isUserLoggedIn() {
        return false;
    }

    @Nullable
    default String provideAccessToken() {
        return null;
    }

    @Nullable
    default com.disney.wdpro.httpclient.authentication.model.a provideAccessTokenStatus(@NotNull String accessToken) {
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
    default com.disney.wdpro.httpclient.authentication.model.g provideTrustLevel() {
        return com.disney.wdpro.httpclient.authentication.model.g.Anonymous;
    }

    @Nullable
    default String provideUserSwid() {
        return null;
    }
}
