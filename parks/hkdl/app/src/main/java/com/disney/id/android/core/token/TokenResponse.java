package com.disney.id.android.core.token;

import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020\nJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0094\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006;"}, d2 = {"Lcom/disney/id/android/core/token/TokenResponse;", "", "accessToken", "", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "issuedTokenType", "scope", "idToken", "tokenType", UXProxyConstants.SemanticAction.EXPIRES_IN_KEY, "", "refreshExpiresIn", OneIDRecoveryContext.CREATED_AT, "accessTokenType", "region", "session", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getIssuedTokenType", "getScope", "getIdToken", "getTokenType", "getExpiresIn", "()J", "getRefreshExpiresIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedAt", "getAccessTokenType", "getRegion", "getSession", "()Lcom/google/gson/JsonObject;", "toToken", "Lcom/disney/id/android/core/token/Token;", "now", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)Lcom/disney/id/android/core/token/TokenResponse;", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TokenResponse {
    public static final int $stable = 8;

    @SerializedName(com.disney.id.android.Token.ACCESS_TOKEN)
    private final String accessToken;

    @SerializedName("access_token_type")
    private final String accessTokenType;

    @SerializedName("created_at")
    private final Long createdAt;

    @SerializedName("expires_in")
    private final long expiresIn;

    @SerializedName("id_token")
    private final String idToken;

    @SerializedName("issued_token_type")
    private final String issuedTokenType;

    @SerializedName("refresh_expires_in")
    private final Long refreshExpiresIn;

    @SerializedName("refresh_token")
    private final String refreshToken;

    @SerializedName("region")
    private final String region;

    @SerializedName("scope")
    private final String scope;

    @SerializedName("session")
    private final JsonObject session;

    @SerializedName("token_type")
    private final String tokenType;

    public TokenResponse(String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, Long l2, String str7, String str8, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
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
        this.accessTokenType = str7;
        this.region = str8;
        this.session = jsonObject;
    }

    public static /* synthetic */ TokenResponse copy$default(TokenResponse tokenResponse, String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, Long l2, String str7, String str8, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tokenResponse.accessToken;
        }
        return tokenResponse.copy(str, (i & 2) != 0 ? tokenResponse.refreshToken : str2, (i & 4) != 0 ? tokenResponse.issuedTokenType : str3, (i & 8) != 0 ? tokenResponse.scope : str4, (i & 16) != 0 ? tokenResponse.idToken : str5, (i & 32) != 0 ? tokenResponse.tokenType : str6, (i & 64) != 0 ? tokenResponse.expiresIn : j, (i & Barcode.ITF) != 0 ? tokenResponse.refreshExpiresIn : l, (i & 256) != 0 ? tokenResponse.createdAt : l2, (i & Barcode.UPC_A) != 0 ? tokenResponse.accessTokenType : str7, (i & Barcode.UPC_E) != 0 ? tokenResponse.region : str8, (i & Barcode.PDF417) != 0 ? tokenResponse.session : jsonObject);
    }

    public static /* synthetic */ Token toToken$default(TokenResponse tokenResponse, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = TokenKt.currentEpochSecond();
        }
        return tokenResponse.toToken(j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final JsonObject getSession() {
        return this.session;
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

    public final TokenResponse copy(String accessToken, String refreshToken, String issuedTokenType, String scope, String idToken, String tokenType, long expiresIn, Long refreshExpiresIn, Long createdAt, String accessTokenType, String region, JsonObject session) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(issuedTokenType, "issuedTokenType");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return new TokenResponse(accessToken, refreshToken, issuedTokenType, scope, idToken, tokenType, expiresIn, refreshExpiresIn, createdAt, accessTokenType, region, session);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenResponse)) {
            return false;
        }
        TokenResponse tokenResponse = (TokenResponse) other;
        return Intrinsics.areEqual(this.accessToken, tokenResponse.accessToken) && Intrinsics.areEqual(this.refreshToken, tokenResponse.refreshToken) && Intrinsics.areEqual(this.issuedTokenType, tokenResponse.issuedTokenType) && Intrinsics.areEqual(this.scope, tokenResponse.scope) && Intrinsics.areEqual(this.idToken, tokenResponse.idToken) && Intrinsics.areEqual(this.tokenType, tokenResponse.tokenType) && this.expiresIn == tokenResponse.expiresIn && Intrinsics.areEqual(this.refreshExpiresIn, tokenResponse.refreshExpiresIn) && Intrinsics.areEqual(this.createdAt, tokenResponse.createdAt) && Intrinsics.areEqual(this.accessTokenType, tokenResponse.accessTokenType) && Intrinsics.areEqual(this.region, tokenResponse.region) && Intrinsics.areEqual(this.session, tokenResponse.session);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final long getExpiresIn() {
        return this.expiresIn;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    public final Long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getRegion() {
        return this.region;
    }

    public final String getScope() {
        return this.scope;
    }

    public final JsonObject getSession() {
        return this.session;
    }

    public final String getTokenType() {
        return this.tokenType;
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
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.accessTokenType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.region;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JsonObject jsonObject = this.session;
        return iHashCode7 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        return "TokenResponse(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", issuedTokenType=" + this.issuedTokenType + ", scope=" + this.scope + ", idToken=" + this.idToken + ", tokenType=" + this.tokenType + ", expiresIn=" + this.expiresIn + ", refreshExpiresIn=" + this.refreshExpiresIn + ", createdAt=" + this.createdAt + ", accessTokenType=" + this.accessTokenType + ", region=" + this.region + ", session=" + this.session + ")";
    }

    public final Token toToken(long now) {
        String str;
        List<String> scope;
        String strJoinToString$default = this.scope;
        if (strJoinToString$default != null) {
            str = strJoinToString$default;
        } else {
            JWT jwtJwtFromString$IdentitySDK_release$default = JWTBuilder.jwtFromString$IdentitySDK_release$default(new JWTBuilder(), this.accessToken, null, 2, null);
            if (jwtJwtFromString$IdentitySDK_release$default == null || (scope = jwtJwtFromString$IdentitySDK_release$default.getScope()) == null) {
                str = null;
            } else {
                strJoinToString$default = CollectionsKt.joinToString$default(scope, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                str = strJoinToString$default;
            }
        }
        String str2 = this.accessToken;
        String str3 = this.refreshToken;
        String str4 = this.issuedTokenType;
        String str5 = this.idToken;
        String str6 = this.tokenType;
        long j = this.expiresIn;
        Long l = this.refreshExpiresIn;
        Long l2 = this.createdAt;
        return new Token(str2, str3, str4, str, str5, str6, j, l, l2 != null ? l2.longValue() : now, this.accessTokenType, this.region);
    }

    public /* synthetic */ TokenResponse(String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, Long l2, String str7, String str8, JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, j, l, l2, str7, str8, (i & Barcode.PDF417) != 0 ? null : jsonObject);
    }
}
