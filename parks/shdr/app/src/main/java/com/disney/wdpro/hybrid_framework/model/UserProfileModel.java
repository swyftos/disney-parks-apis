package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b8\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010<\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\t\u0010=\u001a\u00020\fHÆ\u0003J\u0096\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\bHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b\u000e\u0010+\"\u0004\b,\u0010-R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010&\"\u0004\b1\u0010(¨\u0006D"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/UserProfileModel;", "", "email", "", "mobile", "mobileAreaNum", "mobileCountryISO2", "refreshTtl", "", HybridWebViewActivity.SP_TTL, "loginType", "registerCoupon", "", "dateOfBirth", "isMember", "personalizedRecoOptIn", "isSaveUserInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)V", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "getMobile", "setMobile", "getMobileAreaNum", "setMobileAreaNum", "getMobileCountryISO2", "setMobileCountryISO2", "getRefreshTtl", "()I", "setRefreshTtl", "(I)V", "getTtl", "setTtl", "getLoginType", "setLoginType", "getRegisterCoupon", "()Z", "setRegisterCoupon", "(Z)V", "getDateOfBirth", "setDateOfBirth", "()Ljava/lang/Boolean;", "setMember", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getPersonalizedRecoOptIn", "setPersonalizedRecoOptIn", "setSaveUserInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)Lcom/disney/wdpro/hybrid_framework/model/UserProfileModel;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserProfileModel {
    private String dateOfBirth;
    private String email;
    private Boolean isMember;
    private boolean isSaveUserInfo;
    private String loginType;
    private String mobile;
    private String mobileAreaNum;
    private String mobileCountryISO2;
    private Boolean personalizedRecoOptIn;
    private int refreshTtl;
    private boolean registerCoupon;
    private int ttl;

    public UserProfileModel(String str, String str2, String str3, String str4, int i, int i2, String str5, boolean z, String str6, Boolean bool, Boolean bool2, boolean z2) {
        this.email = str;
        this.mobile = str2;
        this.mobileAreaNum = str3;
        this.mobileCountryISO2 = str4;
        this.refreshTtl = i;
        this.ttl = i2;
        this.loginType = str5;
        this.registerCoupon = z;
        this.dateOfBirth = str6;
        this.isMember = bool;
        this.personalizedRecoOptIn = bool2;
        this.isSaveUserInfo = z2;
    }

    public /* synthetic */ UserProfileModel(String str, String str2, String str3, String str4, int i, int i2, String str5, boolean z, String str6, Boolean bool, Boolean bool2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, i, i2, (i3 & 64) != 0 ? null : str5, z, (i3 & 256) != 0 ? null : str6, (i3 & 512) != 0 ? null : bool, (i3 & 1024) != 0 ? null : bool2, z2);
    }

    public static /* synthetic */ UserProfileModel copy$default(UserProfileModel userProfileModel, String str, String str2, String str3, String str4, int i, int i2, String str5, boolean z, String str6, Boolean bool, Boolean bool2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = userProfileModel.email;
        }
        if ((i3 & 2) != 0) {
            str2 = userProfileModel.mobile;
        }
        if ((i3 & 4) != 0) {
            str3 = userProfileModel.mobileAreaNum;
        }
        if ((i3 & 8) != 0) {
            str4 = userProfileModel.mobileCountryISO2;
        }
        if ((i3 & 16) != 0) {
            i = userProfileModel.refreshTtl;
        }
        if ((i3 & 32) != 0) {
            i2 = userProfileModel.ttl;
        }
        if ((i3 & 64) != 0) {
            str5 = userProfileModel.loginType;
        }
        if ((i3 & 128) != 0) {
            z = userProfileModel.registerCoupon;
        }
        if ((i3 & 256) != 0) {
            str6 = userProfileModel.dateOfBirth;
        }
        if ((i3 & 512) != 0) {
            bool = userProfileModel.isMember;
        }
        if ((i3 & 1024) != 0) {
            bool2 = userProfileModel.personalizedRecoOptIn;
        }
        if ((i3 & 2048) != 0) {
            z2 = userProfileModel.isSaveUserInfo;
        }
        Boolean bool3 = bool2;
        boolean z3 = z2;
        String str7 = str6;
        Boolean bool4 = bool;
        String str8 = str5;
        boolean z4 = z;
        int i4 = i;
        int i5 = i2;
        return userProfileModel.copy(str, str2, str3, str4, i4, i5, str8, z4, str7, bool4, bool3, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsMember() {
        return this.isMember;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getPersonalizedRecoOptIn() {
        return this.personalizedRecoOptIn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsSaveUserInfo() {
        return this.isSaveUserInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMobileAreaNum() {
        return this.mobileAreaNum;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMobileCountryISO2() {
        return this.mobileCountryISO2;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRefreshTtl() {
        return this.refreshTtl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTtl() {
        return this.ttl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLoginType() {
        return this.loginType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getRegisterCoupon() {
        return this.registerCoupon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final UserProfileModel copy(String email, String mobile, String mobileAreaNum, String mobileCountryISO2, int refreshTtl, int ttl, String loginType, boolean registerCoupon, String dateOfBirth, Boolean isMember, Boolean personalizedRecoOptIn, boolean isSaveUserInfo) {
        return new UserProfileModel(email, mobile, mobileAreaNum, mobileCountryISO2, refreshTtl, ttl, loginType, registerCoupon, dateOfBirth, isMember, personalizedRecoOptIn, isSaveUserInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfileModel)) {
            return false;
        }
        UserProfileModel userProfileModel = (UserProfileModel) other;
        return Intrinsics.areEqual(this.email, userProfileModel.email) && Intrinsics.areEqual(this.mobile, userProfileModel.mobile) && Intrinsics.areEqual(this.mobileAreaNum, userProfileModel.mobileAreaNum) && Intrinsics.areEqual(this.mobileCountryISO2, userProfileModel.mobileCountryISO2) && this.refreshTtl == userProfileModel.refreshTtl && this.ttl == userProfileModel.ttl && Intrinsics.areEqual(this.loginType, userProfileModel.loginType) && this.registerCoupon == userProfileModel.registerCoupon && Intrinsics.areEqual(this.dateOfBirth, userProfileModel.dateOfBirth) && Intrinsics.areEqual(this.isMember, userProfileModel.isMember) && Intrinsics.areEqual(this.personalizedRecoOptIn, userProfileModel.personalizedRecoOptIn) && this.isSaveUserInfo == userProfileModel.isSaveUserInfo;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getLoginType() {
        return this.loginType;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getMobileAreaNum() {
        return this.mobileAreaNum;
    }

    public final String getMobileCountryISO2() {
        return this.mobileCountryISO2;
    }

    public final Boolean getPersonalizedRecoOptIn() {
        return this.personalizedRecoOptIn;
    }

    public final int getRefreshTtl() {
        return this.refreshTtl;
    }

    public final boolean getRegisterCoupon() {
        return this.registerCoupon;
    }

    public final int getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mobile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobileAreaNum;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobileCountryISO2;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.refreshTtl)) * 31) + Integer.hashCode(this.ttl)) * 31;
        String str5 = this.loginType;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.registerCoupon)) * 31;
        String str6 = this.dateOfBirth;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isMember;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.personalizedRecoOptIn;
        return ((iHashCode7 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSaveUserInfo);
    }

    public final Boolean isMember() {
        return this.isMember;
    }

    public final boolean isSaveUserInfo() {
        return this.isSaveUserInfo;
    }

    public final void setDateOfBirth(String str) {
        this.dateOfBirth = str;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setLoginType(String str) {
        this.loginType = str;
    }

    public final void setMember(Boolean bool) {
        this.isMember = bool;
    }

    public final void setMobile(String str) {
        this.mobile = str;
    }

    public final void setMobileAreaNum(String str) {
        this.mobileAreaNum = str;
    }

    public final void setMobileCountryISO2(String str) {
        this.mobileCountryISO2 = str;
    }

    public final void setPersonalizedRecoOptIn(Boolean bool) {
        this.personalizedRecoOptIn = bool;
    }

    public final void setRefreshTtl(int i) {
        this.refreshTtl = i;
    }

    public final void setRegisterCoupon(boolean z) {
        this.registerCoupon = z;
    }

    public final void setSaveUserInfo(boolean z) {
        this.isSaveUserInfo = z;
    }

    public final void setTtl(int i) {
        this.ttl = i;
    }

    public String toString() {
        return "UserProfileModel(email=" + this.email + ", mobile=" + this.mobile + ", mobileAreaNum=" + this.mobileAreaNum + ", mobileCountryISO2=" + this.mobileCountryISO2 + ", refreshTtl=" + this.refreshTtl + ", ttl=" + this.ttl + ", loginType=" + this.loginType + ", registerCoupon=" + this.registerCoupon + ", dateOfBirth=" + this.dateOfBirth + ", isMember=" + this.isMember + ", personalizedRecoOptIn=" + this.personalizedRecoOptIn + ", isSaveUserInfo=" + this.isSaveUserInfo + ")";
    }
}
