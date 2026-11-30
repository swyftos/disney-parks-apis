package com.disney.wdpro.profile_ui.identity.v5.mappers;

import com.disney.wdpro.service.business.APIConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\t\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jà\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b(\u0010$R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b)\u0010$R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018¨\u0006C"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/v5/mappers/AccessTokenData;", "", "swid", "", "scope", "", "subt", "iid", "authMethods", "issuer", "clientId", "sessionId", "audience", "authContext", "notValidBefore", "", "authTime", "authType", "expirationTime", "issuedAt", "jwtId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "getScope", "()Ljava/util/List;", "getSubt", "getIid", "getAuthMethods", "getIssuer", "getClientId", "getSessionId", "getAudience", "getAuthContext", "getNotValidBefore", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAuthTime", "getAuthType", "getExpirationTime", "getIssuedAt", "getJwtId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/v5/mappers/AccessTokenData;", "equals", "", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AccessTokenData {

    @SerializedName("aud")
    private final String audience;

    @SerializedName("acr")
    private final List<String> authContext;

    @SerializedName("amr")
    private final List<String> authMethods;

    @SerializedName("auth_time")
    private final Long authTime;

    @SerializedName("cat")
    private final String authType;

    @SerializedName(APIConstants.UrlParams.CLIENT_ID)
    private final String clientId;

    @SerializedName("exp")
    private final Long expirationTime;

    @SerializedName("iid")
    private final String iid;

    @SerializedName("iat")
    private final Long issuedAt;

    @SerializedName("iss")
    private final String issuer;

    @SerializedName("jti")
    private final String jwtId;

    @SerializedName("nbf")
    private final Long notValidBefore;

    @SerializedName("scp")
    private final List<String> scope;

    @SerializedName("sid")
    private final String sessionId;

    @SerializedName("subt")
    private final String subt;

    @SerializedName("sub")
    private final String swid;

    public AccessTokenData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    public final List<String> component10() {
        return this.authContext;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getNotValidBefore() {
        return this.notValidBefore;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getAuthTime() {
        return this.authTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAuthType() {
        return this.authType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getExpirationTime() {
        return this.expirationTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getIssuedAt() {
        return this.issuedAt;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getJwtId() {
        return this.jwtId;
    }

    public final List<String> component2() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubt() {
        return this.subt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIid() {
        return this.iid;
    }

    public final List<String> component5() {
        return this.authMethods;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAudience() {
        return this.audience;
    }

    public final AccessTokenData copy(String swid, List<String> scope, String subt, String iid, List<String> authMethods, String issuer, String clientId, String sessionId, String audience, List<String> authContext, Long notValidBefore, Long authTime, String authType, Long expirationTime, Long issuedAt, String jwtId) {
        return new AccessTokenData(swid, scope, subt, iid, authMethods, issuer, clientId, sessionId, audience, authContext, notValidBefore, authTime, authType, expirationTime, issuedAt, jwtId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessTokenData)) {
            return false;
        }
        AccessTokenData accessTokenData = (AccessTokenData) other;
        return Intrinsics.areEqual(this.swid, accessTokenData.swid) && Intrinsics.areEqual(this.scope, accessTokenData.scope) && Intrinsics.areEqual(this.subt, accessTokenData.subt) && Intrinsics.areEqual(this.iid, accessTokenData.iid) && Intrinsics.areEqual(this.authMethods, accessTokenData.authMethods) && Intrinsics.areEqual(this.issuer, accessTokenData.issuer) && Intrinsics.areEqual(this.clientId, accessTokenData.clientId) && Intrinsics.areEqual(this.sessionId, accessTokenData.sessionId) && Intrinsics.areEqual(this.audience, accessTokenData.audience) && Intrinsics.areEqual(this.authContext, accessTokenData.authContext) && Intrinsics.areEqual(this.notValidBefore, accessTokenData.notValidBefore) && Intrinsics.areEqual(this.authTime, accessTokenData.authTime) && Intrinsics.areEqual(this.authType, accessTokenData.authType) && Intrinsics.areEqual(this.expirationTime, accessTokenData.expirationTime) && Intrinsics.areEqual(this.issuedAt, accessTokenData.issuedAt) && Intrinsics.areEqual(this.jwtId, accessTokenData.jwtId);
    }

    public final String getAudience() {
        return this.audience;
    }

    public final List<String> getAuthContext() {
        return this.authContext;
    }

    public final List<String> getAuthMethods() {
        return this.authMethods;
    }

    public final Long getAuthTime() {
        return this.authTime;
    }

    public final String getAuthType() {
        return this.authType;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final Long getExpirationTime() {
        return this.expirationTime;
    }

    public final String getIid() {
        return this.iid;
    }

    public final Long getIssuedAt() {
        return this.issuedAt;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getJwtId() {
        return this.jwtId;
    }

    public final Long getNotValidBefore() {
        return this.notValidBefore;
    }

    public final List<String> getScope() {
        return this.scope;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSubt() {
        return this.subt;
    }

    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        String str = this.swid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.scope;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.subt;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iid;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.authMethods;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.issuer;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clientId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sessionId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.audience;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list3 = this.authContext;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Long l = this.notValidBefore;
        int iHashCode11 = (iHashCode10 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.authTime;
        int iHashCode12 = (iHashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str8 = this.authType;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l3 = this.expirationTime;
        int iHashCode14 = (iHashCode13 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.issuedAt;
        int iHashCode15 = (iHashCode14 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str9 = this.jwtId;
        return iHashCode15 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "AccessTokenData(swid=" + this.swid + ", scope=" + this.scope + ", subt=" + this.subt + ", iid=" + this.iid + ", authMethods=" + this.authMethods + ", issuer=" + this.issuer + ", clientId=" + this.clientId + ", sessionId=" + this.sessionId + ", audience=" + this.audience + ", authContext=" + this.authContext + ", notValidBefore=" + this.notValidBefore + ", authTime=" + this.authTime + ", authType=" + this.authType + ", expirationTime=" + this.expirationTime + ", issuedAt=" + this.issuedAt + ", jwtId=" + this.jwtId + ")";
    }

    public AccessTokenData(String str, List<String> list, String str2, String str3, List<String> list2, String str4, String str5, String str6, String str7, List<String> list3, Long l, Long l2, String str8, Long l3, Long l4, String str9) {
        this.swid = str;
        this.scope = list;
        this.subt = str2;
        this.iid = str3;
        this.authMethods = list2;
        this.issuer = str4;
        this.clientId = str5;
        this.sessionId = str6;
        this.audience = str7;
        this.authContext = list3;
        this.notValidBefore = l;
        this.authTime = l2;
        this.authType = str8;
        this.expirationTime = l3;
        this.issuedAt = l4;
        this.jwtId = str9;
    }

    public /* synthetic */ AccessTokenData(String str, List list, String str2, String str3, List list2, String str4, String str5, String str6, String str7, List list3, Long l, Long l2, String str8, Long l3, Long l4, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : list3, (i & 1024) != 0 ? null : l, (i & 2048) != 0 ? null : l2, (i & 4096) != 0 ? null : str8, (i & 8192) != 0 ? null : l3, (i & 16384) != 0 ? null : l4, (i & 32768) != 0 ? null : str9);
    }
}
