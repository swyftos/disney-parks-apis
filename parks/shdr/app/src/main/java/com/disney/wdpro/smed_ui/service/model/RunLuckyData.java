package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/RunLuckyData;", "", "request_party_id", "", "message", "conflicts", "", "Lcom/disney/wdpro/smed_ui/service/model/ConflictMember;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getRequest_party_id", "()Ljava/lang/String;", "setRequest_party_id", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getConflicts", "()Ljava/util/List;", "setConflicts", "(Ljava/util/List;)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RunLuckyData {
    private List<ConflictMember> conflicts;
    private String message;
    private String request_party_id;

    public RunLuckyData(String request_party_id, String message, List<ConflictMember> conflicts) {
        Intrinsics.checkNotNullParameter(request_party_id, "request_party_id");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        this.request_party_id = request_party_id;
        this.message = message;
        this.conflicts = conflicts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunLuckyData copy$default(RunLuckyData runLuckyData, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = runLuckyData.request_party_id;
        }
        if ((i & 2) != 0) {
            str2 = runLuckyData.message;
        }
        if ((i & 4) != 0) {
            list = runLuckyData.conflicts;
        }
        return runLuckyData.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequest_party_id() {
        return this.request_party_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<ConflictMember> component3() {
        return this.conflicts;
    }

    public final RunLuckyData copy(String request_party_id, String message, List<ConflictMember> conflicts) {
        Intrinsics.checkNotNullParameter(request_party_id, "request_party_id");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        return new RunLuckyData(request_party_id, message, conflicts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunLuckyData)) {
            return false;
        }
        RunLuckyData runLuckyData = (RunLuckyData) other;
        return Intrinsics.areEqual(this.request_party_id, runLuckyData.request_party_id) && Intrinsics.areEqual(this.message, runLuckyData.message) && Intrinsics.areEqual(this.conflicts, runLuckyData.conflicts);
    }

    public final List<ConflictMember> getConflicts() {
        return this.conflicts;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRequest_party_id() {
        return this.request_party_id;
    }

    public int hashCode() {
        return (((this.request_party_id.hashCode() * 31) + this.message.hashCode()) * 31) + this.conflicts.hashCode();
    }

    public final void setConflicts(List<ConflictMember> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.conflicts = list;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setRequest_party_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.request_party_id = str;
    }

    public String toString() {
        return "RunLuckyData(request_party_id=" + this.request_party_id + ", message=" + this.message + ", conflicts=" + this.conflicts + ")";
    }
}
