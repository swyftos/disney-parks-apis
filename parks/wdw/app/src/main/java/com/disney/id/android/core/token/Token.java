package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010(\u001a\u00020\u0000H\u0000¢\u0006\u0002\b)J\u0017\u0010*\u001a\u00020%2\b\b\u0002\u0010+\u001a\u00020\nH\u0000¢\u0006\u0002\b,J!\u0010-\u001a\u00020%2\b\u0010.\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010/\u001a\u00020\nH\u0000¢\u0006\u0002\b0J\u0017\u00101\u001a\u00020%2\b\b\u0002\u00102\u001a\u00020\nH\u0000¢\u0006\u0002\b3J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b6J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010=\u001a\u00020\nHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0088\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020%2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0016\u0010 \u001a\u0004\u0018\u00010!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006F"}, d2 = {"Lcom/disney/id/android/core/token/Token;", C4Constants.LogDomain.DEFAULT, "accessToken", C4Constants.LogDomain.DEFAULT, UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "issuedTokenType", "scope", "idToken", "tokenType", UXProxyConstants.SemanticAction.EXPIRES_IN_KEY, C4Constants.LogDomain.DEFAULT, "refreshExpiresIn", OneIDRecoveryContext.CREATED_AT, "accessTokenType", "region", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;JLjava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken$IdentitySDK_release", "getIssuedTokenType", "getScope", "getIdToken", "getTokenType", "getExpiresIn", "()J", "getRefreshExpiresIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedAt", "getAccessTokenType", "getRegion", "accessJWT", "Lcom/disney/id/android/core/token/JWT;", "getAccessJWT$IdentitySDK_release", "()Lcom/disney/id/android/core/token/JWT;", "isLegacy", C4Constants.LogDomain.DEFAULT, "isLegacy$IdentitySDK_release", "()Z", "exposedCopy", "exposedCopy$IdentitySDK_release", "isValid", "now", "isValid$IdentitySDK_release", "provablySupersedes", "other", "nowSeconds", "provablySupersedes$IdentitySDK_release", "needsRefresh", "nowMillis", "needsRefresh$IdentitySDK_release", "component1", "component2", "component2$IdentitySDK_release", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;JLjava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/core/token/Token;", "equals", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Token.kt\ncom/disney/id/android/core/token/Token\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
public final /* data */ class Token {
    public static final int $stable = 0;

    @SerializedName(com.disney.id.android.Token.ACCESS_TOKEN)
    @NotNull
    private final String accessToken;

    @SerializedName("access_token_type")
    @Nullable
    private final String accessTokenType;

    @SerializedName("created_at")
    private final long createdAt;

    @SerializedName("expires_in")
    private final long expiresIn;

    @SerializedName("id_token")
    @Nullable
    private final String idToken;

    @SerializedName("issued_token_type")
    @NotNull
    private final String issuedTokenType;

    @SerializedName("refresh_expires_in")
    @Nullable
    private final Long refreshExpiresIn;

    @SerializedName("refresh_token")
    @Nullable
    private final String refreshToken;

    @SerializedName("region")
    @Nullable
    private final String region;

    @SerializedName("scope")
    @Nullable
    private final String scope;

    @SerializedName("token_type")
    @NotNull
    private final String tokenType;

    public Token(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, long j, @Nullable Long l, long j2, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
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
        this.accessTokenType = str7;
        this.region = str8;
    }

    public static /* synthetic */ Token copy$default(Token token, String str, String str2, String str3, String str4, String str5, String str6, long j, Long l, long j2, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = token.accessToken;
        }
        return token.copy(str, (i & 2) != 0 ? token.refreshToken : str2, (i & 4) != 0 ? token.issuedTokenType : str3, (i & 8) != 0 ? token.scope : str4, (i & 16) != 0 ? token.idToken : str5, (i & 32) != 0 ? token.tokenType : str6, (i & 64) != 0 ? token.expiresIn : j, (i & 128) != 0 ? token.refreshExpiresIn : l, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? token.createdAt : j2, (i & 512) != 0 ? token.accessTokenType : str7, (i & 1024) != 0 ? token.region : str8);
    }

    public static /* synthetic */ boolean isValid$IdentitySDK_release$default(Token token, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = TokenKt.currentEpochSecond();
        }
        return token.isValid$IdentitySDK_release(j);
    }

    public static /* synthetic */ boolean needsRefresh$IdentitySDK_release$default(Token token, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return token.needsRefresh$IdentitySDK_release(j);
    }

    public static /* synthetic */ boolean provablySupersedes$IdentitySDK_release$default(Token token, Token token2, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = TokenKt.currentEpochSecond();
        }
        return token.provablySupersedes$IdentitySDK_release(token2, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* JADX INFO: renamed from: component2$IdentitySDK_release, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getExpiresIn() {
        return this.expiresIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final Token copy(@NotNull String accessToken, @Nullable String refreshToken, @NotNull String issuedTokenType, @Nullable String scope, @Nullable String idToken, @NotNull String tokenType, long expiresIn, @Nullable Long refreshExpiresIn, long createdAt, @Nullable String accessTokenType, @Nullable String region) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(issuedTokenType, "issuedTokenType");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return new Token(accessToken, refreshToken, issuedTokenType, scope, idToken, tokenType, expiresIn, refreshExpiresIn, createdAt, accessTokenType, region);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Token)) {
            return false;
        }
        Token token = (Token) other;
        return Intrinsics.areEqual(this.accessToken, token.accessToken) && Intrinsics.areEqual(this.refreshToken, token.refreshToken) && Intrinsics.areEqual(this.issuedTokenType, token.issuedTokenType) && Intrinsics.areEqual(this.scope, token.scope) && Intrinsics.areEqual(this.idToken, token.idToken) && Intrinsics.areEqual(this.tokenType, token.tokenType) && this.expiresIn == token.expiresIn && Intrinsics.areEqual(this.refreshExpiresIn, token.refreshExpiresIn) && this.createdAt == token.createdAt && Intrinsics.areEqual(this.accessTokenType, token.accessTokenType) && Intrinsics.areEqual(this.region, token.region);
    }

    @NotNull
    public final Token exposedCopy$IdentitySDK_release() {
        return new Token(this.accessToken, null, this.issuedTokenType, this.scope, this.idToken, this.tokenType, this.expiresIn, null, this.createdAt, this.accessTokenType, this.region);
    }

    @Nullable
    public final JWT getAccessJWT$IdentitySDK_release() {
        return JWTBuilder.jwtFromString$IdentitySDK_release$default(new JWTBuilder(), this.accessToken, null, 2, null);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getExpiresIn() {
        return this.expiresIn;
    }

    @Nullable
    public final String getIdToken() {
        return this.idToken;
    }

    @NotNull
    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    @Nullable
    public final Long getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    @Nullable
    public final String getRefreshToken$IdentitySDK_release() {
        return this.refreshToken;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    public final String getTokenType() {
        return this.tokenType;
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
        int iHashCode5 = (((iHashCode4 + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.createdAt)) * 31;
        String str4 = this.accessTokenType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.region;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isLegacy$IdentitySDK_release() {
        JWT accessJWT$IdentitySDK_release = getAccessJWT$IdentitySDK_release();
        return (accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getIssuer() : null) == null;
    }

    public final boolean isValid$IdentitySDK_release(long now) {
        Long l = this.refreshExpiresIn;
        if (l != null) {
            return now < this.createdAt + l.longValue();
        }
        String str = this.refreshToken;
        if (str != null && str.length() != 0) {
            return true;
        }
        JWT accessJWT$IdentitySDK_release = getAccessJWT$IdentitySDK_release();
        if (accessJWT$IdentitySDK_release != null) {
            if (accessJWT$IdentitySDK_release.getExpiration() == null) {
                accessJWT$IdentitySDK_release = null;
            }
            JWT jwt = accessJWT$IdentitySDK_release;
            if (jwt != null) {
                return !JWT.isExpired$default(jwt, 0, now * 1000, 1, null);
            }
        }
        return now < this.createdAt + this.expiresIn;
    }

    public final boolean needsRefresh$IdentitySDK_release(long nowMillis) {
        long j = this.createdAt;
        long j2 = C4Constants.WebSocketError.NORMAL;
        if (j * j2 > IdentitySession.MIN_REFRESH_INTERVAL_MILLIS + nowMillis) {
            return true;
        }
        long j3 = this.expiresIn;
        return ((j + j3) * j2) - nowMillis < ((long) (((double) (j3 * 1000)) * 0.1d));
    }

    public final boolean provablySupersedes$IdentitySDK_release(@Nullable Token other, long nowSeconds) {
        String str;
        String str2;
        JWT accessJWT$IdentitySDK_release;
        String subject;
        JWT accessJWT$IdentitySDK_release2;
        String subject2;
        JWT accessJWT$IdentitySDK_release3;
        Long expiration;
        Long expiration2;
        if (other != null && (str = this.refreshToken) != null && (str2 = other.refreshToken) != null && !Intrinsics.areEqual(str, str2) && (accessJWT$IdentitySDK_release = getAccessJWT$IdentitySDK_release()) != null && (subject = accessJWT$IdentitySDK_release.getSubject()) != null && (accessJWT$IdentitySDK_release2 = other.getAccessJWT$IdentitySDK_release()) != null && (subject2 = accessJWT$IdentitySDK_release2.getSubject()) != null && Intrinsics.areEqual(subject, subject2) && (accessJWT$IdentitySDK_release3 = getAccessJWT$IdentitySDK_release()) != null && (expiration = accessJWT$IdentitySDK_release3.getExpiration()) != null) {
            long jLongValue = expiration.longValue();
            JWT accessJWT$IdentitySDK_release4 = other.getAccessJWT$IdentitySDK_release();
            if (accessJWT$IdentitySDK_release4 == null || (expiration2 = accessJWT$IdentitySDK_release4.getExpiration()) == null || jLongValue <= expiration2.longValue()) {
                return false;
            }
            return isValid$IdentitySDK_release(nowSeconds);
        }
        return false;
    }

    @NotNull
    public String toString() {
        return "Token(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", issuedTokenType=" + this.issuedTokenType + ", scope=" + this.scope + ", idToken=" + this.idToken + ", tokenType=" + this.tokenType + ", expiresIn=" + this.expiresIn + ", refreshExpiresIn=" + this.refreshExpiresIn + ", createdAt=" + this.createdAt + ", accessTokenType=" + this.accessTokenType + ", region=" + this.region + ")";
    }
}
