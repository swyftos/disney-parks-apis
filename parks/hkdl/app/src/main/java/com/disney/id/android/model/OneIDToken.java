package com.disney.id.android.model;

import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b<\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 Jà\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\u000b2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020HHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b)\u0010 R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b*\u0010 R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b-\u0010 R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b.\u0010 R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b/\u0010 R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b0\u0010 ¨\u0006J"}, d2 = {"Lcom/disney/id/android/model/OneIDToken;", "", "accessToken", "", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "swid", "ttl", "", "refreshTtl", "scope", "sso", "", "idToken", "authenticator", IdentityBiometricSupport.LOGIN_VALUE, "highTrustExpiresIn", "initialGrantInChainTime", "clientId", "sessionTransferKey", "exp", "iat", "refreshExp", "highTrustExp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getSwid", "getTtl", "()J", "getRefreshTtl", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getScope", "getSso", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIdToken", "getAuthenticator", "getLoginValue", "getHighTrustExpiresIn", "getInitialGrantInChainTime", "getClientId", "getSessionTransferKey", "getExp", "getIat", "getRefreshExp", "getHighTrustExp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/disney/id/android/model/OneIDToken;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OneIDToken {
    public static final int $stable = 0;

    @SerializedName(com.disney.id.android.Token.ACCESS_TOKEN)
    private final String accessToken;

    @SerializedName("authenticator")
    private final String authenticator;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID)
    private final String clientId;

    @SerializedName("exp")
    private final Long exp;

    @SerializedName("high_trust_exp")
    private final Long highTrustExp;

    @SerializedName("high_trust_expires_in")
    private final Long highTrustExpiresIn;

    @SerializedName("iat")
    private final Long iat;

    @SerializedName("id_token")
    private final String idToken;

    @SerializedName("initial_grant_in_chain_time")
    private final Long initialGrantInChainTime;

    @SerializedName(IdentityBiometricSupport.LOGIN_VALUE)
    private final String loginValue;

    @SerializedName("refresh_exp")
    private final Long refreshExp;

    @SerializedName("refresh_token")
    private final String refreshToken;

    @SerializedName("refresh_ttl")
    private final Long refreshTtl;

    @SerializedName("scope")
    private final String scope;

    @SerializedName("sessionTransferKey")
    private final String sessionTransferKey;

    @SerializedName("sso")
    private final Boolean sso;

    @SerializedName("swid")
    private final String swid;

    @SerializedName("ttl")
    private final long ttl;

    public OneIDToken(String str, String str2, String str3, long j, Long l, String str4, Boolean bool, String str5, String str6, String str7, Long l2, Long l3, String str8, String str9, Long l4, Long l5, Long l6, Long l7) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "swid");
        this.accessToken = str;
        this.refreshToken = str2;
        this.swid = str3;
        this.ttl = j;
        this.refreshTtl = l;
        this.scope = str4;
        this.sso = bool;
        this.idToken = str5;
        this.authenticator = str6;
        this.loginValue = str7;
        this.highTrustExpiresIn = l2;
        this.initialGrantInChainTime = l3;
        this.clientId = str8;
        this.sessionTransferKey = str9;
        this.exp = l4;
        this.iat = l5;
        this.refreshExp = l6;
        this.highTrustExp = l7;
    }

    public static /* synthetic */ OneIDToken copy$default(OneIDToken oneIDToken, String str, String str2, String str3, long j, Long l, String str4, Boolean bool, String str5, String str6, String str7, Long l2, Long l3, String str8, String str9, Long l4, Long l5, Long l6, Long l7, int i, Object obj) {
        Long l8;
        Long l9;
        String str10 = (i & 1) != 0 ? oneIDToken.accessToken : str;
        String str11 = (i & 2) != 0 ? oneIDToken.refreshToken : str2;
        String str12 = (i & 4) != 0 ? oneIDToken.swid : str3;
        long j2 = (i & 8) != 0 ? oneIDToken.ttl : j;
        Long l10 = (i & 16) != 0 ? oneIDToken.refreshTtl : l;
        String str13 = (i & 32) != 0 ? oneIDToken.scope : str4;
        Boolean bool2 = (i & 64) != 0 ? oneIDToken.sso : bool;
        String str14 = (i & Barcode.ITF) != 0 ? oneIDToken.idToken : str5;
        String str15 = (i & 256) != 0 ? oneIDToken.authenticator : str6;
        String str16 = (i & Barcode.UPC_A) != 0 ? oneIDToken.loginValue : str7;
        Long l11 = (i & Barcode.UPC_E) != 0 ? oneIDToken.highTrustExpiresIn : l2;
        Long l12 = (i & Barcode.PDF417) != 0 ? oneIDToken.initialGrantInChainTime : l3;
        String str17 = (i & Barcode.AZTEC) != 0 ? oneIDToken.clientId : str8;
        String str18 = str10;
        String str19 = (i & 8192) != 0 ? oneIDToken.sessionTransferKey : str9;
        Long l13 = (i & 16384) != 0 ? oneIDToken.exp : l4;
        Long l14 = (i & 32768) != 0 ? oneIDToken.iat : l5;
        Long l15 = (i & 65536) != 0 ? oneIDToken.refreshExp : l6;
        if ((i & 131072) != 0) {
            l9 = l15;
            l8 = oneIDToken.highTrustExp;
        } else {
            l8 = l7;
            l9 = l15;
        }
        return oneIDToken.copy(str18, str11, str12, j2, l10, str13, bool2, str14, str15, str16, l11, l12, str17, str19, l13, l14, l9, l8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLoginValue() {
        return this.loginValue;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getHighTrustExpiresIn() {
        return this.highTrustExpiresIn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getInitialGrantInChainTime() {
        return this.initialGrantInChainTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSessionTransferKey() {
        return this.sessionTransferKey;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getExp() {
        return this.exp;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getIat() {
        return this.iat;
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
    public final long getTtl() {
        return this.ttl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getRefreshTtl() {
        return this.refreshTtl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getSso() {
        return this.sso;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAuthenticator() {
        return this.authenticator;
    }

    public final OneIDToken copy(String accessToken, String refreshToken, String swid, long ttl, Long refreshTtl, String scope, Boolean sso, String idToken, String authenticator, String loginValue, Long highTrustExpiresIn, Long initialGrantInChainTime, String clientId, String sessionTransferKey, Long exp, Long iat, Long refreshExp, Long highTrustExp) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(swid, "swid");
        return new OneIDToken(accessToken, refreshToken, swid, ttl, refreshTtl, scope, sso, idToken, authenticator, loginValue, highTrustExpiresIn, initialGrantInChainTime, clientId, sessionTransferKey, exp, iat, refreshExp, highTrustExp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneIDToken)) {
            return false;
        }
        OneIDToken oneIDToken = (OneIDToken) other;
        return Intrinsics.areEqual(this.accessToken, oneIDToken.accessToken) && Intrinsics.areEqual(this.refreshToken, oneIDToken.refreshToken) && Intrinsics.areEqual(this.swid, oneIDToken.swid) && this.ttl == oneIDToken.ttl && Intrinsics.areEqual(this.refreshTtl, oneIDToken.refreshTtl) && Intrinsics.areEqual(this.scope, oneIDToken.scope) && Intrinsics.areEqual(this.sso, oneIDToken.sso) && Intrinsics.areEqual(this.idToken, oneIDToken.idToken) && Intrinsics.areEqual(this.authenticator, oneIDToken.authenticator) && Intrinsics.areEqual(this.loginValue, oneIDToken.loginValue) && Intrinsics.areEqual(this.highTrustExpiresIn, oneIDToken.highTrustExpiresIn) && Intrinsics.areEqual(this.initialGrantInChainTime, oneIDToken.initialGrantInChainTime) && Intrinsics.areEqual(this.clientId, oneIDToken.clientId) && Intrinsics.areEqual(this.sessionTransferKey, oneIDToken.sessionTransferKey) && Intrinsics.areEqual(this.exp, oneIDToken.exp) && Intrinsics.areEqual(this.iat, oneIDToken.iat) && Intrinsics.areEqual(this.refreshExp, oneIDToken.refreshExp) && Intrinsics.areEqual(this.highTrustExp, oneIDToken.highTrustExp);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getAuthenticator() {
        return this.authenticator;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final Long getExp() {
        return this.exp;
    }

    public final Long getHighTrustExp() {
        return this.highTrustExp;
    }

    public final Long getHighTrustExpiresIn() {
        return this.highTrustExpiresIn;
    }

    public final Long getIat() {
        return this.iat;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final Long getInitialGrantInChainTime() {
        return this.initialGrantInChainTime;
    }

    public final String getLoginValue() {
        return this.loginValue;
    }

    public final Long getRefreshExp() {
        return this.refreshExp;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final Long getRefreshTtl() {
        return this.refreshTtl;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getSessionTransferKey() {
        return this.sessionTransferKey;
    }

    public final Boolean getSso() {
        return this.sso;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final long getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        String str = this.refreshToken;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.swid.hashCode()) * 31) + Long.hashCode(this.ttl)) * 31;
        Long l = this.refreshTtl;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.scope;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.sso;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.idToken;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authenticator;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.loginValue;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.highTrustExpiresIn;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.initialGrantInChainTime;
        int iHashCode10 = (iHashCode9 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str6 = this.clientId;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sessionTransferKey;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l4 = this.exp;
        int iHashCode13 = (iHashCode12 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.iat;
        int iHashCode14 = (iHashCode13 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.refreshExp;
        int iHashCode15 = (iHashCode14 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.highTrustExp;
        return iHashCode15 + (l7 != null ? l7.hashCode() : 0);
    }

    public String toString() {
        return "OneIDToken(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", swid=" + this.swid + ", ttl=" + this.ttl + ", refreshTtl=" + this.refreshTtl + ", scope=" + this.scope + ", sso=" + this.sso + ", idToken=" + this.idToken + ", authenticator=" + this.authenticator + ", loginValue=" + this.loginValue + ", highTrustExpiresIn=" + this.highTrustExpiresIn + ", initialGrantInChainTime=" + this.initialGrantInChainTime + ", clientId=" + this.clientId + ", sessionTransferKey=" + this.sessionTransferKey + ", exp=" + this.exp + ", iat=" + this.iat + ", refreshExp=" + this.refreshExp + ", highTrustExp=" + this.highTrustExp + ")";
    }
}
