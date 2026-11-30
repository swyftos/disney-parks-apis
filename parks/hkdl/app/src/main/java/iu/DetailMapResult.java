package iu;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: iu.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Liu/a;", "", "Lzs/m;", "finderDetailModel", "Lcom/google/common/collect/l0;", "", "Lau/x;", "poiAncestors", "<init>", "(Lzs/m;Lcom/google/common/collect/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzs/m;", "a", "()Lzs/m;", "Lcom/google/common/collect/l0;", "b", "()Lcom/google/common/collect/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DetailMapResult {
    private final zs.m finderDetailModel;
    private final com.google.common.collect.l0<String, au.x> poiAncestors;

    /* JADX WARN: Illegal instructions before constructor call */
    public DetailMapResult() {
        zs.m mVar = null;
        this(mVar, mVar, 3, mVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final zs.m getFinderDetailModel() {
        return this.finderDetailModel;
    }

    public final com.google.common.collect.l0<String, au.x> b() {
        return this.poiAncestors;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailMapResult)) {
            return false;
        }
        DetailMapResult detailMapResult = (DetailMapResult) other;
        return Intrinsics.areEqual(this.finderDetailModel, detailMapResult.finderDetailModel) && Intrinsics.areEqual(this.poiAncestors, detailMapResult.poiAncestors);
    }

    public int hashCode() {
        zs.m mVar = this.finderDetailModel;
        int iHashCode = (mVar == null ? 0 : mVar.hashCode()) * 31;
        com.google.common.collect.l0<String, au.x> l0Var = this.poiAncestors;
        return iHashCode + (l0Var != null ? l0Var.hashCode() : 0);
    }

    public String toString() {
        return "DetailMapResult(finderDetailModel=" + this.finderDetailModel + ", poiAncestors=" + this.poiAncestors + ")";
    }

    public DetailMapResult(zs.m mVar, com.google.common.collect.l0<String, au.x> l0Var) {
        this.finderDetailModel = mVar;
        this.poiAncestors = l0Var;
    }

    public /* synthetic */ DetailMapResult(zs.m mVar, com.google.common.collect.l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mVar, (i & 2) != 0 ? null : l0Var);
    }
}
