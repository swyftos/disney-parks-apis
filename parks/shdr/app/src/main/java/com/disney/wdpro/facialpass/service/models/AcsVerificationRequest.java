package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/AcsVerificationRequest;", "", FacialPassConstants.KEY_REQUEST_VISUAL_ID, "", FacialPassConstants.KEY_REQUEST_ID_CARD_NUMBER, FacialPassConstants.KEY_REQUEST_FULLNAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVisualId", "()Ljava/lang/String;", "setVisualId", "(Ljava/lang/String;)V", "getIdCardNo", "setIdCardNo", "getFullName", "setFullName", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcsVerificationRequest {
    private String fullName;
    private String idCardNo;
    private String visualId;

    public AcsVerificationRequest(String visualId, String str, String str2) {
        Intrinsics.checkNotNullParameter(visualId, "visualId");
        this.visualId = visualId;
        this.idCardNo = str;
        this.fullName = str2;
    }

    public static /* synthetic */ AcsVerificationRequest copy$default(AcsVerificationRequest acsVerificationRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acsVerificationRequest.visualId;
        }
        if ((i & 2) != 0) {
            str2 = acsVerificationRequest.idCardNo;
        }
        if ((i & 4) != 0) {
            str3 = acsVerificationRequest.fullName;
        }
        return acsVerificationRequest.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVisualId() {
        return this.visualId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdCardNo() {
        return this.idCardNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    public final AcsVerificationRequest copy(String visualId, String idCardNo, String fullName) {
        Intrinsics.checkNotNullParameter(visualId, "visualId");
        return new AcsVerificationRequest(visualId, idCardNo, fullName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcsVerificationRequest)) {
            return false;
        }
        AcsVerificationRequest acsVerificationRequest = (AcsVerificationRequest) other;
        return Intrinsics.areEqual(this.visualId, acsVerificationRequest.visualId) && Intrinsics.areEqual(this.idCardNo, acsVerificationRequest.idCardNo) && Intrinsics.areEqual(this.fullName, acsVerificationRequest.fullName);
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final String getIdCardNo() {
        return this.idCardNo;
    }

    public final String getVisualId() {
        return this.visualId;
    }

    public int hashCode() {
        int iHashCode = this.visualId.hashCode() * 31;
        String str = this.idCardNo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fullName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setFullName(String str) {
        this.fullName = str;
    }

    public final void setIdCardNo(String str) {
        this.idCardNo = str;
    }

    public final void setVisualId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.visualId = str;
    }

    public String toString() {
        return "AcsVerificationRequest(visualId=" + this.visualId + ", idCardNo=" + this.idCardNo + ", fullName=" + this.fullName + ")";
    }
}
