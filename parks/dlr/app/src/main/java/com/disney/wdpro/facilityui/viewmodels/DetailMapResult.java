package com.disney.wdpro.facilityui.viewmodels;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/a;", "", "Lcom/disney/wdpro/facilityui/fragments/detail/p;", "finderDetailModel", "Lcom/google/common/collect/x0;", "", "Lro/x;", "poiAncestors", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/p;Lcom/google/common/collect/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facilityui/fragments/detail/p;", "a", "()Lcom/disney/wdpro/facilityui/fragments/detail/p;", "Lcom/google/common/collect/x0;", "b", "()Lcom/google/common/collect/x0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DetailMapResult {

    @Nullable
    private final com.disney.wdpro.facilityui.fragments.detail.p finderDetailModel;

    @Nullable
    private final com.google.common.collect.x0<String, ro.x> poiAncestors;

    /* JADX WARN: Illegal instructions before constructor call */
    public DetailMapResult() {
        com.disney.wdpro.facilityui.fragments.detail.p pVar = null;
        this(pVar, pVar, 3, pVar);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final com.disney.wdpro.facilityui.fragments.detail.p getFinderDetailModel() {
        return this.finderDetailModel;
    }

    @Nullable
    public final com.google.common.collect.x0<String, ro.x> b() {
        return this.poiAncestors;
    }

    public boolean equals(@Nullable Object other) {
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
        com.disney.wdpro.facilityui.fragments.detail.p pVar = this.finderDetailModel;
        int iHashCode = (pVar == null ? 0 : pVar.hashCode()) * 31;
        com.google.common.collect.x0<String, ro.x> x0Var = this.poiAncestors;
        return iHashCode + (x0Var != null ? x0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetailMapResult(finderDetailModel=" + this.finderDetailModel + ", poiAncestors=" + this.poiAncestors + ")";
    }

    public DetailMapResult(@Nullable com.disney.wdpro.facilityui.fragments.detail.p pVar, @Nullable com.google.common.collect.x0<String, ro.x> x0Var) {
        this.finderDetailModel = pVar;
        this.poiAncestors = x0Var;
    }

    public /* synthetic */ DetailMapResult(com.disney.wdpro.facilityui.fragments.detail.p pVar, com.google.common.collect.x0 x0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pVar, (i & 2) != 0 ? null : x0Var);
    }
}
