package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrewMember.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/CrewMember;", "", "employeeName", "", "employeeNo", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getEmployeeName", "()Ljava/lang/String;", "setEmployeeName", "(Ljava/lang/String;)V", "getEmployeeNo", "()Ljava/lang/Long;", "setEmployeeNo", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/go/disney/disneycruise/onboard/model/folio/CrewMember;", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CrewMember {
    private String employeeName;
    private Long employeeNo;

    public static /* synthetic */ CrewMember copy$default(CrewMember crewMember, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = crewMember.employeeName;
        }
        if ((i & 2) != 0) {
            l = crewMember.employeeNo;
        }
        return crewMember.copy(str, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmployeeName() {
        return this.employeeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEmployeeNo() {
        return this.employeeNo;
    }

    public final CrewMember copy(String employeeName, Long employeeNo) {
        return new CrewMember(employeeName, employeeNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrewMember)) {
            return false;
        }
        CrewMember crewMember = (CrewMember) other;
        return Intrinsics.areEqual(this.employeeName, crewMember.employeeName) && Intrinsics.areEqual(this.employeeNo, crewMember.employeeNo);
    }

    public int hashCode() {
        String str = this.employeeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.employeeNo;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "CrewMember(employeeName=" + this.employeeName + ", employeeNo=" + this.employeeNo + ")";
    }

    public CrewMember(String str, Long l) {
        this.employeeName = str;
        this.employeeNo = l;
    }

    public final String getEmployeeName() {
        return this.employeeName;
    }

    public final void setEmployeeName(String str) {
        this.employeeName = str;
    }

    public final Long getEmployeeNo() {
        return this.employeeNo;
    }

    public final void setEmployeeNo(Long l) {
        this.employeeNo = l;
    }
}
