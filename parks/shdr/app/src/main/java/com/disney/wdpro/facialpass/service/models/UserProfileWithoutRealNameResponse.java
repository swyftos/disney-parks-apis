package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameResponse;", "Lcom/disney/wdpro/facialpass/service/models/BaseResponse;", "data", "Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameData;", "<init>", "(Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameData;)V", "getData", "()Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameData;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserProfileWithoutRealNameResponse extends BaseResponse {
    private final UserProfileWithoutRealNameData data;

    public UserProfileWithoutRealNameResponse(UserProfileWithoutRealNameData userProfileWithoutRealNameData) {
        this.data = userProfileWithoutRealNameData;
    }

    public static /* synthetic */ UserProfileWithoutRealNameResponse copy$default(UserProfileWithoutRealNameResponse userProfileWithoutRealNameResponse, UserProfileWithoutRealNameData userProfileWithoutRealNameData, int i, Object obj) {
        if ((i & 1) != 0) {
            userProfileWithoutRealNameData = userProfileWithoutRealNameResponse.data;
        }
        return userProfileWithoutRealNameResponse.copy(userProfileWithoutRealNameData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserProfileWithoutRealNameData getData() {
        return this.data;
    }

    public final UserProfileWithoutRealNameResponse copy(UserProfileWithoutRealNameData data) {
        return new UserProfileWithoutRealNameResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserProfileWithoutRealNameResponse) && Intrinsics.areEqual(this.data, ((UserProfileWithoutRealNameResponse) other).data);
    }

    public final UserProfileWithoutRealNameData getData() {
        return this.data;
    }

    public int hashCode() {
        UserProfileWithoutRealNameData userProfileWithoutRealNameData = this.data;
        if (userProfileWithoutRealNameData == null) {
            return 0;
        }
        return userProfileWithoutRealNameData.hashCode();
    }

    public String toString() {
        return "UserProfileWithoutRealNameResponse(data=" + this.data + ")";
    }
}
