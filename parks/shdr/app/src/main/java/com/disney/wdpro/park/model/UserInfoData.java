package com.disney.wdpro.park.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/model/UserInfoData;", "", FacialPassConstants.KEY_REQUEST_PROFILE, "Lcom/disney/wdpro/park/model/Profile;", "<init>", "(Lcom/disney/wdpro/park/model/Profile;)V", "getProfile", "()Lcom/disney/wdpro/park/model/Profile;", "setProfile", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserInfoData {
    private Profile profile;

    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public UserInfoData(Profile profile) {
        this.profile = profile;
    }

    public /* synthetic */ UserInfoData(Profile profile, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : profile);
    }

    public static /* synthetic */ UserInfoData copy$default(UserInfoData userInfoData, Profile profile, int i, Object obj) {
        if ((i & 1) != 0) {
            profile = userInfoData.profile;
        }
        return userInfoData.copy(profile);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    public final UserInfoData copy(Profile profile) {
        return new UserInfoData(profile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserInfoData) && Intrinsics.areEqual(this.profile, ((UserInfoData) other).profile);
    }

    public final Profile getProfile() {
        return this.profile;
    }

    public int hashCode() {
        Profile profile = this.profile;
        if (profile == null) {
            return 0;
        }
        return profile.hashCode();
    }

    public final void setProfile(Profile profile) {
        this.profile = profile;
    }

    public String toString() {
        return "UserInfoData(profile=" + this.profile + ")";
    }
}
