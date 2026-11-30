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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ParkPassTicketCount;", "Ljava/io/Serializable;", "dlCount", "", "dcaCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDlCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDcaCount", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/ParkPassTicketCount;", "equals", "", "other", "", "hashCode", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ParkPassTicketCount implements Serializable {

    @Nullable
    private final Integer dcaCount;

    @Nullable
    private final Integer dlCount;

    /* JADX WARN: Illegal instructions before constructor call */
    public ParkPassTicketCount() {
        Integer num = null;
        this(num, num, 3, num);
    }

    public static /* synthetic */ ParkPassTicketCount copy$default(ParkPassTicketCount parkPassTicketCount, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = parkPassTicketCount.dlCount;
        }
        if ((i & 2) != 0) {
            num2 = parkPassTicketCount.dcaCount;
        }
        return parkPassTicketCount.copy(num, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDlCount() {
        return this.dlCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDcaCount() {
        return this.dcaCount;
    }

    @NotNull
    public final ParkPassTicketCount copy(@Nullable Integer dlCount, @Nullable Integer dcaCount) {
        return new ParkPassTicketCount(dlCount, dcaCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkPassTicketCount)) {
            return false;
        }
        ParkPassTicketCount parkPassTicketCount = (ParkPassTicketCount) other;
        return Intrinsics.areEqual(this.dlCount, parkPassTicketCount.dlCount) && Intrinsics.areEqual(this.dcaCount, parkPassTicketCount.dcaCount);
    }

    @Nullable
    public final Integer getDcaCount() {
        return this.dcaCount;
    }

    @Nullable
    public final Integer getDlCount() {
        return this.dlCount;
    }

    public int hashCode() {
        Integer num = this.dlCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.dcaCount;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkPassTicketCount(dlCount=" + this.dlCount + ", dcaCount=" + this.dcaCount + ")";
    }

    public ParkPassTicketCount(@Nullable Integer num, @Nullable Integer num2) {
        this.dlCount = num;
        this.dcaCount = num2;
    }

    public /* synthetic */ ParkPassTicketCount(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }
}
