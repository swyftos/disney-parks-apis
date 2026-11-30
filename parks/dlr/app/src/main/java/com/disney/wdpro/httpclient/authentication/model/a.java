package com.disney.wdpro.httpclient.authentication.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0013B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/a;", "", "", "accessToken", "", "tokenTtl", "refreshTtl", "highTrustExpiresIn", "error", "<init>", "(Ljava/lang/String;IIILjava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getAccessToken", "()Ljava/lang/String;", "I", "getTokenTtl", "()I", "getRefreshTtl", "a", "getError", "", "b", "()Z", "isHighTrust", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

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

    public a(@Nullable String str, int i, int i2, int i3, @Nullable String str2) {
        this.accessToken = str;
        this.tokenTtl = i;
        this.refreshTtl = i2;
        this.highTrustExpiresIn = i3;
        this.error = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getHighTrustExpiresIn() {
        return this.highTrustExpiresIn;
    }

    public final boolean b() {
        return this.highTrustExpiresIn > 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@Nullable String str, @NotNull String str2) {
        this(str, 0, 0, 0, str2);
        Intrinsics.checkNotNullParameter(str2, "error");
    }
}
