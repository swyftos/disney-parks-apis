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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u001c\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\nJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b#J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010*\u001a\u00020\nHÆ\u0003Jp\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u001f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u00062"}, d2 = {"Lcom/disney/id/android/core/token/Token;", "", OneIDRecoveryContext.ACCESS_TOKEN, "", "refreshToken", "issuedTokenType", "scope", "idToken", "tokenType", "expiresIn", "", "refreshExpiresIn", OneIDRecoveryContext.CREATED_AT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;J)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken$IdentitySDK_release", "getIssuedTokenType", "getScope", "getIdToken", "getTokenType", "getExpiresIn", "()J", "getRefreshExpiresIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedAt", "exposedCopy", "exposedCopy$IdentitySDK_release", "isValid", "", "now", "component1", "component2", "component2$IdentitySDK_release", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;J)Lcom/disney/id/android/core/token/Token;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Token {
    public static final int $stable = 0;

    @SerializedName(com.disney.id.android.Token.ACCESS_TOKEN)
    private final String accessToken;

    @SerializedName("created_at")
    private final long createdAt;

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

    public static /* synthetic */ Token copy$default(Token token, String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = token.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = token.refreshToken;
        }
        if ((i & 4) != 0) {
            str3 = token.issuedTokenType;
        }
        if ((i & 8) != 0) {
            str4 = token.scope;
        }
        if ((i & 16) != 0) {
            str5 = token.idToken;
        }
        if ((i & 32) != 0) {
            str6 = token.tokenType;
        }
        if ((i & 64) != 0) {
            j = token.expiresIn;
        }
        if ((i & 128) != 0) {
            l = token.refreshExpiresIn;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            j2 = token.createdAt;
        }
        Long l2 = l;
        long j3 = j;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return token.copy(str, str2, str9, str10, str7, str8, j3, l2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2$IdentitySDK_release, reason: from getter */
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
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Token copy(String accessToken, String refreshToken, String issuedTokenType, String scope, String idToken, String tokenType, long expiresIn, Long refreshExpiresIn, long createdAt) {
        Intrinsics.checkNotNullParameter(accessToken, OneIDRecoveryContext.ACCESS_TOKEN);
        Intrinsics.checkNotNullParameter(issuedTokenType, "issuedTokenType");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return new Token(accessToken, refreshToken, issuedTokenType, scope, idToken, tokenType, expiresIn, refreshExpiresIn, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Token)) {
            return false;
        }
        Token token = (Token) other;
        return Intrinsics.areEqual(this.accessToken, token.accessToken) && Intrinsics.areEqual(this.refreshToken, token.refreshToken) && Intrinsics.areEqual(this.issuedTokenType, token.issuedTokenType) && Intrinsics.areEqual(this.scope, token.scope) && Intrinsics.areEqual(this.idToken, token.idToken) && Intrinsics.areEqual(this.tokenType, token.tokenType) && this.expiresIn == token.expiresIn && Intrinsics.areEqual(this.refreshExpiresIn, token.refreshExpiresIn) && this.createdAt == token.createdAt;
    }

    public int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        String str = this.refreshToken;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.issuedTokenType.hashCode()) * 31;
        String str2 = this.scope;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.idToken;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.tokenType.hashCode()) * 31) + Long.hashCode(this.expiresIn)) * 31;
        Long l = this.refreshExpiresIn;
        return ((iHashCode4 + (l != null ? l.hashCode() : 0)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "Token(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", issuedTokenType=" + this.issuedTokenType + ", scope=" + this.scope + ", idToken=" + this.idToken + ", tokenType=" + this.tokenType + ", expiresIn=" + this.expiresIn + ", refreshExpiresIn=" + this.refreshExpiresIn + ", createdAt=" + this.createdAt + ")";
    }

    public Token(String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, long j2) {
        Intrinsics.checkNotNullParameter(str, OneIDRecoveryContext.ACCESS_TOKEN);
        Intrinsics.checkNotNullParameter(str3, "issuedTokenType");
        Intrinsics.checkNotNullParameter(str6, "tokenType");
        this.accessToken = str;
        this.refreshToken = str2;
        this.issuedTokenType = str3;
        this.scope = str4;
        this.idToken = str5;
        this.tokenType = str6;
        this.expiresIn = j;
        this.refreshExpiresIn = l;
        this.createdAt = j2;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken$IdentitySDK_release() {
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

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Token exposedCopy$IdentitySDK_release() {
        return new Token(this.accessToken, null, this.issuedTokenType, this.scope, this.idToken, this.tokenType, this.expiresIn, null, this.createdAt);
    }

    public static /* synthetic */ boolean isValid$default(Token token, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Instant.now().getEpochSecond();
        }
        return token.isValid(j);
    }

    public final boolean isValid(long now) {
        long j = this.createdAt;
        Long l = this.refreshExpiresIn;
        return now < j + (l != null ? l.longValue() : this.expiresIn);
    }
}
