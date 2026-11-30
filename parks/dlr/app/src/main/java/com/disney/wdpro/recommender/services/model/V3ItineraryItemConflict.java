package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3ItineraryItemConflict;", "Ljava/io/Serializable;", "conflictType", "", "conflictBehavior", "Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "replacement", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", "getConflictType", "()Ljava/lang/String;", "getConflictBehavior", "()Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "getReplacement", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3ItineraryItemConflict implements Serializable {

    @Nullable
    private final ConflictBehavior conflictBehavior;

    @Nullable
    private final String conflictType;

    @Nullable
    private final ItineraryItem replacement;

    public V3ItineraryItemConflict() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ V3ItineraryItemConflict copy$default(V3ItineraryItemConflict v3ItineraryItemConflict, String str, ConflictBehavior conflictBehavior, ItineraryItem itineraryItem, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3ItineraryItemConflict.conflictType;
        }
        if ((i & 2) != 0) {
            conflictBehavior = v3ItineraryItemConflict.conflictBehavior;
        }
        if ((i & 4) != 0) {
            itineraryItem = v3ItineraryItemConflict.replacement;
        }
        return v3ItineraryItemConflict.copy(str, conflictBehavior, itineraryItem);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConflictType() {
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
    public final V3ItineraryItemConflict copy(@Nullable String conflictType, @Nullable ConflictBehavior conflictBehavior, @Nullable ItineraryItem replacement) {
        return new V3ItineraryItemConflict(conflictType, conflictBehavior, replacement);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3ItineraryItemConflict)) {
            return false;
        }
        V3ItineraryItemConflict v3ItineraryItemConflict = (V3ItineraryItemConflict) other;
        return Intrinsics.areEqual(this.conflictType, v3ItineraryItemConflict.conflictType) && this.conflictBehavior == v3ItineraryItemConflict.conflictBehavior && Intrinsics.areEqual(this.replacement, v3ItineraryItemConflict.replacement);
    }

    @Nullable
    public final ConflictBehavior getConflictBehavior() {
        return this.conflictBehavior;
    }

    @Nullable
    public final String getConflictType() {
        return this.conflictType;
    }

    @Nullable
    public final ItineraryItem getReplacement() {
        return this.replacement;
    }

    public int hashCode() {
        String str = this.conflictType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ConflictBehavior conflictBehavior = this.conflictBehavior;
        int iHashCode2 = (iHashCode + (conflictBehavior == null ? 0 : conflictBehavior.hashCode())) * 31;
        ItineraryItem itineraryItem = this.replacement;
        return iHashCode2 + (itineraryItem != null ? itineraryItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V3ItineraryItemConflict(conflictType=" + this.conflictType + ", conflictBehavior=" + this.conflictBehavior + ", replacement=" + this.replacement + ")";
    }

    public V3ItineraryItemConflict(@Nullable String str, @Nullable ConflictBehavior conflictBehavior, @Nullable ItineraryItem itineraryItem) {
        this.conflictType = str;
        this.conflictBehavior = conflictBehavior;
        this.replacement = itineraryItem;
    }

    public /* synthetic */ V3ItineraryItemConflict(String str, ConflictBehavior conflictBehavior, ItineraryItem itineraryItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : conflictBehavior, (i & 4) != 0 ? null : itineraryItem);
    }
}
