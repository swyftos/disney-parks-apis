package com.disney.wdpro.profile_ui.identity.model;

import com.disney.wdpro.httpclient.authentication.model.g;
import com.disney.wdpro.profile_ui.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u0000 V2\u00020\u0001:\u0001VBÝ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001fJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001fJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001fJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010!J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001fJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010!J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001fJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010!J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010!J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u001fJ\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010\u001fJ\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010\u001fJ\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010\u001fJ\u008c\u0002\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b7\u0010\u001fJ\u0010\u00109\u001a\u000208HÖ\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010A\u001a\u0004\bC\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bD\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\bE\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bF\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010?\u001a\u0004\bG\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010?\u001a\u0004\bH\u0010\u001fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\bI\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bJ\u0010!R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010A\u001a\u0004\bK\u0010!R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\bL\u0010\u001fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\bM\u0010\u001fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010A\u001a\u0004\bN\u0010!R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\bO\u0010\u001fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010A\u001a\u0004\bP\u0010!R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010A\u001a\u0004\bQ\u0010!R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010?\u001a\u0004\bR\u0010\u001fR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010?\u001a\u0004\bS\u0010\u001fR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010?\u001a\u0004\bT\u0010\u001fR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010?\u001a\u0004\bU\u0010\u001f¨\u0006W"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "", "", "accessToken", "", "accessTokenCreation", "accessTokenExpiration", "accessTokenTTL", "accessTokenType", "authenticationTime", "authenticator", "clickbackType", "clientId", "highTrustExpiration", "highTrustTTL", "idToken", "loginValue", "mediumTrustTTL", "refreshToken", "refreshTokenExpiration", "refreshTokenTTL", "region", "scope", "sessionTransferKey", "swid", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/g;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessToken", "Ljava/lang/Long;", "getAccessTokenCreation", "getAccessTokenExpiration", "getAccessTokenTTL", "getAccessTokenType", "getAuthenticationTime", "getAuthenticator", "getClickbackType", "getClientId", "getHighTrustExpiration", "getHighTrustTTL", "getIdToken", "getLoginValue", "getMediumTrustTTL", "getRefreshToken", "getRefreshTokenExpiration", "getRefreshTokenTTL", "getRegion", "getScope", "getSessionTransferKey", "getSwid", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityToken {
    public static final long HIGH_TRUST_TTL = 1800;
    public static final long MEDIUM_TRUST_TTL = 604800;

    @Nullable
    private final String accessToken;

    @Nullable
    private final Long accessTokenCreation;

    @Nullable
    private final Long accessTokenExpiration;

    @Nullable
    private final Long accessTokenTTL;

    @Nullable
    private final String accessTokenType;

    @Nullable
    private final Long authenticationTime;

    @Nullable
    private final String authenticator;

    @Nullable
    private final String clickbackType;

    @Nullable
    private final String clientId;

    @Nullable
    private final Long highTrustExpiration;

    @Nullable
    private final Long highTrustTTL;

    @Nullable
    private final String idToken;

    @Nullable
    private final String loginValue;

    @Nullable
    private final Long mediumTrustTTL;

    @Nullable
    private final String refreshToken;

    @Nullable
    private final Long refreshTokenExpiration;

    @Nullable
    private final Long refreshTokenTTL;

    @Nullable
    private final String region;

    @Nullable
    private final String scope;

    @Nullable
    private final String sessionTransferKey;

    @Nullable
    private final String swid;

    public IdentityToken(@Nullable String str, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable String str2, @Nullable Long l4, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Long l5, @Nullable Long l6, @Nullable String str6, @Nullable String str7, @Nullable Long l7, @Nullable String str8, @Nullable Long l8, @Nullable Long l9, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        this.accessToken = str;
        this.accessTokenCreation = l;
        this.accessTokenExpiration = l2;
        this.accessTokenTTL = l3;
        this.accessTokenType = str2;
        this.authenticationTime = l4;
        this.authenticator = str3;
        this.clickbackType = str4;
        this.clientId = str5;
        this.highTrustExpiration = l5;
        this.highTrustTTL = l6;
        this.idToken = str6;
        this.loginValue = str7;
        this.mediumTrustTTL = l7;
        this.refreshToken = str8;
        this.refreshTokenExpiration = l8;
        this.refreshTokenTTL = l9;
        this.region = str9;
        this.scope = str10;
        this.sessionTransferKey = str11;
        this.swid = str12;
    }

    public static /* synthetic */ IdentityToken copy$default(IdentityToken identityToken, String str, Long l, Long l2, Long l3, String str2, Long l4, String str3, String str4, String str5, Long l5, Long l6, String str6, String str7, Long l7, String str8, Long l8, Long l9, String str9, String str10, String str11, String str12, int i, Object obj) {
        String str13;
        String str14;
        String str15 = (i & 1) != 0 ? identityToken.accessToken : str;
        Long l10 = (i & 2) != 0 ? identityToken.accessTokenCreation : l;
        Long l11 = (i & 4) != 0 ? identityToken.accessTokenExpiration : l2;
        Long l12 = (i & 8) != 0 ? identityToken.accessTokenTTL : l3;
        String str16 = (i & 16) != 0 ? identityToken.accessTokenType : str2;
        Long l13 = (i & 32) != 0 ? identityToken.authenticationTime : l4;
        String str17 = (i & 64) != 0 ? identityToken.authenticator : str3;
        String str18 = (i & 128) != 0 ? identityToken.clickbackType : str4;
        String str19 = (i & 256) != 0 ? identityToken.clientId : str5;
        Long l14 = (i & 512) != 0 ? identityToken.highTrustExpiration : l5;
        Long l15 = (i & 1024) != 0 ? identityToken.highTrustTTL : l6;
        String str20 = (i & 2048) != 0 ? identityToken.idToken : str6;
        String str21 = (i & 4096) != 0 ? identityToken.loginValue : str7;
        Long l16 = (i & 8192) != 0 ? identityToken.mediumTrustTTL : l7;
        String str22 = str15;
        String str23 = (i & 16384) != 0 ? identityToken.refreshToken : str8;
        Long l17 = (i & 32768) != 0 ? identityToken.refreshTokenExpiration : l8;
        Long l18 = (i & 65536) != 0 ? identityToken.refreshTokenTTL : l9;
        String str24 = (i & 131072) != 0 ? identityToken.region : str9;
        String str25 = (i & 262144) != 0 ? identityToken.scope : str10;
        String str26 = (i & 524288) != 0 ? identityToken.sessionTransferKey : str11;
        if ((i & 1048576) != 0) {
            str14 = str26;
            str13 = identityToken.swid;
        } else {
            str13 = str12;
            str14 = str26;
        }
        return identityToken.copy(str22, l10, l11, l12, str16, l13, str17, str18, str19, l14, l15, str20, str21, l16, str23, l17, l18, str24, str25, str14, str13);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getHighTrustExpiration() {
        return this.highTrustExpiration;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getHighTrustTTL() {
        return this.highTrustTTL;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLoginValue() {
        return this.loginValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getMediumTrustTTL() {
        return this.mediumTrustTTL;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getRefreshTokenExpiration() {
        return this.refreshTokenExpiration;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getRefreshTokenTTL() {
        return this.refreshTokenTTL;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getAccessTokenCreation() {
        return this.accessTokenCreation;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSessionTransferKey() {
        return this.sessionTransferKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getAccessTokenExpiration() {
        return this.accessTokenExpiration;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getAccessTokenTTL() {
        return this.accessTokenTTL;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getAuthenticationTime() {
        return this.authenticationTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAuthenticator() {
        return this.authenticator;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getClickbackType() {
        return this.clickbackType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final IdentityToken copy(@Nullable String accessToken, @Nullable Long accessTokenCreation, @Nullable Long accessTokenExpiration, @Nullable Long accessTokenTTL, @Nullable String accessTokenType, @Nullable Long authenticationTime, @Nullable String authenticator, @Nullable String clickbackType, @Nullable String clientId, @Nullable Long highTrustExpiration, @Nullable Long highTrustTTL, @Nullable String idToken, @Nullable String loginValue, @Nullable Long mediumTrustTTL, @Nullable String refreshToken, @Nullable Long refreshTokenExpiration, @Nullable Long refreshTokenTTL, @Nullable String region, @Nullable String scope, @Nullable String sessionTransferKey, @Nullable String swid) {
        return new IdentityToken(accessToken, accessTokenCreation, accessTokenExpiration, accessTokenTTL, accessTokenType, authenticationTime, authenticator, clickbackType, clientId, highTrustExpiration, highTrustTTL, idToken, loginValue, mediumTrustTTL, refreshToken, refreshTokenExpiration, refreshTokenTTL, region, scope, sessionTransferKey, swid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityToken)) {
            return false;
        }
        IdentityToken identityToken = (IdentityToken) other;
        return Intrinsics.areEqual(this.accessToken, identityToken.accessToken) && Intrinsics.areEqual(this.accessTokenCreation, identityToken.accessTokenCreation) && Intrinsics.areEqual(this.accessTokenExpiration, identityToken.accessTokenExpiration) && Intrinsics.areEqual(this.accessTokenTTL, identityToken.accessTokenTTL) && Intrinsics.areEqual(this.accessTokenType, identityToken.accessTokenType) && Intrinsics.areEqual(this.authenticationTime, identityToken.authenticationTime) && Intrinsics.areEqual(this.authenticator, identityToken.authenticator) && Intrinsics.areEqual(this.clickbackType, identityToken.clickbackType) && Intrinsics.areEqual(this.clientId, identityToken.clientId) && Intrinsics.areEqual(this.highTrustExpiration, identityToken.highTrustExpiration) && Intrinsics.areEqual(this.highTrustTTL, identityToken.highTrustTTL) && Intrinsics.areEqual(this.idToken, identityToken.idToken) && Intrinsics.areEqual(this.loginValue, identityToken.loginValue) && Intrinsics.areEqual(this.mediumTrustTTL, identityToken.mediumTrustTTL) && Intrinsics.areEqual(this.refreshToken, identityToken.refreshToken) && Intrinsics.areEqual(this.refreshTokenExpiration, identityToken.refreshTokenExpiration) && Intrinsics.areEqual(this.refreshTokenTTL, identityToken.refreshTokenTTL) && Intrinsics.areEqual(this.region, identityToken.region) && Intrinsics.areEqual(this.scope, identityToken.scope) && Intrinsics.areEqual(this.sessionTransferKey, identityToken.sessionTransferKey) && Intrinsics.areEqual(this.swid, identityToken.swid);
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final Long getAccessTokenCreation() {
        return this.accessTokenCreation;
    }

    @Nullable
    public final Long getAccessTokenExpiration() {
        return this.accessTokenExpiration;
    }

    @Nullable
    public final Long getAccessTokenTTL() {
        return this.accessTokenTTL;
    }

    @Nullable
    public final String getAccessTokenType() {
        return this.accessTokenType;
    }

    @Nullable
    public final Long getAuthenticationTime() {
        return this.authenticationTime;
    }

    @Nullable
    public final String getAuthenticator() {
        return this.authenticator;
    }

    @Nullable
    public final String getClickbackType() {
        return this.clickbackType;
    }

    @Nullable
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    public final Long getHighTrustExpiration() {
        return this.highTrustExpiration;
    }

    @Nullable
    public final Long getHighTrustTTL() {
        return this.highTrustTTL;
    }

    @Nullable
    public final String getIdToken() {
        return this.idToken;
    }

    @Nullable
    public final String getLoginValue() {
        return this.loginValue;
    }

    @Nullable
    public final Long getMediumTrustTTL() {
        return this.mediumTrustTTL;
    }

    @Nullable
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @Nullable
    public final Long getRefreshTokenExpiration() {
        return this.refreshTokenExpiration;
    }

    @Nullable
    public final Long getRefreshTokenTTL() {
        return this.refreshTokenTTL;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    public final String getSessionTransferKey() {
        return this.sessionTransferKey;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    public final g getTrustLevel() {
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) Constants.MILLIS_PER_SECOND);
        Long l = this.authenticationTime;
        Intrinsics.checkNotNull(l);
        long jLongValue = jCurrentTimeMillis - l.longValue();
        if (jLongValue < HIGH_TRUST_TTL) {
            return g.High;
        }
        return jLongValue < MEDIUM_TRUST_TTL ? g.Medium : g.Low;
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.accessTokenCreation;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.accessTokenExpiration;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.accessTokenTTL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.accessTokenType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l4 = this.authenticationTime;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str3 = this.authenticator;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clickbackType;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clientId;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l5 = this.highTrustExpiration;
        int iHashCode10 = (iHashCode9 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.highTrustTTL;
        int iHashCode11 = (iHashCode10 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str6 = this.idToken;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.loginValue;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l7 = this.mediumTrustTTL;
        int iHashCode14 = (iHashCode13 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str8 = this.refreshToken;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l8 = this.refreshTokenExpiration;
        int iHashCode16 = (iHashCode15 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.refreshTokenTTL;
        int iHashCode17 = (iHashCode16 + (l9 == null ? 0 : l9.hashCode())) * 31;
        String str9 = this.region;
        int iHashCode18 = (iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.scope;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.sessionTransferKey;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.swid;
        return iHashCode20 + (str12 != null ? str12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityToken(accessToken=" + this.accessToken + ", accessTokenCreation=" + this.accessTokenCreation + ", accessTokenExpiration=" + this.accessTokenExpiration + ", accessTokenTTL=" + this.accessTokenTTL + ", accessTokenType=" + this.accessTokenType + ", authenticationTime=" + this.authenticationTime + ", authenticator=" + this.authenticator + ", clickbackType=" + this.clickbackType + ", clientId=" + this.clientId + ", highTrustExpiration=" + this.highTrustExpiration + ", highTrustTTL=" + this.highTrustTTL + ", idToken=" + this.idToken + ", loginValue=" + this.loginValue + ", mediumTrustTTL=" + this.mediumTrustTTL + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiration=" + this.refreshTokenExpiration + ", refreshTokenTTL=" + this.refreshTokenTTL + ", region=" + this.region + ", scope=" + this.scope + ", sessionTransferKey=" + this.sessionTransferKey + ", swid=" + this.swid + ")";
    }

    public /* synthetic */ IdentityToken(String str, Long l, Long l2, Long l3, String str2, Long l4, String str3, String str4, String str5, Long l5, Long l6, String str6, String str7, Long l7, String str8, Long l8, Long l9, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, l, l2, l3, str2, l4, str3, str4, str5, l5, (i & 1024) != 0 ? Long.valueOf(HIGH_TRUST_TTL) : l6, str6, str7, (i & 8192) != 0 ? Long.valueOf(MEDIUM_TRUST_TTL) : l7, str8, l8, l9, str9, str10, str11, str12);
    }
}
