package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.token.AccessTokenType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0002\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0001j\u0002`\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u0005*\u00060\u0001j\u0002`\u0003H\u0000\u001a\u0010\u0010\u0006\u001a\u00060\u0001j\u0002`\u0003*\u00020\u0005H\u0000*\f\b\u0000\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\u0007"}, d2 = {"StreamingToken", "Lcom/disney/id/android/model/Token;", "exposedCopy", "Lcom/disney/id/android/model/StreamingToken;", "toToken", "Lcom/disney/id/android/core/token/Token;", "toStreamingToken", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class StreamingTokenKt {
    @NotNull
    public static final Token exposedCopy(@NotNull Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        String accessToken = token.getAccessToken();
        String issuedTokenType = token.getIssuedTokenType();
        String scope = token.getScope();
        String idToken = token.getIdToken();
        String tokenType = token.getTokenType();
        long expiresIn = token.getExpiresIn();
        return new Token(accessToken, token.getAccessTokenType(), token.getCreatedAt(), expiresIn, idToken, issuedTokenType, null, null, token.getRegion(), scope, tokenType);
    }

    @NotNull
    public static final Token toStreamingToken(@NotNull com.disney.id.android.core.token.Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        String accessToken = token.getAccessToken();
        String refreshToken$IdentitySDK_release = token.getRefreshToken$IdentitySDK_release();
        String issuedTokenType = token.getIssuedTokenType();
        String scope = token.getScope();
        String idToken = token.getIdToken();
        String tokenType = token.getTokenType();
        long expiresIn = token.getExpiresIn();
        Long refreshExpiresIn = token.getRefreshExpiresIn();
        return new Token(accessToken, AccessTokenType.ACCOUNT.getValue(), token.getCreatedAt(), expiresIn, idToken, issuedTokenType, refreshExpiresIn, refreshToken$IdentitySDK_release, String.valueOf(token.getRegion()), scope, tokenType);
    }

    @NotNull
    public static final com.disney.id.android.core.token.Token toToken(@NotNull Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        return new com.disney.id.android.core.token.Token(token.getAccessToken(), token.getRefreshToken(), token.getIssuedTokenType(), token.getScope(), token.getIdToken(), token.getTokenType(), token.getExpiresIn(), token.getRefreshExpiresIn(), token.getCreatedAt(), token.getAccessTokenType(), token.getRegion());
    }
}
