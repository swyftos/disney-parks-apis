package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/EligibleDatesResponse;", "", "eligibleDateRanges", "", "Lcom/disney/wdpro/recommender/services/model/DateRange;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/DateRange;)V", "getEligibleDateRanges", "()[Lcom/disney/wdpro/recommender/services/model/DateRange;", "[Lcom/disney/wdpro/recommender/services/model/DateRange;", "equals", "", "other", "hashCode", "", "toString", "", "component1", "copy", "([Lcom/disney/wdpro/recommender/services/model/DateRange;)Lcom/disney/wdpro/recommender/services/model/EligibleDatesResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class EligibleDatesResponse {

    @NotNull
    private final DateRange[] eligibleDateRanges;

    public EligibleDatesResponse(@NotNull DateRange[] dateRangeArr) {
        Intrinsics.checkNotNullParameter(dateRangeArr, "eligibleDateRanges");
        this.eligibleDateRanges = dateRangeArr;
    }

    public static /* synthetic */ EligibleDatesResponse copy$default(EligibleDatesResponse eligibleDatesResponse, DateRange[] dateRangeArr, int i, Object obj) {
        if ((i & 1) != 0) {
            dateRangeArr = eligibleDatesResponse.eligibleDateRanges;
        }
        return eligibleDatesResponse.copy(dateRangeArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DateRange[] getEligibleDateRanges() {
        return this.eligibleDateRanges;
    }

    @NotNull
    public final EligibleDatesResponse copy(@NotNull DateRange[] eligibleDateRanges) {
        Intrinsics.checkNotNullParameter(eligibleDateRanges, "eligibleDateRanges");
        return new EligibleDatesResponse(eligibleDateRanges);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (!Intrinsics.areEqual(other, Boolean.valueOf(other instanceof EligibleDatesResponse))) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.EligibleDatesResponse");
        return Arrays.equals(this.eligibleDateRanges, ((EligibleDatesResponse) other).eligibleDateRanges);
    }

    @NotNull
    public final DateRange[] getEligibleDateRanges() {
        return this.eligibleDateRanges;
    }

    public int hashCode() {
        return o.b(new Object[]{this.eligibleDateRanges});
    }

    @NotNull
    public String toString() {
        return "{dataEntitlements: " + this.eligibleDateRanges + "}";
    }
}
