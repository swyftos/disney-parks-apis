package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/RunLuckyBackToPartyData;", "", "partyId", "", "conflicts", "", "Lcom/disney/wdpro/smed_ui/service/model/ConflictMember;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPartyId", "()Ljava/lang/String;", "setPartyId", "(Ljava/lang/String;)V", "getConflicts", "()Ljava/util/List;", "setConflicts", "(Ljava/util/List;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RunLuckyBackToPartyData {
    private List<ConflictMember> conflicts;
    private String partyId;

    public RunLuckyBackToPartyData(String partyId, List<ConflictMember> conflicts) {
        Intrinsics.checkNotNullParameter(partyId, "partyId");
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        this.partyId = partyId;
        this.conflicts = conflicts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunLuckyBackToPartyData copy$default(RunLuckyBackToPartyData runLuckyBackToPartyData, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = runLuckyBackToPartyData.partyId;
        }
        if ((i & 2) != 0) {
            list = runLuckyBackToPartyData.conflicts;
        }
        return runLuckyBackToPartyData.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPartyId() {
        return this.partyId;
    }

    public final List<ConflictMember> component2() {
        return this.conflicts;
    }

    public final RunLuckyBackToPartyData copy(String partyId, List<ConflictMember> conflicts) {
        Intrinsics.checkNotNullParameter(partyId, "partyId");
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        return new RunLuckyBackToPartyData(partyId, conflicts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunLuckyBackToPartyData)) {
            return false;
        }
        RunLuckyBackToPartyData runLuckyBackToPartyData = (RunLuckyBackToPartyData) other;
        return Intrinsics.areEqual(this.partyId, runLuckyBackToPartyData.partyId) && Intrinsics.areEqual(this.conflicts, runLuckyBackToPartyData.conflicts);
    }

    public final List<ConflictMember> getConflicts() {
        return this.conflicts;
    }

    public final String getPartyId() {
        return this.partyId;
    }

    public int hashCode() {
        return (this.partyId.hashCode() * 31) + this.conflicts.hashCode();
    }

    public final void setConflicts(List<ConflictMember> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.conflicts = list;
    }

    public final void setPartyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.partyId = str;
    }

    public String toString() {
        return "RunLuckyBackToPartyData(partyId=" + this.partyId + ", conflicts=" + this.conflicts + ")";
    }
}
