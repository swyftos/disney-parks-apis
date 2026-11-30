package com.disney.wdpro.hybrid_framework.model.zootopia;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/zootopia/GetZootopiaInfoResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "Ljava/io/Serializable;", "userId", "", "isLoggedIn", "", "zid", "guestToken", "dateOfBirth", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "()Z", "setLoggedIn", "(Z)V", "getZid", "setZid", "getGuestToken", "setGuestToken", "getDateOfBirth", "setDateOfBirth", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GetZootopiaInfoResponse extends HybridResponse implements Serializable {
    private String dateOfBirth;
    private String guestToken;
    private boolean isLoggedIn;
    private String userId;
    private String zid;

    public GetZootopiaInfoResponse() {
        this(null, false, null, null, null, 31, null);
    }

    public GetZootopiaInfoResponse(String str, boolean z, String str2, String str3, String str4) {
        this.userId = str;
        this.isLoggedIn = z;
        this.zid = str2;
        this.guestToken = str3;
        this.dateOfBirth = str4;
    }

    public /* synthetic */ GetZootopiaInfoResponse(String str, boolean z, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4);
    }

    public static /* synthetic */ GetZootopiaInfoResponse copy$default(GetZootopiaInfoResponse getZootopiaInfoResponse, String str, boolean z, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getZootopiaInfoResponse.userId;
        }
        if ((i & 2) != 0) {
            z = getZootopiaInfoResponse.isLoggedIn;
        }
        if ((i & 4) != 0) {
            str2 = getZootopiaInfoResponse.zid;
        }
        if ((i & 8) != 0) {
            str3 = getZootopiaInfoResponse.guestToken;
        }
        if ((i & 16) != 0) {
            str4 = getZootopiaInfoResponse.dateOfBirth;
        }
        String str5 = str4;
        String str6 = str2;
        return getZootopiaInfoResponse.copy(str, z, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getZid() {
        return this.zid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestToken() {
        return this.guestToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final GetZootopiaInfoResponse copy(String userId, boolean isLoggedIn, String zid, String guestToken, String dateOfBirth) {
        return new GetZootopiaInfoResponse(userId, isLoggedIn, zid, guestToken, dateOfBirth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetZootopiaInfoResponse)) {
            return false;
        }
        GetZootopiaInfoResponse getZootopiaInfoResponse = (GetZootopiaInfoResponse) other;
        return Intrinsics.areEqual(this.userId, getZootopiaInfoResponse.userId) && this.isLoggedIn == getZootopiaInfoResponse.isLoggedIn && Intrinsics.areEqual(this.zid, getZootopiaInfoResponse.zid) && Intrinsics.areEqual(this.guestToken, getZootopiaInfoResponse.guestToken) && Intrinsics.areEqual(this.dateOfBirth, getZootopiaInfoResponse.dateOfBirth);
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getGuestToken() {
        return this.guestToken;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getZid() {
        return this.zid;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isLoggedIn)) * 31;
        String str2 = this.zid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guestToken;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dateOfBirth;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isLoggedIn() {
        return this.isLoggedIn;
    }

    public final void setDateOfBirth(String str) {
        this.dateOfBirth = str;
    }

    public final void setGuestToken(String str) {
        this.guestToken = str;
    }

    public final void setLoggedIn(boolean z) {
        this.isLoggedIn = z;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setZid(String str) {
        this.zid = str;
    }

    public String toString() {
        return "GetZootopiaInfoResponse(userId=" + this.userId + ", isLoggedIn=" + this.isLoggedIn + ", zid=" + this.zid + ", guestToken=" + this.guestToken + ", dateOfBirth=" + this.dateOfBirth + ")";
    }
}
