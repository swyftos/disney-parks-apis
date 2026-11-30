package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.token.AccessTokenType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¨\u0006\u0007"}, d2 = {"toToken", "Lcom/disney/id/android/core/token/Token;", "Lcom/disney/id/android/model/OPToken;", "currentTimestamp", C4Constants.LogDomain.DEFAULT, "region", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OPTokenKt {
    @NotNull
    public static final com.disney.id.android.core.token.Token toToken(@NotNull OPToken oPToken, long j, @Nullable String str) {
        Long iat;
        Intrinsics.checkNotNullParameter(oPToken, "<this>");
        String accessToken = oPToken.getAccessToken();
        String refreshToken = oPToken.getRefreshToken();
        String issuedTokenType = oPToken.getIssuedTokenType();
        if (issuedTokenType == null) {
            issuedTokenType = "urn:ietf:params:oauth:token-type:access_token";
        }
        String str2 = issuedTokenType;
        String scope = oPToken.getScope();
        String idToken = oPToken.getIdToken();
        String tokenType = oPToken.getTokenType();
        if (tokenType == null) {
            tokenType = "Bearer";
        }
        String str3 = tokenType;
        Integer expiresIn = oPToken.getExpiresIn();
        long jIntValue = expiresIn != null ? expiresIn.intValue() : 3600L;
        Integer refreshExpiresIn = oPToken.getRefreshExpiresIn();
        Long lValueOf = refreshExpiresIn != null ? Long.valueOf(refreshExpiresIn.intValue()) : null;
        OPTokenProfile profile = oPToken.getProfile();
        return new com.disney.id.android.core.token.Token(accessToken, refreshToken, str2, scope, idToken, str3, jIntValue, lValueOf, (profile == null || (iat = profile.getIat()) == null) ? j : iat.longValue(), AccessTokenType.ACCOUNT.getValue(), str);
    }

    public static /* synthetic */ com.disney.id.android.core.token.Token toToken$default(OPToken oPToken, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis() / ((long) C4Constants.WebSocketError.NORMAL);
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return toToken(oPToken, j, str);
    }
}
