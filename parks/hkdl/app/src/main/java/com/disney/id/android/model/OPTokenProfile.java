package com.disney.id.android.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/id/android/model/OPTokenProfile;", "", "sub", "", "aud", "iss", "exp", "", "iat", "sid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getSub", "()Ljava/lang/String;", "getAud", "getIss", "getExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIat", "getSid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/id/android/model/OPTokenProfile;", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OPTokenProfile {
    public static final int $stable = 0;

    @SerializedName("aud")
    private final String aud;

    @SerializedName("exp")
    private final Long exp;

    @SerializedName("iat")
    private final Long iat;

    @SerializedName("iss")
    private final String iss;

    @SerializedName("sid")
    private final String sid;

    @SerializedName("sub")
    private final String sub;

    public OPTokenProfile(String str, String str2, String str3, Long l, Long l2, String str4) {
        this.sub = str;
        this.aud = str2;
        this.iss = str3;
        this.exp = l;
        this.iat = l2;
        this.sid = str4;
    }

    public static /* synthetic */ OPTokenProfile copy$default(OPTokenProfile oPTokenProfile, String str, String str2, String str3, Long l, Long l2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oPTokenProfile.sub;
        }
        if ((i & 2) != 0) {
            str2 = oPTokenProfile.aud;
        }
        if ((i & 4) != 0) {
            str3 = oPTokenProfile.iss;
        }
        if ((i & 8) != 0) {
            l = oPTokenProfile.exp;
        }
        if ((i & 16) != 0) {
            l2 = oPTokenProfile.iat;
        }
        if ((i & 32) != 0) {
            str4 = oPTokenProfile.sid;
        }
        Long l3 = l2;
        String str5 = str4;
        return oPTokenProfile.copy(str, str2, str3, l, l3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAud() {
        return this.aud;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIss() {
        return this.iss;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getExp() {
        return this.exp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getIat() {
        return this.iat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSid() {
        return this.sid;
    }

    public final OPTokenProfile copy(String sub, String aud, String iss, Long exp, Long iat, String sid) {
        return new OPTokenProfile(sub, aud, iss, exp, iat, sid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OPTokenProfile)) {
            return false;
        }
        OPTokenProfile oPTokenProfile = (OPTokenProfile) other;
        return Intrinsics.areEqual(this.sub, oPTokenProfile.sub) && Intrinsics.areEqual(this.aud, oPTokenProfile.aud) && Intrinsics.areEqual(this.iss, oPTokenProfile.iss) && Intrinsics.areEqual(this.exp, oPTokenProfile.exp) && Intrinsics.areEqual(this.iat, oPTokenProfile.iat) && Intrinsics.areEqual(this.sid, oPTokenProfile.sid);
    }

    public final String getAud() {
        return this.aud;
    }

    public final Long getExp() {
        return this.exp;
    }

    public final Long getIat() {
        return this.iat;
    }

    public final String getIss() {
        return this.iss;
    }

    public final String getSid() {
        return this.sid;
    }

    public final String getSub() {
        return this.sub;
    }

    public int hashCode() {
        String str = this.sub;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aud;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iss;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.exp;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.iat;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.sid;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "OPTokenProfile(sub=" + this.sub + ", aud=" + this.aud + ", iss=" + this.iss + ", exp=" + this.exp + ", iat=" + this.iat + ", sid=" + this.sid + ")";
    }
}
