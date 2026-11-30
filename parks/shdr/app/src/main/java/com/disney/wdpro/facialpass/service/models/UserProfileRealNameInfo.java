package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.core.data.SFDbParams;
import com.sensorsdata.sf.ui.view.UIProperty;
import com.unionpay.tsmservice.mini.data.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J+\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/UserProfileRealNameInfo;", "", SFDbParams.SFDiagnosticInfo.INFO, "Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameInfo;", "message", "", Constant.KEY_RESULT_CODE, "", "<init>", "(Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameInfo;Ljava/lang/String;I)V", "getInfo", "()Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameInfo;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getResultCode", "()I", "setResultCode", "(I)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserProfileRealNameInfo {
    private final UserProfileWithoutRealNameInfo info;
    private String message;
    private int resultCode;

    public UserProfileRealNameInfo(UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo, String str, int i) {
        this.info = userProfileWithoutRealNameInfo;
        this.message = str;
        this.resultCode = i;
    }

    public /* synthetic */ UserProfileRealNameInfo(UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(userProfileWithoutRealNameInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ UserProfileRealNameInfo copy$default(UserProfileRealNameInfo userProfileRealNameInfo, UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            userProfileWithoutRealNameInfo = userProfileRealNameInfo.info;
        }
        if ((i2 & 2) != 0) {
            str = userProfileRealNameInfo.message;
        }
        if ((i2 & 4) != 0) {
            i = userProfileRealNameInfo.resultCode;
        }
        return userProfileRealNameInfo.copy(userProfileWithoutRealNameInfo, str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserProfileWithoutRealNameInfo getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getResultCode() {
        return this.resultCode;
    }

    public final UserProfileRealNameInfo copy(UserProfileWithoutRealNameInfo info, String message, int resultCode) {
        return new UserProfileRealNameInfo(info, message, resultCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfileRealNameInfo)) {
            return false;
        }
        UserProfileRealNameInfo userProfileRealNameInfo = (UserProfileRealNameInfo) other;
        return Intrinsics.areEqual(this.info, userProfileRealNameInfo.info) && Intrinsics.areEqual(this.message, userProfileRealNameInfo.message) && this.resultCode == userProfileRealNameInfo.resultCode;
    }

    public final UserProfileWithoutRealNameInfo getInfo() {
        return this.info;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public int hashCode() {
        UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo = this.info;
        int iHashCode = (userProfileWithoutRealNameInfo == null ? 0 : userProfileWithoutRealNameInfo.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.resultCode);
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setResultCode(int i) {
        this.resultCode = i;
    }

    public String toString() {
        return "UserProfileRealNameInfo(info=" + this.info + ", message=" + this.message + ", resultCode=" + this.resultCode + ")";
    }
}
