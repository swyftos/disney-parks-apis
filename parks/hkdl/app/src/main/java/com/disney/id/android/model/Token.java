package com.disney.id.android.model;

import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0084\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012¨\u00063"}, d2 = {"Lcom/disney/id/android/model/Token;", "", "accessToken", "", "accessTokenType", OneIDRecoveryContext.CREATED_AT, "", UXProxyConstants.SemanticAction.EXPIRES_IN_KEY, "idToken", "issuedTokenType", "refreshExpiresIn", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "region", "scope", "tokenType", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getAccessTokenType", "getCreatedAt", "()J", "getExpiresIn", "getIdToken", "getIssuedTokenType", "getRefreshExpiresIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRefreshToken", "getRegion", "getScope", "getTokenType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/model/Token;", "equals", "", "other", "hashCode", "", "toString", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Token {
    private final String accessToken;
    private final String accessTokenType;
    private final long createdAt;
    private final long expiresIn;
    private final String idToken;
    private final String issuedTokenType;
    private final Long refreshExpiresIn;
    private final String refreshToken;
    private final String region;
    private final String scope;
    private final String tokenType;

    public Token(String str, String str2, long j, long j2, String str3, String str4, Long l, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "accessTokenType");
        Intrinsics.checkNotNullParameter(str4, "issuedTokenType");
        Intrinsics.checkNotNullParameter(str6, "region");
        Intrinsics.checkNotNullParameter(str8, "tokenType");
        this.accessToken = str;
        this.accessTokenType = str2;
        this.createdAt = j;
        this.expiresIn = j2;
        this.idToken = str3;
        this.issuedTokenType = str4;
        this.refreshExpiresIn = l;
        this.refreshToken = str5;
        this.region = str6;
        this.scope = str7;
        this.tokenType = str8;
    }

    public static /* synthetic */ Token copy$default(Token token, String str, String str2, long j, long j2, String str3, String str4, Long l, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = token.accessToken;
        }
        return token.copy(str, (i & 2) != 0 ? token.accessTokenType : str2, (i & 4) != 0 ? token.createdAt : j, (i & 8) != 0 ? token.expiresIn : j2, (i & 16) != 0 ? token.idToken : str3, (i & 32) != 0 ? token.issuedTokenType : str4, (i & 64) != 0 ? token.refreshExpiresIn : l, (i & Barcode.ITF) != 0 ? token.refreshToken : str5, (i & 256) != 0 ? token.region : str6, (i & Barcode.UPC_A) != 0 ? token.scope : str7, (i & Barcode.UPC_E) != 0 ? token.tokenType : str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public final Token copy(String accessToken, String accessTokenType, long createdAt, long expiresIn, String idToken, String issuedTokenType, Long refreshExpiresIn, String refreshToken, String region, String scope, String tokenType) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(accessTokenType, "accessTokenType");
        Intrinsics.checkNotNullParameter(issuedTokenType, "issuedTokenType");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return new Token(accessToken, accessTokenType, createdAt, expiresIn, idToken, issuedTokenType, refreshExpiresIn, refreshToken, region, scope, tokenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Token)) {
            return false;
        }
        Token token = (Token) other;
        return Intrinsics.areEqual(this.accessToken, token.accessToken) && Intrinsics.areEqual(this.accessTokenType, token.accessTokenType) && this.createdAt == token.createdAt && this.expiresIn == token.expiresIn && Intrinsics.areEqual(this.idToken, token.idToken) && Intrinsics.areEqual(this.issuedTokenType, token.issuedTokenType) && Intrinsics.areEqual(this.refreshExpiresIn, token.refreshExpiresIn) && Intrinsics.areEqual(this.refreshToken, token.refreshToken) && Intrinsics.areEqual(this.region, token.region) && Intrinsics.areEqual(this.scope, token.scope) && Intrinsics.areEqual(this.tokenType, token.tokenType);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    public final long getCreatedAt() {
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

    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.accessToken.hashCode() * 31) + this.accessTokenType.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.expiresIn)) * 31;
        String str = this.idToken;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.issuedTokenType.hashCode()) * 31;
        Long l = this.refreshExpiresIn;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.refreshToken;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.region.hashCode()) * 31;
        String str3 = this.scope;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.tokenType.hashCode();
    }

    public String toString() {
        return "Token(accessToken=" + this.accessToken + ", accessTokenType=" + this.accessTokenType + ", createdAt=" + this.createdAt + ", expiresIn=" + this.expiresIn + ", idToken=" + this.idToken + ", issuedTokenType=" + this.issuedTokenType + ", refreshExpiresIn=" + this.refreshExpiresIn + ", refreshToken=" + this.refreshToken + ", region=" + this.region + ", scope=" + this.scope + ", tokenType=" + this.tokenType + ")";
    }
}
