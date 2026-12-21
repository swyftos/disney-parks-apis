package com.disney.wdpro.profile_ui.lightbox;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LightBoxToken.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b&\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b'\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b(\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b)\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b*\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b+\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b,\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b-\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b.\u0010#R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b/\u0010\u0019R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b0\u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b1\u0010\u0019R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b2\u0010#R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b3\u0010\u0019R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b4\u0010\u0019R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b5\u0010\u0019¨\u00066"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxToken;", "", "", "accessExp", "", "accessToken", "accessTokenTTL", "authenticator", "clickbackType", "clientId", "highTrustExp", "highTrustTTL", "iat", "idToken", "initialGrantInChain", "loginValue", "refreshExp", "refreshToken", "refreshTokenTTL", "scope", "sessionTransferKey", "swid", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getAccessExp", "()Ljava/lang/Long;", "Ljava/lang/String;", "getAccessToken", "getAccessTokenTTL", "getAuthenticator", "getClickbackType", "getClientId", "getHighTrustExp", "getHighTrustTTL", "getIat", "getIdToken", "getInitialGrantInChain", "getLoginValue", "getRefreshExp", "getRefreshToken", "getRefreshTokenTTL", "getScope", "getSessionTransferKey", "getSwid", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LightBoxToken {
    private final Long accessExp;
    private final String accessToken;
    private final Long accessTokenTTL;
    private final String authenticator;
    private final String clickbackType;
    private final String clientId;
    private final Long highTrustExp;
    private final Long highTrustTTL;
    private final Long iat;
    private final String idToken;
    private final Long initialGrantInChain;
    private final String loginValue;
    private final Long refreshExp;
    private final String refreshToken;
    private final Long refreshTokenTTL;
    private final String scope;
    private final String sessionTransferKey;
    private final String swid;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightBoxToken)) {
            return false;
        }
        LightBoxToken lightBoxToken = (LightBoxToken) other;
        return Intrinsics.areEqual(this.accessExp, lightBoxToken.accessExp) && Intrinsics.areEqual(this.accessToken, lightBoxToken.accessToken) && Intrinsics.areEqual(this.accessTokenTTL, lightBoxToken.accessTokenTTL) && Intrinsics.areEqual(this.authenticator, lightBoxToken.authenticator) && Intrinsics.areEqual(this.clickbackType, lightBoxToken.clickbackType) && Intrinsics.areEqual(this.clientId, lightBoxToken.clientId) && Intrinsics.areEqual(this.highTrustExp, lightBoxToken.highTrustExp) && Intrinsics.areEqual(this.highTrustTTL, lightBoxToken.highTrustTTL) && Intrinsics.areEqual(this.iat, lightBoxToken.iat) && Intrinsics.areEqual(this.idToken, lightBoxToken.idToken) && Intrinsics.areEqual(this.initialGrantInChain, lightBoxToken.initialGrantInChain) && Intrinsics.areEqual(this.loginValue, lightBoxToken.loginValue) && Intrinsics.areEqual(this.refreshExp, lightBoxToken.refreshExp) && Intrinsics.areEqual(this.refreshToken, lightBoxToken.refreshToken) && Intrinsics.areEqual(this.refreshTokenTTL, lightBoxToken.refreshTokenTTL) && Intrinsics.areEqual(this.scope, lightBoxToken.scope) && Intrinsics.areEqual(this.sessionTransferKey, lightBoxToken.sessionTransferKey) && Intrinsics.areEqual(this.swid, lightBoxToken.swid);
    }

    public int hashCode() {
        Long l = this.accessExp;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.accessToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.accessTokenTTL;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.authenticator;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickbackType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clientId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l3 = this.highTrustExp;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.highTrustTTL;
        int iHashCode8 = (iHashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.iat;
        int iHashCode9 = (iHashCode8 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str5 = this.idToken;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l6 = this.initialGrantInChain;
        int iHashCode11 = (iHashCode10 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str6 = this.loginValue;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l7 = this.refreshExp;
        int iHashCode13 = (iHashCode12 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str7 = this.refreshToken;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l8 = this.refreshTokenTTL;
        int iHashCode15 = (iHashCode14 + (l8 == null ? 0 : l8.hashCode())) * 31;
        String str8 = this.scope;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.sessionTransferKey;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.swid;
        return iHashCode17 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "LightBoxToken(accessExp=" + this.accessExp + ", accessToken=" + this.accessToken + ", accessTokenTTL=" + this.accessTokenTTL + ", authenticator=" + this.authenticator + ", clickbackType=" + this.clickbackType + ", clientId=" + this.clientId + ", highTrustExp=" + this.highTrustExp + ", highTrustTTL=" + this.highTrustTTL + ", iat=" + this.iat + ", idToken=" + this.idToken + ", initialGrantInChain=" + this.initialGrantInChain + ", loginValue=" + this.loginValue + ", refreshExp=" + this.refreshExp + ", refreshToken=" + this.refreshToken + ", refreshTokenTTL=" + this.refreshTokenTTL + ", scope=" + this.scope + ", sessionTransferKey=" + this.sessionTransferKey + ", swid=" + this.swid + ")";
    }

    public LightBoxToken(Long l, String str, Long l2, String str2, String str3, String str4, Long l3, Long l4, Long l5, String str5, Long l6, String str6, Long l7, String str7, Long l8, String str8, String str9, String str10) {
        this.accessExp = l;
        this.accessToken = str;
        this.accessTokenTTL = l2;
        this.authenticator = str2;
        this.clickbackType = str3;
        this.clientId = str4;
        this.highTrustExp = l3;
        this.highTrustTTL = l4;
        this.iat = l5;
        this.idToken = str5;
        this.initialGrantInChain = l6;
        this.loginValue = str6;
        this.refreshExp = l7;
        this.refreshToken = str7;
        this.refreshTokenTTL = l8;
        this.scope = str8;
        this.sessionTransferKey = str9;
        this.swid = str10;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }
}
