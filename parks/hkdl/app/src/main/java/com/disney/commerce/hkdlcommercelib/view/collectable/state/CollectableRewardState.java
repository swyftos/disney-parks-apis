package com.disney.commerce.hkdlcommercelib.view.collectable.state;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardState;", C4Constants.LogDomain.DEFAULT, "detailState", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardDetailState;", "infoState", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardInfoState;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardDetailState;Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardInfoState;)V", "getDetailState", "()Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardDetailState;", "getInfoState", "()Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardInfoState;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectableRewardState {
    public static final int $stable = 8;
    private final CollectableRewardDetailState detailState;
    private final CollectableRewardInfoState infoState;

    public CollectableRewardState(CollectableRewardDetailState collectableRewardDetailState, CollectableRewardInfoState collectableRewardInfoState) {
        Intrinsics.checkNotNullParameter(collectableRewardDetailState, "detailState");
        Intrinsics.checkNotNullParameter(collectableRewardInfoState, "infoState");
        this.detailState = collectableRewardDetailState;
        this.infoState = collectableRewardInfoState;
    }

    public static /* synthetic */ CollectableRewardState copy$default(CollectableRewardState collectableRewardState, CollectableRewardDetailState collectableRewardDetailState, CollectableRewardInfoState collectableRewardInfoState, int i, Object obj) {
        if ((i & 1) != 0) {
            collectableRewardDetailState = collectableRewardState.detailState;
        }
        if ((i & 2) != 0) {
            collectableRewardInfoState = collectableRewardState.infoState;
        }
        return collectableRewardState.copy(collectableRewardDetailState, collectableRewardInfoState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CollectableRewardDetailState getDetailState() {
        return this.detailState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CollectableRewardInfoState getInfoState() {
        return this.infoState;
    }

    public final CollectableRewardState copy(CollectableRewardDetailState detailState, CollectableRewardInfoState infoState) {
        Intrinsics.checkNotNullParameter(detailState, "detailState");
        Intrinsics.checkNotNullParameter(infoState, "infoState");
        return new CollectableRewardState(detailState, infoState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectableRewardState)) {
            return false;
        }
        CollectableRewardState collectableRewardState = (CollectableRewardState) other;
        return Intrinsics.areEqual(this.detailState, collectableRewardState.detailState) && Intrinsics.areEqual(this.infoState, collectableRewardState.infoState);
    }

    public final CollectableRewardDetailState getDetailState() {
        return this.detailState;
    }

    public final CollectableRewardInfoState getInfoState() {
        return this.infoState;
    }

    public int hashCode() {
        return (this.detailState.hashCode() * 31) + this.infoState.hashCode();
    }

    public String toString() {
        return "CollectableRewardState(detailState=" + this.detailState + ", infoState=" + this.infoState + ")";
    }
}
