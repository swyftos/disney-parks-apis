package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssemblyStationCheckInRequestBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/AssemblyStationCheckInRequestBody;", "", "stationCode", "", "<init>", "(Ljava/lang/String;)V", "getStationCode", "()Ljava/lang/String;", "setStationCode", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AssemblyStationCheckInRequestBody {
    private String stationCode;

    public static /* synthetic */ AssemblyStationCheckInRequestBody copy$default(AssemblyStationCheckInRequestBody assemblyStationCheckInRequestBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = assemblyStationCheckInRequestBody.stationCode;
        }
        return assemblyStationCheckInRequestBody.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStationCode() {
        return this.stationCode;
    }

    public final AssemblyStationCheckInRequestBody copy(String stationCode) {
        Intrinsics.checkNotNullParameter(stationCode, "stationCode");
        return new AssemblyStationCheckInRequestBody(stationCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AssemblyStationCheckInRequestBody) && Intrinsics.areEqual(this.stationCode, ((AssemblyStationCheckInRequestBody) other).stationCode);
    }

    public int hashCode() {
        return this.stationCode.hashCode();
    }

    public String toString() {
        return "AssemblyStationCheckInRequestBody(stationCode=" + this.stationCode + ")";
    }

    public AssemblyStationCheckInRequestBody(String str) {
        Intrinsics.checkNotNullParameter(str, "stationCode");
        this.stationCode = str;
    }

    public final String getStationCode() {
        return this.stationCode;
    }

    public final void setStationCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stationCode = str;
    }
}
