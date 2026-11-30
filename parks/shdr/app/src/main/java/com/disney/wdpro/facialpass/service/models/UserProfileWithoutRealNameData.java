package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.core.data.SFDbParams;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameData;", "", "documentType", "", SFDbParams.SFDiagnosticInfo.INFO, "Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameInfo;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameInfo;)V", "getDocumentType", "()Ljava/lang/String;", "getInfo", "()Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameInfo;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserProfileWithoutRealNameData {
    private final String documentType;
    private final UserProfileWithoutRealNameInfo info;

    public UserProfileWithoutRealNameData(String str, UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo) {
        this.documentType = str;
        this.info = userProfileWithoutRealNameInfo;
    }

    public /* synthetic */ UserProfileWithoutRealNameData(String str, UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, userProfileWithoutRealNameInfo);
    }

    public static /* synthetic */ UserProfileWithoutRealNameData copy$default(UserProfileWithoutRealNameData userProfileWithoutRealNameData, String str, UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userProfileWithoutRealNameData.documentType;
        }
        if ((i & 2) != 0) {
            userProfileWithoutRealNameInfo = userProfileWithoutRealNameData.info;
        }
        return userProfileWithoutRealNameData.copy(str, userProfileWithoutRealNameInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDocumentType() {
        return this.documentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserProfileWithoutRealNameInfo getInfo() {
        return this.info;
    }

    public final UserProfileWithoutRealNameData copy(String documentType, UserProfileWithoutRealNameInfo info) {
        return new UserProfileWithoutRealNameData(documentType, info);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfileWithoutRealNameData)) {
            return false;
        }
        UserProfileWithoutRealNameData userProfileWithoutRealNameData = (UserProfileWithoutRealNameData) other;
        return Intrinsics.areEqual(this.documentType, userProfileWithoutRealNameData.documentType) && Intrinsics.areEqual(this.info, userProfileWithoutRealNameData.info);
    }

    public final String getDocumentType() {
        return this.documentType;
    }

    public final UserProfileWithoutRealNameInfo getInfo() {
        return this.info;
    }

    public int hashCode() {
        String str = this.documentType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo = this.info;
        return iHashCode + (userProfileWithoutRealNameInfo != null ? userProfileWithoutRealNameInfo.hashCode() : 0);
    }

    public String toString() {
        return "UserProfileWithoutRealNameData(documentType=" + this.documentType + ", info=" + this.info + ")";
    }
}
