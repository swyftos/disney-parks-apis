package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ItineraryItemConflict;", "", "conflictType", "Lcom/disney/wdpro/recommender/services/model/ItineraryItemConflictType;", "conflictBehavior", "Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "replacement", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItemConflictType;Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", "getConflictType", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItemConflictType;", "getConflictBehavior", "()Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "getReplacement", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ItineraryItemConflict {

    @Nullable
    private final ConflictBehavior conflictBehavior;

    @NotNull
    private final ItineraryItemConflictType conflictType;

    @Nullable
    private final ItineraryItem replacement;

    public ItineraryItemConflict() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ItineraryItemConflict copy$default(ItineraryItemConflict itineraryItemConflict, ItineraryItemConflictType itineraryItemConflictType, ConflictBehavior conflictBehavior, ItineraryItem itineraryItem, int i, Object obj) {
        if ((i & 1) != 0) {
            itineraryItemConflictType = itineraryItemConflict.conflictType;
        }
        if ((i & 2) != 0) {
            conflictBehavior = itineraryItemConflict.conflictBehavior;
        }
        if ((i & 4) != 0) {
            itineraryItem = itineraryItemConflict.replacement;
        }
        return itineraryItemConflict.copy(itineraryItemConflictType, conflictBehavior, itineraryItem);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryItemConflictType getConflictType() {
        return this.conflictType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConflictBehavior getConflictBehavior() {
        return this.conflictBehavior;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ItineraryItem getReplacement() {
        return this.replacement;
    }

    @NotNull
    public final ItineraryItemConflict copy(@NotNull ItineraryItemConflictType conflictType, @Nullable ConflictBehavior conflictBehavior, @Nullable ItineraryItem replacement) {
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        return new ItineraryItemConflict(conflictType, conflictBehavior, replacement);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryItemConflict)) {
            return false;
        }
        ItineraryItemConflict itineraryItemConflict = (ItineraryItemConflict) other;
        return this.conflictType == itineraryItemConflict.conflictType && this.conflictBehavior == itineraryItemConflict.conflictBehavior && Intrinsics.areEqual(this.replacement, itineraryItemConflict.replacement);
    }

    @Nullable
    public final ConflictBehavior getConflictBehavior() {
        return this.conflictBehavior;
    }

    @NotNull
    public final ItineraryItemConflictType getConflictType() {
        return this.conflictType;
    }

    @Nullable
    public final ItineraryItem getReplacement() {
        return this.replacement;
    }

    public int hashCode() {
        int iHashCode = this.conflictType.hashCode() * 31;
        ConflictBehavior conflictBehavior = this.conflictBehavior;
        int iHashCode2 = (iHashCode + (conflictBehavior == null ? 0 : conflictBehavior.hashCode())) * 31;
        ItineraryItem itineraryItem = this.replacement;
        return iHashCode2 + (itineraryItem != null ? itineraryItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItineraryItemConflict(conflictType=" + this.conflictType + ", conflictBehavior=" + this.conflictBehavior + ", replacement=" + this.replacement + ")";
    }

    public ItineraryItemConflict(@NotNull ItineraryItemConflictType itineraryItemConflictType, @Nullable ConflictBehavior conflictBehavior, @Nullable ItineraryItem itineraryItem) {
        Intrinsics.checkNotNullParameter(itineraryItemConflictType, "conflictType");
        this.conflictType = itineraryItemConflictType;
        this.conflictBehavior = conflictBehavior;
        this.replacement = itineraryItem;
    }

    public /* synthetic */ ItineraryItemConflict(ItineraryItemConflictType itineraryItemConflictType, ConflictBehavior conflictBehavior, ItineraryItem itineraryItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ItineraryItemConflictType.SOFT_OVERLAP : itineraryItemConflictType, (i & 2) != 0 ? null : conflictBehavior, (i & 4) != 0 ? null : itineraryItem);
    }
}
