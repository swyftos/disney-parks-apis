package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\\\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/id/android/model/OPTokenProfile;", C4Constants.LogDomain.DEFAULT, "sub", C4Constants.LogDomain.DEFAULT, "aud", C4Constants.LogDomain.DEFAULT, "iss", UXProxyConstants.DeviceCapabilities.PLATFORM_EXPERIENCE_KEY, C4Constants.LogDomain.DEFAULT, "iat", "sid", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getSub", "()Ljava/lang/String;", "getAud", "()Ljava/util/List;", "getIss", "getExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIat", "getSid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/id/android/model/OPTokenProfile;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OPTokenProfile {
    public static final int $stable = 8;

    @SerializedName("aud")
    @Nullable
    private final List<String> aud;

    @SerializedName(UXProxyConstants.DeviceCapabilities.PLATFORM_EXPERIENCE_KEY)
    @Nullable
    private final Long exp;

    @SerializedName("iat")
    @Nullable
    private final Long iat;

    @SerializedName("iss")
    @Nullable
    private final String iss;

    @SerializedName("sid")
    @Nullable
    private final String sid;

    @SerializedName("sub")
    @Nullable
    private final String sub;

    public OPTokenProfile(@Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable Long l, @Nullable Long l2, @Nullable String str3) {
        this.sub = str;
        this.aud = list;
        this.iss = str2;
        this.exp = l;
        this.iat = l2;
        this.sid = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OPTokenProfile copy$default(OPTokenProfile oPTokenProfile, String str, List list, String str2, Long l, Long l2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oPTokenProfile.sub;
        }
        if ((i & 2) != 0) {
            list = oPTokenProfile.aud;
        }
        if ((i & 4) != 0) {
            str2 = oPTokenProfile.iss;
        }
        if ((i & 8) != 0) {
            l = oPTokenProfile.exp;
        }
        if ((i & 16) != 0) {
            l2 = oPTokenProfile.iat;
        }
        if ((i & 32) != 0) {
            str3 = oPTokenProfile.sid;
        }
        Long l3 = l2;
        String str4 = str3;
        return oPTokenProfile.copy(str, list, str2, l, l3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    @Nullable
    public final List<String> component2() {
        return this.aud;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIss() {
        return this.iss;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getExp() {
        return this.exp;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getIat() {
        return this.iat;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSid() {
        return this.sid;
    }

    @NotNull
    public final OPTokenProfile copy(@Nullable String sub, @Nullable List<String> aud, @Nullable String iss, @Nullable Long exp, @Nullable Long iat, @Nullable String sid) {
        return new OPTokenProfile(sub, aud, iss, exp, iat, sid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OPTokenProfile)) {
            return false;
        }
        OPTokenProfile oPTokenProfile = (OPTokenProfile) other;
        return Intrinsics.areEqual(this.sub, oPTokenProfile.sub) && Intrinsics.areEqual(this.aud, oPTokenProfile.aud) && Intrinsics.areEqual(this.iss, oPTokenProfile.iss) && Intrinsics.areEqual(this.exp, oPTokenProfile.exp) && Intrinsics.areEqual(this.iat, oPTokenProfile.iat) && Intrinsics.areEqual(this.sid, oPTokenProfile.sid);
    }

    @Nullable
    public final List<String> getAud() {
        return this.aud;
    }

    @Nullable
    public final Long getExp() {
        return this.exp;
    }

    @Nullable
    public final Long getIat() {
        return this.iat;
    }

    @Nullable
    public final String getIss() {
        return this.iss;
    }

    @Nullable
    public final String getSid() {
        return this.sid;
    }

    @Nullable
    public final String getSub() {
        return this.sub;
    }

    public int hashCode() {
        String str = this.sub;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.aud;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.iss;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.exp;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.iat;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.sid;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OPTokenProfile(sub=" + this.sub + ", aud=" + this.aud + ", iss=" + this.iss + ", exp=" + this.exp + ", iat=" + this.iat + ", sid=" + this.sid + ")";
    }
}
