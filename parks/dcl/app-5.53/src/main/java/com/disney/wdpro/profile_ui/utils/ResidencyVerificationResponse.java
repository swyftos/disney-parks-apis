package com.disney.wdpro.profile_ui.utils;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResidencyVerification.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;", "Ljava/io/Serializable;", "", "swid", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "status", "", "householdCount", "validityEndDate", "errorCode", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;ILjava/lang/String;Ljava/lang/String;)V", "", "success", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSwid", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "getStatus", "()Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationStatus;", "I", "getHouseholdCount", "getValidityEndDate", "getErrorCode", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ResidencyVerificationResponse implements Serializable {
    private final String errorCode;
    private final int householdCount;
    private final ResidencyVerificationStatus status;
    private final String swid;
    private final String validityEndDate;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResidencyVerificationResponse)) {
            return false;
        }
        ResidencyVerificationResponse residencyVerificationResponse = (ResidencyVerificationResponse) other;
        return Intrinsics.areEqual(this.swid, residencyVerificationResponse.swid) && this.status == residencyVerificationResponse.status && this.householdCount == residencyVerificationResponse.householdCount && Intrinsics.areEqual(this.validityEndDate, residencyVerificationResponse.validityEndDate) && Intrinsics.areEqual(this.errorCode, residencyVerificationResponse.errorCode);
    }

    public int hashCode() {
        int iHashCode = ((((this.swid.hashCode() * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.householdCount)) * 31;
        String str = this.validityEndDate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ResidencyVerificationResponse(swid=" + this.swid + ", status=" + this.status + ", householdCount=" + this.householdCount + ", validityEndDate=" + this.validityEndDate + ", errorCode=" + this.errorCode + ")";
    }

    public ResidencyVerificationResponse(String str, ResidencyVerificationStatus residencyVerificationStatus, int i, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(residencyVerificationStatus, "status");
        this.swid = str;
        this.status = residencyVerificationStatus;
        this.householdCount = i;
        this.validityEndDate = str2;
        this.errorCode = str3;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final boolean success() {
        return this.status == ResidencyVerificationStatus.SUCCESS;
    }
}
