package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@JsonAdapter(OPTokenDeserializer.class)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003Jx\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/disney/id/android/model/OPToken;", C4Constants.LogDomain.DEFAULT, "accessToken", C4Constants.LogDomain.DEFAULT, UXProxyConstants.SemanticAction.EXPIRES_IN_KEY, C4Constants.LogDomain.DEFAULT, UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "refreshExpiresIn", "idToken", "tokenType", "issuedTokenType", "scope", "profile", "Lcom/disney/id/android/model/OPTokenProfile;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/OPTokenProfile;)V", "getAccessToken", "()Ljava/lang/String;", "getExpiresIn", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRefreshToken", "getRefreshExpiresIn", "getIdToken", "getTokenType", "getIssuedTokenType", "getScope", "getProfile", "()Lcom/disney/id/android/model/OPTokenProfile;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/OPTokenProfile;)Lcom/disney/id/android/model/OPToken;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OPToken {
    public static final int $stable = 8;

    @SerializedName(com.disney.id.android.Token.ACCESS_TOKEN)
    @NotNull
    private final String accessToken;

    @SerializedName("expires_in")
    @Nullable
    private final Integer expiresIn;

    @SerializedName("id_token")
    @Nullable
    private final String idToken;

    @SerializedName("issued_token_type")
    @Nullable
    private final String issuedTokenType;

    @SerializedName("profile")
    @Nullable
    private final OPTokenProfile profile;

    @SerializedName("refresh_expires_in")
    @Nullable
    private final Integer refreshExpiresIn;

    @SerializedName("refresh_token")
    @Nullable
    private final String refreshToken;

    @SerializedName("scope")
    @Nullable
    private final String scope;

    @SerializedName("token_type")
    @Nullable
    private final String tokenType;

    public OPToken(@NotNull String str, @Nullable Integer num, @Nullable String str2, @Nullable Integer num2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable OPTokenProfile oPTokenProfile) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        this.accessToken = str;
        this.expiresIn = num;
        this.refreshToken = str2;
        this.refreshExpiresIn = num2;
        this.idToken = str3;
        this.tokenType = str4;
        this.issuedTokenType = str5;
        this.scope = str6;
        this.profile = oPTokenProfile;
    }

    public static /* synthetic */ OPToken copy$default(OPToken oPToken, String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, String str6, OPTokenProfile oPTokenProfile, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oPToken.accessToken;
        }
        if ((i & 2) != 0) {
            num = oPToken.expiresIn;
        }
        if ((i & 4) != 0) {
            str2 = oPToken.refreshToken;
        }
        if ((i & 8) != 0) {
            num2 = oPToken.refreshExpiresIn;
        }
        if ((i & 16) != 0) {
            str3 = oPToken.idToken;
        }
        if ((i & 32) != 0) {
            str4 = oPToken.tokenType;
        }
        if ((i & 64) != 0) {
            str5 = oPToken.issuedTokenType;
        }
        if ((i & 128) != 0) {
            str6 = oPToken.scope;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            oPTokenProfile = oPToken.profile;
        }
        String str7 = str6;
        OPTokenProfile oPTokenProfile2 = oPTokenProfile;
        String str8 = str4;
        String str9 = str5;
        String str10 = str3;
        String str11 = str2;
        return oPToken.copy(str, num, str11, num2, str10, str8, str9, str7, oPTokenProfile2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getExpiresIn() {
        return this.expiresIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OPTokenProfile getProfile() {
        return this.profile;
    }

    @NotNull
    public final OPToken copy(@NotNull String accessToken, @Nullable Integer expiresIn, @Nullable String refreshToken, @Nullable Integer refreshExpiresIn, @Nullable String idToken, @Nullable String tokenType, @Nullable String issuedTokenType, @Nullable String scope, @Nullable OPTokenProfile profile) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return new OPToken(accessToken, expiresIn, refreshToken, refreshExpiresIn, idToken, tokenType, issuedTokenType, scope, profile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OPToken)) {
            return false;
        }
        OPToken oPToken = (OPToken) other;
        return Intrinsics.areEqual(this.accessToken, oPToken.accessToken) && Intrinsics.areEqual(this.expiresIn, oPToken.expiresIn) && Intrinsics.areEqual(this.refreshToken, oPToken.refreshToken) && Intrinsics.areEqual(this.refreshExpiresIn, oPToken.refreshExpiresIn) && Intrinsics.areEqual(this.idToken, oPToken.idToken) && Intrinsics.areEqual(this.tokenType, oPToken.tokenType) && Intrinsics.areEqual(this.issuedTokenType, oPToken.issuedTokenType) && Intrinsics.areEqual(this.scope, oPToken.scope) && Intrinsics.areEqual(this.profile, oPToken.profile);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final Integer getExpiresIn() {
        return this.expiresIn;
    }

    @Nullable
    public final String getIdToken() {
        return this.idToken;
    }

    @Nullable
    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    @Nullable
    public final OPTokenProfile getProfile() {
        return this.profile;
    }

    @Nullable
    public final Integer getRefreshExpiresIn() {
        return this.refreshExpiresIn;
    }

    @Nullable
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @Nullable
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        Integer num = this.expiresIn;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.refreshToken;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.refreshExpiresIn;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.idToken;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tokenType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.issuedTokenType;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.scope;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        OPTokenProfile oPTokenProfile = this.profile;
        return iHashCode8 + (oPTokenProfile != null ? oPTokenProfile.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OPToken(accessToken=" + this.accessToken + ", expiresIn=" + this.expiresIn + ", refreshToken=" + this.refreshToken + ", refreshExpiresIn=" + this.refreshExpiresIn + ", idToken=" + this.idToken + ", tokenType=" + this.tokenType + ", issuedTokenType=" + this.issuedTokenType + ", scope=" + this.scope + ", profile=" + this.profile + ")";
    }
}
