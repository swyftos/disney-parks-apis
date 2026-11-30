package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/Int64Range;", "", "minimum", "", "maximum", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;)V", "getMinimum", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMaximum", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/recommender/services/model/Int64Range;", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class Int64Range {

    @Nullable
    private final Long maximum;

    @Nullable
    private final Long minimum;

    /* JADX WARN: Illegal instructions before constructor call */
    public Int64Range() {
        Long l = null;
        this(l, l, 3, l);
    }

    public static /* synthetic */ Int64Range copy$default(Int64Range int64Range, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = int64Range.minimum;
        }
        if ((i & 2) != 0) {
            l2 = int64Range.maximum;
        }
        return int64Range.copy(l, l2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getMinimum() {
        return this.minimum;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getMaximum() {
        return this.maximum;
    }

    @NotNull
    public final Int64Range copy(@Nullable Long minimum, @Nullable Long maximum) {
        return new Int64Range(minimum, maximum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Int64Range)) {
            return false;
        }
        Int64Range int64Range = (Int64Range) other;
        return Intrinsics.areEqual(this.minimum, int64Range.minimum) && Intrinsics.areEqual(this.maximum, int64Range.maximum);
    }

    @Nullable
    public final Long getMaximum() {
        return this.maximum;
    }

    @Nullable
    public final Long getMinimum() {
        return this.minimum;
    }

    public int hashCode() {
        Long l = this.minimum;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.maximum;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Int64Range(minimum=" + this.minimum + ", maximum=" + this.maximum + ")";
    }

    public Int64Range(@Nullable Long l, @Nullable Long l2) {
        this.minimum = l;
        this.maximum = l2;
    }

    public /* synthetic */ Int64Range(Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2);
    }
}
