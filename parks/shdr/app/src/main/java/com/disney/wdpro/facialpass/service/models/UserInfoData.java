package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/UserInfoData;", "Ljava/io/Serializable;", "birthday", "", "ageGroup", "documentType", FacialPassConstants.KEY_REQUEST_GUEST_REFERENCE_CODE, FacialPassConstants.KEY_REQUEST_PROFILE, "Lcom/disney/wdpro/facialpass/service/models/ProfileData;", "enabledHukou", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facialpass/service/models/ProfileData;Z)V", "getBirthday", "()Ljava/lang/String;", "getAgeGroup", "getDocumentType", "getGuestReference", "getProfile", "()Lcom/disney/wdpro/facialpass/service/models/ProfileData;", "getEnabledHukou", "()Z", "setEnabledHukou", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserInfoData implements Serializable {
    private final String ageGroup;
    private final String birthday;
    private final String documentType;
    private boolean enabledHukou;
    private final String guestReference;
    private final ProfileData profile;

    public UserInfoData(String str, String str2, String str3, String str4, ProfileData profileData, boolean z) {
        this.birthday = str;
        this.ageGroup = str2;
        this.documentType = str3;
        this.guestReference = str4;
        this.profile = profileData;
        this.enabledHukou = z;
    }

    public static /* synthetic */ UserInfoData copy$default(UserInfoData userInfoData, String str, String str2, String str3, String str4, ProfileData profileData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userInfoData.birthday;
        }
        if ((i & 2) != 0) {
            str2 = userInfoData.ageGroup;
        }
        if ((i & 4) != 0) {
            str3 = userInfoData.documentType;
        }
        if ((i & 8) != 0) {
            str4 = userInfoData.guestReference;
        }
        if ((i & 16) != 0) {
            profileData = userInfoData.profile;
        }
        if ((i & 32) != 0) {
            z = userInfoData.enabledHukou;
        }
        ProfileData profileData2 = profileData;
        boolean z2 = z;
        return userInfoData.copy(str, str2, str3, str4, profileData2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDocumentType() {
        return this.documentType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestReference() {
        return this.guestReference;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ProfileData getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnabledHukou() {
        return this.enabledHukou;
    }

    public final UserInfoData copy(String birthday, String ageGroup, String documentType, String guestReference, ProfileData profile, boolean enabledHukou) {
        return new UserInfoData(birthday, ageGroup, documentType, guestReference, profile, enabledHukou);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfoData)) {
            return false;
        }
        UserInfoData userInfoData = (UserInfoData) other;
        return Intrinsics.areEqual(this.birthday, userInfoData.birthday) && Intrinsics.areEqual(this.ageGroup, userInfoData.ageGroup) && Intrinsics.areEqual(this.documentType, userInfoData.documentType) && Intrinsics.areEqual(this.guestReference, userInfoData.guestReference) && Intrinsics.areEqual(this.profile, userInfoData.profile) && this.enabledHukou == userInfoData.enabledHukou;
    }

    public final String getAgeGroup() {
        return this.ageGroup;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getDocumentType() {
        return this.documentType;
    }

    public final boolean getEnabledHukou() {
        return this.enabledHukou;
    }

    public final String getGuestReference() {
        return this.guestReference;
    }

    public final ProfileData getProfile() {
        return this.profile;
    }

    public int hashCode() {
        String str = this.birthday;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ageGroup;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.documentType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guestReference;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ProfileData profileData = this.profile;
        return ((iHashCode4 + (profileData != null ? profileData.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabledHukou);
    }

    public final void setEnabledHukou(boolean z) {
        this.enabledHukou = z;
    }

    public String toString() {
        return "UserInfoData(birthday=" + this.birthday + ", ageGroup=" + this.ageGroup + ", documentType=" + this.documentType + ", guestReference=" + this.guestReference + ", profile=" + this.profile + ", enabledHukou=" + this.enabledHukou + ")";
    }
}
