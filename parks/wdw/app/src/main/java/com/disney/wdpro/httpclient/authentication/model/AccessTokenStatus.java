package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000bJ\u0006\u0010\u0018\u001a\u00020\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "", "accessToken", "", "tokenTtl", "", "refreshTtl", "highTrustExpiresIn", ResortConfigurationModel.ERROR_KEY, "<init>", "(Ljava/lang/String;IIILjava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getTokenTtl", "()I", "getRefreshTtl", "getHighTrustExpiresIn", "getError", "isAccessTokenValid", "", "()Z", "isRefreshTokenValid", "isHighTrust", "hasError", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessTokenStatus {

    @NotNull
    public static final String INVALID_TOKEN_ERROR = "invalid_token";

    @NotNull
    public static final String MISSING_TOKEN_ERROR = "missing_token";

    @Nullable
    private final String accessToken;

    @Nullable
    private final String error;
    private final int highTrustExpiresIn;
    private final int refreshTtl;
    private final int tokenTtl;

    public AccessTokenStatus(@Nullable String str, int i, int i2, int i3, @Nullable String str2) {
        this.accessToken = str;
        this.tokenTtl = i;
        this.refreshTtl = i2;
        this.highTrustExpiresIn = i3;
        this.error = str2;
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    public final int getHighTrustExpiresIn() {
        return this.highTrustExpiresIn;
    }

    public final int getRefreshTtl() {
        return this.refreshTtl;
    }

    public final int getTokenTtl() {
        return this.tokenTtl;
    }

    public final boolean hasError() {
        String str = this.error;
        return !(str == null || str.length() == 0);
    }

    public final boolean isAccessTokenValid() {
        return this.tokenTtl > 0;
    }

    public final boolean isHighTrust() {
        return this.highTrustExpiresIn > 0;
    }

    public final boolean isRefreshTokenValid() {
        return this.refreshTtl > 0;
    }

    public /* synthetic */ AccessTokenStatus(String str, int i, int i2, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccessTokenStatus(@Nullable String str, @NotNull String str2) {
        this(str, 0, 0, 0, str2);
        Intrinsics.checkNotNullParameter(str2, ResortConfigurationModel.ERROR_KEY);
    }
}
