package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Guest.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0001IB¹\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\r\u0010>\u001a\u00020\u0000H\u0000¢\u0006\u0002\b?Jæ\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\r\u0010D\u001a\u00020\u0000H\u0000¢\u0006\u0002\bEJ\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b \u0010\u0018R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b!\u0010\u0018R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\"\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b&\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b(\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001b¨\u0006J"}, d2 = {"Lcom/disney/id/android/Token;", "", OneIDRecoveryContext.ACCESS_TOKEN, "", "refreshToken", "swid", "accessTokenTTL", "", "refreshTokenTTL", "highTrustTTL", "initialGrantInChain", "scope", "idToken", "authenticator", "loginValue", "clickbackType", "sessionTransferKey", "clientId", "iat", "accessExp", "refreshExp", "highTrustExp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccessExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAccessToken", "()Ljava/lang/String;", "getAccessTokenTTL", "getAuthenticator", "getClickbackType", "getClientId", "getHighTrustExp", "getHighTrustTTL", "getIat", "getIdToken", "getInitialGrantInChain", "getLoginValue", "getRefreshExp", "getRefreshToken", "getRefreshTokenTTL", "getScope", "getSessionTransferKey", "getSwid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "copy$OneID_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/disney/id/android/Token;", "equals", "", "other", "exposedCopy", "exposedCopy$OneID_release", "hashCode", "", "toString", "Companion", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Token {
    public static final String ACCESS_TOKEN = "access_token";
    public static final String SWID = "swid";

    @SerializedName("exp")
    private final Long accessExp;

    @SerializedName(ACCESS_TOKEN)
    private final String accessToken;

    @SerializedName("ttl")
    private final Long accessTokenTTL;
    private final String authenticator;
    private final String clickbackType;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID)
    private final String clientId;

    @SerializedName("high_trust_exp")
    private final Long highTrustExp;

    @SerializedName("high_trust_expires_in")
    private final Long highTrustTTL;

    @SerializedName("iat")
    private final Long iat;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_ID_TOKEN)
    private final String idToken;

    @SerializedName("initial_grant_in_chain_time")
    private final Long initialGrantInChain;
    private final String loginValue;

    @SerializedName("refresh_exp")
    private final Long refreshExp;

    @SerializedName("refresh_token")
    private final String refreshToken;

    @SerializedName("refresh_ttl")
    private final Long refreshTokenTTL;
    private final String scope;
    private final String sessionTransferKey;
    private final String swid;

    public static /* synthetic */ Token copy$default(Token token, String str, String str2, String str3, Long l, Long l2, Long l3, Long l4, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Long l5, Long l6, Long l7, Long l8, int i, Object obj) {
        Long l9;
        Long l10;
        String str11 = (i & 1) != 0 ? token.accessToken : str;
        String str12 = (i & 2) != 0 ? token.refreshToken : str2;
        String str13 = (i & 4) != 0 ? token.swid : str3;
        Long l11 = (i & 8) != 0 ? token.accessTokenTTL : l;
        Long l12 = (i & 16) != 0 ? token.refreshTokenTTL : l2;
        Long l13 = (i & 32) != 0 ? token.highTrustTTL : l3;
        Long l14 = (i & 64) != 0 ? token.initialGrantInChain : l4;
        String str14 = (i & 128) != 0 ? token.scope : str4;
        String str15 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? token.idToken : str5;
        String str16 = (i & 512) != 0 ? token.authenticator : str6;
        String str17 = (i & 1024) != 0 ? token.loginValue : str7;
        String str18 = (i & 2048) != 0 ? token.clickbackType : str8;
        String str19 = (i & 4096) != 0 ? token.sessionTransferKey : str9;
        String str20 = (i & 8192) != 0 ? token.clientId : str10;
        String str21 = str11;
        Long l15 = (i & 16384) != 0 ? token.iat : l5;
        Long l16 = (i & 32768) != 0 ? token.accessExp : l6;
        Long l17 = (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? token.refreshExp : l7;
        if ((i & 131072) != 0) {
            l10 = l17;
            l9 = token.highTrustExp;
        } else {
            l9 = l8;
            l10 = l17;
        }
        return token.copy(str21, str12, str13, l11, l12, l13, l14, str14, str15, str16, str17, str18, str19, str20, l15, l16, l10, l9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAuthenticator() {
        return this.authenticator;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLoginValue() {
        return this.loginValue;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getClickbackType() {
        return this.clickbackType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSessionTransferKey() {
        return this.sessionTransferKey;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getIat() {
        return this.iat;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getAccessExp() {
        return this.accessExp;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getRefreshExp() {
        return this.refreshExp;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long getHighTrustExp() {
        return this.highTrustExp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getAccessTokenTTL() {
        return this.accessTokenTTL;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getRefreshTokenTTL() {
        return this.refreshTokenTTL;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getHighTrustTTL() {
        return this.highTrustTTL;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getInitialGrantInChain() {
        return this.initialGrantInChain;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    public final Token copy(String accessToken, String refreshToken, String swid, Long accessTokenTTL, Long refreshTokenTTL, Long highTrustTTL, Long initialGrantInChain, String scope, String idToken, String authenticator, String loginValue, String clickbackType, String sessionTransferKey, String clientId, Long iat, Long accessExp, Long refreshExp, Long highTrustExp) {
        return new Token(accessToken, refreshToken, swid, accessTokenTTL, refreshTokenTTL, highTrustTTL, initialGrantInChain, scope, idToken, authenticator, loginValue, clickbackType, sessionTransferKey, clientId, iat, accessExp, refreshExp, highTrustExp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Token)) {
            return false;
        }
        Token token = (Token) other;
        return Intrinsics.areEqual(this.accessToken, token.accessToken) && Intrinsics.areEqual(this.refreshToken, token.refreshToken) && Intrinsics.areEqual(this.swid, token.swid) && Intrinsics.areEqual(this.accessTokenTTL, token.accessTokenTTL) && Intrinsics.areEqual(this.refreshTokenTTL, token.refreshTokenTTL) && Intrinsics.areEqual(this.highTrustTTL, token.highTrustTTL) && Intrinsics.areEqual(this.initialGrantInChain, token.initialGrantInChain) && Intrinsics.areEqual(this.scope, token.scope) && Intrinsics.areEqual(this.idToken, token.idToken) && Intrinsics.areEqual(this.authenticator, token.authenticator) && Intrinsics.areEqual(this.loginValue, token.loginValue) && Intrinsics.areEqual(this.clickbackType, token.clickbackType) && Intrinsics.areEqual(this.sessionTransferKey, token.sessionTransferKey) && Intrinsics.areEqual(this.clientId, token.clientId) && Intrinsics.areEqual(this.iat, token.iat) && Intrinsics.areEqual(this.accessExp, token.accessExp) && Intrinsics.areEqual(this.refreshExp, token.refreshExp) && Intrinsics.areEqual(this.highTrustExp, token.highTrustExp);
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.refreshToken;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.swid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.accessTokenTTL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.refreshTokenTTL;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.highTrustTTL;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.initialGrantInChain;
        int iHashCode7 = (iHashCode6 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str4 = this.scope;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.idToken;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.authenticator;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.loginValue;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.clickbackType;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.sessionTransferKey;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.clientId;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l5 = this.iat;
        int iHashCode15 = (iHashCode14 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.accessExp;
        int iHashCode16 = (iHashCode15 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.refreshExp;
        int iHashCode17 = (iHashCode16 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.highTrustExp;
        return iHashCode17 + (l8 != null ? l8.hashCode() : 0);
    }

    public String toString() {
        return "Token(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", swid=" + this.swid + ", accessTokenTTL=" + this.accessTokenTTL + ", refreshTokenTTL=" + this.refreshTokenTTL + ", highTrustTTL=" + this.highTrustTTL + ", initialGrantInChain=" + this.initialGrantInChain + ", scope=" + this.scope + ", idToken=" + this.idToken + ", authenticator=" + this.authenticator + ", loginValue=" + this.loginValue + ", clickbackType=" + this.clickbackType + ", sessionTransferKey=" + this.sessionTransferKey + ", clientId=" + this.clientId + ", iat=" + this.iat + ", accessExp=" + this.accessExp + ", refreshExp=" + this.refreshExp + ", highTrustExp=" + this.highTrustExp + ")";
    }

    public Token(String str, String str2, String str3, Long l, Long l2, Long l3, Long l4, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Long l5, Long l6, Long l7, Long l8) {
        this.accessToken = str;
        this.refreshToken = str2;
        this.swid = str3;
        this.accessTokenTTL = l;
        this.refreshTokenTTL = l2;
        this.highTrustTTL = l3;
        this.initialGrantInChain = l4;
        this.scope = str4;
        this.idToken = str5;
        this.authenticator = str6;
        this.loginValue = str7;
        this.clickbackType = str8;
        this.sessionTransferKey = str9;
        this.clientId = str10;
        this.iat = l5;
        this.accessExp = l6;
        this.refreshExp = l7;
        this.highTrustExp = l8;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final Long getAccessTokenTTL() {
        return this.accessTokenTTL;
    }

    public final Long getRefreshTokenTTL() {
        return this.refreshTokenTTL;
    }

    public final Long getHighTrustTTL() {
        return this.highTrustTTL;
    }

    public final Long getInitialGrantInChain() {
        return this.initialGrantInChain;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getAuthenticator() {
        return this.authenticator;
    }

    public final String getLoginValue() {
        return this.loginValue;
    }

    public final String getClickbackType() {
        return this.clickbackType;
    }

    public final String getSessionTransferKey() {
        return this.sessionTransferKey;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final Long getIat() {
        return this.iat;
    }

    public final Long getAccessExp() {
        return this.accessExp;
    }

    public final Long getRefreshExp() {
        return this.refreshExp;
    }

    public final Long getHighTrustExp() {
        return this.highTrustExp;
    }

    public final Token copy$OneID_release() {
        return new Token(this.accessToken, this.refreshToken, this.swid, this.accessTokenTTL, this.refreshTokenTTL, this.highTrustTTL, this.initialGrantInChain, this.scope, this.idToken, this.authenticator, this.loginValue, this.clickbackType, this.sessionTransferKey, this.clientId, this.iat, this.accessExp, this.refreshExp, this.highTrustExp);
    }

    public final Token exposedCopy$OneID_release() {
        return new Token(this.accessToken, null, this.swid, this.accessTokenTTL, this.refreshTokenTTL, this.highTrustTTL, this.initialGrantInChain, this.scope, this.idToken, this.authenticator, this.loginValue, this.clickbackType, this.sessionTransferKey, this.clientId, this.iat, this.accessExp, this.refreshExp, this.highTrustExp);
    }
}
