package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcceptanceResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/AcceptanceResponse;", "", "acceptanceName", "", "acceptanceState", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAcceptanceName", "()Ljava/lang/String;", "getAcceptanceState", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AcceptanceResponse {
    public static final String ACCEPTED = "ACCEPTED";
    public static final String VIEWED = "VIEWED";
    private final String acceptanceName;
    private final String acceptanceState;

    /* JADX WARN: Illegal instructions before constructor call */
    public AcceptanceResponse() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ AcceptanceResponse copy$default(AcceptanceResponse acceptanceResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acceptanceResponse.acceptanceName;
        }
        if ((i & 2) != 0) {
            str2 = acceptanceResponse.acceptanceState;
        }
        return acceptanceResponse.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAcceptanceName() {
        return this.acceptanceName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAcceptanceState() {
        return this.acceptanceState;
    }

    public final AcceptanceResponse copy(String acceptanceName, String acceptanceState) {
        return new AcceptanceResponse(acceptanceName, acceptanceState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcceptanceResponse)) {
            return false;
        }
        AcceptanceResponse acceptanceResponse = (AcceptanceResponse) other;
        return Intrinsics.areEqual(this.acceptanceName, acceptanceResponse.acceptanceName) && Intrinsics.areEqual(this.acceptanceState, acceptanceResponse.acceptanceState);
    }

    public int hashCode() {
        String str = this.acceptanceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.acceptanceState;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AcceptanceResponse(acceptanceName=" + this.acceptanceName + ", acceptanceState=" + this.acceptanceState + ")";
    }

    public AcceptanceResponse(String str, String str2) {
        this.acceptanceName = str;
        this.acceptanceState = str2;
    }

    public /* synthetic */ AcceptanceResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getAcceptanceName() {
        return this.acceptanceName;
    }

    public final String getAcceptanceState() {
        return this.acceptanceState;
    }
}
