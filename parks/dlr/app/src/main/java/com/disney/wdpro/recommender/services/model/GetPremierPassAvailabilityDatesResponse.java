package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000bJ,\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetPremierPassAvailabilityDatesResponse;", "", "availableDates", "", "", "isAvailable", "", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getAvailableDates", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/GetPremierPassAvailabilityDatesResponse;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetPremierPassAvailabilityDatesResponse {

    @Nullable
    private final List<String> availableDates;

    @Nullable
    private final Boolean isAvailable;

    public GetPremierPassAvailabilityDatesResponse(@Nullable List<String> list, @Nullable Boolean bool) {
        this.availableDates = list;
        this.isAvailable = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetPremierPassAvailabilityDatesResponse copy$default(GetPremierPassAvailabilityDatesResponse getPremierPassAvailabilityDatesResponse, List list, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getPremierPassAvailabilityDatesResponse.availableDates;
        }
        if ((i & 2) != 0) {
            bool = getPremierPassAvailabilityDatesResponse.isAvailable;
        }
        return getPremierPassAvailabilityDatesResponse.copy(list, bool);
    }

    @Nullable
    public final List<String> component1() {
        return this.availableDates;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public final GetPremierPassAvailabilityDatesResponse copy(@Nullable List<String> availableDates, @Nullable Boolean isAvailable) {
        return new GetPremierPassAvailabilityDatesResponse(availableDates, isAvailable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPremierPassAvailabilityDatesResponse)) {
            return false;
        }
        GetPremierPassAvailabilityDatesResponse getPremierPassAvailabilityDatesResponse = (GetPremierPassAvailabilityDatesResponse) other;
        return Intrinsics.areEqual(this.availableDates, getPremierPassAvailabilityDatesResponse.availableDates) && Intrinsics.areEqual(this.isAvailable, getPremierPassAvailabilityDatesResponse.isAvailable);
    }

    @Nullable
    public final List<String> getAvailableDates() {
        return this.availableDates;
    }

    public int hashCode() {
        List<String> list = this.availableDates;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.isAvailable;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "GetPremierPassAvailabilityDatesResponse(availableDates=" + this.availableDates + ", isAvailable=" + this.isAvailable + ")";
    }
}
