package bu;

import au.q;
import au.x;
import com.google.common.collect.l0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ws.g;
import ws.i;

/* JADX INFO: renamed from: bu.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lbu/a;", "", "", "Lau/x;", "nearbyFacilities", "Lws/i;", "waitTimesEvent", "Lws/g;", "schedulesEvent", "Lcom/google/common/collect/l0;", "", "ancestors", "Lau/q;", "filter", "<init>", "(Ljava/util/List;Lws/i;Lws/g;Lcom/google/common/collect/l0;Lau/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lws/i;", "e", "()Lws/i;", "Lws/g;", "d", "()Lws/g;", "Lcom/google/common/collect/l0;", "a", "()Lcom/google/common/collect/l0;", "Lau/q;", "b", "()Lau/q;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PinStackDialogData {
    private final l0<String, x> ancestors;
    private final q filter;
    private final List<x> nearbyFacilities;
    private final g schedulesEvent;
    private final i waitTimesEvent;

    public PinStackDialogData(List<x> list, i iVar, g gVar, l0<String, x> l0Var, q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "filter");
        this.nearbyFacilities = list;
        this.waitTimesEvent = iVar;
        this.schedulesEvent = gVar;
        this.ancestors = l0Var;
        this.filter = qVar;
    }

    public final l0<String, x> a() {
        return this.ancestors;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final q getFilter() {
        return this.filter;
    }

    public final List<x> c() {
        return this.nearbyFacilities;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final g getSchedulesEvent() {
        return this.schedulesEvent;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final i getWaitTimesEvent() {
        return this.waitTimesEvent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinStackDialogData)) {
            return false;
        }
        PinStackDialogData pinStackDialogData = (PinStackDialogData) other;
        return Intrinsics.areEqual(this.nearbyFacilities, pinStackDialogData.nearbyFacilities) && Intrinsics.areEqual(this.waitTimesEvent, pinStackDialogData.waitTimesEvent) && Intrinsics.areEqual(this.schedulesEvent, pinStackDialogData.schedulesEvent) && Intrinsics.areEqual(this.ancestors, pinStackDialogData.ancestors) && Intrinsics.areEqual(this.filter, pinStackDialogData.filter);
    }

    public int hashCode() {
        List<x> list = this.nearbyFacilities;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        i iVar = this.waitTimesEvent;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        g gVar = this.schedulesEvent;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        l0<String, x> l0Var = this.ancestors;
        return ((iHashCode3 + (l0Var != null ? l0Var.hashCode() : 0)) * 31) + this.filter.hashCode();
    }

    public String toString() {
        return "PinStackDialogData(nearbyFacilities=" + this.nearbyFacilities + ", waitTimesEvent=" + this.waitTimesEvent + ", schedulesEvent=" + this.schedulesEvent + ", ancestors=" + this.ancestors + ", filter=" + this.filter + ")";
    }
}
