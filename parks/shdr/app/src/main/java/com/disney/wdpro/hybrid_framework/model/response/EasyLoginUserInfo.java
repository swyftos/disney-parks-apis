package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.profile_ui.model.LoginSIMAuthResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/EasyLoginUserInfo;", "", "isMember", "", "countrySet", "dateOfBirthSet", "swid", "", "couponData", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCountrySet", "getDateOfBirthSet", "getSwid", "()Ljava/lang/String;", "getCouponData", "()Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth$CouponData;)Lcom/disney/wdpro/hybrid_framework/model/response/EasyLoginUserInfo;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EasyLoginUserInfo {
    private final Boolean countrySet;
    private final LoginSIMAuthResponse.LoginSIMAuth.CouponData couponData;
    private final Boolean dateOfBirthSet;
    private final Boolean isMember;
    private final String swid;

    public EasyLoginUserInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public EasyLoginUserInfo(Boolean bool, Boolean bool2, Boolean bool3, String str, LoginSIMAuthResponse.LoginSIMAuth.CouponData couponData) {
        this.isMember = bool;
        this.countrySet = bool2;
        this.dateOfBirthSet = bool3;
        this.swid = str;
        this.couponData = couponData;
    }

    public /* synthetic */ EasyLoginUserInfo(Boolean bool, Boolean bool2, Boolean bool3, String str, LoginSIMAuthResponse.LoginSIMAuth.CouponData couponData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : couponData);
    }

    public static /* synthetic */ EasyLoginUserInfo copy$default(EasyLoginUserInfo easyLoginUserInfo, Boolean bool, Boolean bool2, Boolean bool3, String str, LoginSIMAuthResponse.LoginSIMAuth.CouponData couponData, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = easyLoginUserInfo.isMember;
        }
        if ((i & 2) != 0) {
            bool2 = easyLoginUserInfo.countrySet;
        }
        if ((i & 4) != 0) {
            bool3 = easyLoginUserInfo.dateOfBirthSet;
        }
        if ((i & 8) != 0) {
            str = easyLoginUserInfo.swid;
        }
        if ((i & 16) != 0) {
            couponData = easyLoginUserInfo.couponData;
        }
        LoginSIMAuthResponse.LoginSIMAuth.CouponData couponData2 = couponData;
        Boolean bool4 = bool3;
        return easyLoginUserInfo.copy(bool, bool2, bool4, str, couponData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsMember() {
        return this.isMember;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getCountrySet() {
        return this.countrySet;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getDateOfBirthSet() {
        return this.dateOfBirthSet;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LoginSIMAuthResponse.LoginSIMAuth.CouponData getCouponData() {
        return this.couponData;
    }

    public final EasyLoginUserInfo copy(Boolean isMember, Boolean countrySet, Boolean dateOfBirthSet, String swid, LoginSIMAuthResponse.LoginSIMAuth.CouponData couponData) {
        return new EasyLoginUserInfo(isMember, countrySet, dateOfBirthSet, swid, couponData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EasyLoginUserInfo)) {
            return false;
        }
        EasyLoginUserInfo easyLoginUserInfo = (EasyLoginUserInfo) other;
        return Intrinsics.areEqual(this.isMember, easyLoginUserInfo.isMember) && Intrinsics.areEqual(this.countrySet, easyLoginUserInfo.countrySet) && Intrinsics.areEqual(this.dateOfBirthSet, easyLoginUserInfo.dateOfBirthSet) && Intrinsics.areEqual(this.swid, easyLoginUserInfo.swid) && Intrinsics.areEqual(this.couponData, easyLoginUserInfo.couponData);
    }

    public final Boolean getCountrySet() {
        return this.countrySet;
    }

    public final LoginSIMAuthResponse.LoginSIMAuth.CouponData getCouponData() {
        return this.couponData;
    }

    public final Boolean getDateOfBirthSet() {
        return this.dateOfBirthSet;
    }

    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        Boolean bool = this.isMember;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.countrySet;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.dateOfBirthSet;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.swid;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        LoginSIMAuthResponse.LoginSIMAuth.CouponData couponData = this.couponData;
        return iHashCode4 + (couponData != null ? couponData.hashCode() : 0);
    }

    public final Boolean isMember() {
        return this.isMember;
    }

    public String toString() {
        return "EasyLoginUserInfo(isMember=" + this.isMember + ", countrySet=" + this.countrySet + ", dateOfBirthSet=" + this.dateOfBirthSet + ", swid=" + this.swid + ", couponData=" + this.couponData + ")";
    }
}
