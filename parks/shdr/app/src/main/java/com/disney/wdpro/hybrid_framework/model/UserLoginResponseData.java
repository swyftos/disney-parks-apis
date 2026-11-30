package com.disney.wdpro.hybrid_framework.model;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/UserLoginResponseData;", "", JThirdPlatFormInterface.KEY_TOKEN, "Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;", FacialPassConstants.KEY_REQUEST_PROFILE, "Lcom/disney/wdpro/hybrid_framework/model/UserProfileData;", "<init>", "(Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;Lcom/disney/wdpro/hybrid_framework/model/UserProfileData;)V", "getToken", "()Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;", HybridActionConstants.ACTION_SET_TOKEN, "(Lcom/disney/wdpro/hybrid_framework/model/UserLoginToken;)V", "getProfile", "()Lcom/disney/wdpro/hybrid_framework/model/UserProfileData;", "setProfile", "(Lcom/disney/wdpro/hybrid_framework/model/UserProfileData;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserLoginResponseData {
    private UserProfileData profile;
    private UserLoginToken token;

    /* JADX WARN: Multi-variable type inference failed */
    public UserLoginResponseData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public UserLoginResponseData(UserLoginToken userLoginToken, UserProfileData userProfileData) {
        this.token = userLoginToken;
        this.profile = userProfileData;
    }

    public /* synthetic */ UserLoginResponseData(UserLoginToken userLoginToken, UserProfileData userProfileData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : userLoginToken, (i & 2) != 0 ? null : userProfileData);
    }

    public static /* synthetic */ UserLoginResponseData copy$default(UserLoginResponseData userLoginResponseData, UserLoginToken userLoginToken, UserProfileData userProfileData, int i, Object obj) {
        if ((i & 1) != 0) {
            userLoginToken = userLoginResponseData.token;
        }
        if ((i & 2) != 0) {
            userProfileData = userLoginResponseData.profile;
        }
        return userLoginResponseData.copy(userLoginToken, userProfileData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserLoginToken getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserProfileData getProfile() {
        return this.profile;
    }

    public final UserLoginResponseData copy(UserLoginToken token, UserProfileData profile) {
        return new UserLoginResponseData(token, profile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserLoginResponseData)) {
            return false;
        }
        UserLoginResponseData userLoginResponseData = (UserLoginResponseData) other;
        return Intrinsics.areEqual(this.token, userLoginResponseData.token) && Intrinsics.areEqual(this.profile, userLoginResponseData.profile);
    }

    public final UserProfileData getProfile() {
        return this.profile;
    }

    public final UserLoginToken getToken() {
        return this.token;
    }

    public int hashCode() {
        UserLoginToken userLoginToken = this.token;
        int iHashCode = (userLoginToken == null ? 0 : userLoginToken.hashCode()) * 31;
        UserProfileData userProfileData = this.profile;
        return iHashCode + (userProfileData != null ? userProfileData.hashCode() : 0);
    }

    public final void setProfile(UserProfileData userProfileData) {
        this.profile = userProfileData;
    }

    public final void setToken(UserLoginToken userLoginToken) {
        this.token = userLoginToken;
    }

    public String toString() {
        return "UserLoginResponseData(token=" + this.token + ", profile=" + this.profile + ")";
    }
}
