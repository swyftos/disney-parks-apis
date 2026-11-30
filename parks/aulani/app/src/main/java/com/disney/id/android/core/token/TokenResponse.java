package com.disney.id.android.core.token;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.annotations.SerializedName;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Token.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\nJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019Jp\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019¨\u00060"}, d2 = {"Lcom/disney/id/android/core/token/TokenResponse;", "", OneIDRecoveryContext.ACCESS_TOKEN, "", "refreshToken", "issuedTokenType", "scope", "idToken", "tokenType", "expiresIn", "", "refreshExpiresIn", OneIDRecoveryContext.CREATED_AT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getIssuedTokenType", "getScope", "getIdToken", "getTokenType", "getExpiresIn", "()J", "getRefreshExpiresIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedAt", "toToken", "Lcom/disney/id/android/core/token/Token;", "now", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/id/android/core/token/TokenResponse;", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TokenResponse {
    public static final int $stable = 0;

    @SerializedName(com.disney.id.android.Token.ACCESS_TOKEN)
    private final String accessToken;

    @SerializedName("created_at")
    private final Long createdAt;

    @SerializedName("expires_in")
    private final long expiresIn;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_ID_TOKEN)
    private final String idToken;

    @SerializedName("issued_token_type")
    private final String issuedTokenType;

    @SerializedName("refresh_expires_in")
    private final Long refreshExpiresIn;

    @SerializedName("refresh_token")
    private final String refreshToken;

    @SerializedName("scope")
    private final String scope;

    @SerializedName("token_type")
    private final String tokenType;

    public static /* synthetic */ TokenResponse copy$default(TokenResponse tokenResponse, String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tokenResponse.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = tokenResponse.refreshToken;
        }
        if ((i & 4) != 0) {
            str3 = tokenResponse.issuedTokenType;
        }
        if ((i & 8) != 0) {
            str4 = tokenResponse.scope;
        }
        if ((i & 16) != 0) {
            str5 = tokenResponse.idToken;
        }
        if ((i & 32) != 0) {
            str6 = tokenResponse.tokenType;
        }
        if ((i & 64) != 0) {
            j = tokenResponse.expiresIn;
        }
        if ((i & 128) != 0) {
            l = tokenResponse.refreshExpiresIn;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            l2 = tokenResponse.createdAt;
        }
        long j2 = j;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return tokenResponse.copy(str, str2, str9, str10, str7, str8, j2, l, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final TokenResponse copy(String accessToken, String refreshToken, String issuedTokenType, String scope, String idToken, String tokenType, long expiresIn, Long refreshExpiresIn, Long createdAt) {
        Intrinsics.checkNotNullParameter(accessToken, OneIDRecoveryContext.ACCESS_TOKEN);
        Intrinsics.checkNotNullParameter(issuedTokenType, "issuedTokenType");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return new TokenResponse(accessToken, refreshToken, issuedTokenType, scope, idToken, tokenType, expiresIn, refreshExpiresIn, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenResponse)) {
            return false;
        }
        TokenResponse tokenResponse = (TokenResponse) other;
        return Intrinsics.areEqual(this.accessToken, tokenResponse.accessToken) && Intrinsics.areEqual(this.refreshToken, tokenResponse.refreshToken) && Intrinsics.areEqual(this.issuedTokenType, tokenResponse.issuedTokenType) && Intrinsics.areEqual(this.scope, tokenResponse.scope) && Intrinsics.areEqual(this.idToken, tokenResponse.idToken) && Intrinsics.areEqual(this.tokenType, tokenResponse.tokenType) && this.expiresIn == tokenResponse.expiresIn && Intrinsics.areEqual(this.refreshExpiresIn, tokenResponse.refreshExpiresIn) && Intrinsics.areEqual(this.createdAt, tokenResponse.createdAt);
    }

    public int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        String str = this.refreshToken;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.issuedTokenType.hashCode()) * 31;
        String str2 = this.scope;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.idToken.hashCode()) * 31) + this.tokenType.hashCode()) * 31) + Long.hashCode(this.expiresIn)) * 31;
        Long l = this.refreshExpiresIn;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.createdAt;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "TokenResponse(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", issuedTokenType=" + this.issuedTokenType + ", scope=" + this.scope + ", idToken=" + this.idToken + ", tokenType=" + this.tokenType + ", expiresIn=" + this.expiresIn + ", refreshExpiresIn=" + this.refreshExpiresIn + ", createdAt=" + this.createdAt + ")";
    }

    public TokenResponse(String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(str, OneIDRecoveryContext.ACCESS_TOKEN);
        Intrinsics.checkNotNullParameter(str3, "issuedTokenType");
        Intrinsics.checkNotNullParameter(str5, "idToken");
        Intrinsics.checkNotNullParameter(str6, "tokenType");
        this.accessToken = str;
        this.refreshToken = str2;
        this.issuedTokenType = str3;
        this.scope = str4;
        this.idToken = str5;
        this.tokenType = str6;
        this.expiresIn = j;
        this.refreshExpiresIn = l;
        this.createdAt = l2;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final long getExpiresIn() {
        return this.expiresIn;
    }

    public final Long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public static /* synthetic */ Token toToken$default(TokenResponse tokenResponse, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Instant.now().getEpochSecond();
        }
        return tokenResponse.toToken(j);
    }

    public final Token toToken(long now) {
        String str = this.accessToken;
        String str2 = this.refreshToken;
        String str3 = this.issuedTokenType;
        String str4 = this.scope;
        String str5 = this.idToken;
        String str6 = this.tokenType;
        long j = this.expiresIn;
        Long l = this.refreshExpiresIn;
        Long l2 = this.createdAt;
        if (l2 != null) {
            now = l2.longValue();
        }
        return new Token(str, str2, str3, str4, str5, str6, j, l, now);
    }
}
