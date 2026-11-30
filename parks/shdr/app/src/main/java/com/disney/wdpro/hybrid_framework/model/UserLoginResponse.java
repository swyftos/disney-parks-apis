package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/UserLoginResponse;", "", "data", "Lcom/disney/wdpro/hybrid_framework/model/UserLoginResponseData;", "<init>", "(Lcom/disney/wdpro/hybrid_framework/model/UserLoginResponseData;)V", "getData", "()Lcom/disney/wdpro/hybrid_framework/model/UserLoginResponseData;", "setData", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserLoginResponse {
    private UserLoginResponseData data;

    /* JADX WARN: Multi-variable type inference failed */
    public UserLoginResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public UserLoginResponse(UserLoginResponseData userLoginResponseData) {
        this.data = userLoginResponseData;
    }

    public /* synthetic */ UserLoginResponse(UserLoginResponseData userLoginResponseData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : userLoginResponseData);
    }

    public static /* synthetic */ UserLoginResponse copy$default(UserLoginResponse userLoginResponse, UserLoginResponseData userLoginResponseData, int i, Object obj) {
        if ((i & 1) != 0) {
            userLoginResponseData = userLoginResponse.data;
        }
        return userLoginResponse.copy(userLoginResponseData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserLoginResponseData getData() {
        return this.data;
    }

    public final UserLoginResponse copy(UserLoginResponseData data) {
        return new UserLoginResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserLoginResponse) && Intrinsics.areEqual(this.data, ((UserLoginResponse) other).data);
    }

    public final UserLoginResponseData getData() {
        return this.data;
    }

    public int hashCode() {
        UserLoginResponseData userLoginResponseData = this.data;
        if (userLoginResponseData == null) {
            return 0;
        }
        return userLoginResponseData.hashCode();
    }

    public final void setData(UserLoginResponseData userLoginResponseData) {
        this.data = userLoginResponseData;
    }

    public String toString() {
        return "UserLoginResponse(data=" + this.data + ")";
    }
}
