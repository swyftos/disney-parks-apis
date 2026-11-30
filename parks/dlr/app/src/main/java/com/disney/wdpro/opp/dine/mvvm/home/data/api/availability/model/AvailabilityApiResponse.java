package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiResponse;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "restaurants", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLocation;", "gatedRestaurants", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getRestaurants", "()Ljava/util/List;", "getGatedRestaurants", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvailabilityApiResponse implements OppSerializable {
    public static final int $stable = 8;

    @Nullable
    private final List<AvailabilityApiLocation> gatedRestaurants;

    @Nullable
    private final List<AvailabilityApiLocation> restaurants;

    public AvailabilityApiResponse(@Nullable List<AvailabilityApiLocation> list, @Nullable List<AvailabilityApiLocation> list2) {
        this.restaurants = list;
        this.gatedRestaurants = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailabilityApiResponse copy$default(AvailabilityApiResponse availabilityApiResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = availabilityApiResponse.restaurants;
        }
        if ((i & 2) != 0) {
            list2 = availabilityApiResponse.gatedRestaurants;
        }
        return availabilityApiResponse.copy(list, list2);
    }

    @Nullable
    public final List<AvailabilityApiLocation> component1() {
        return this.restaurants;
    }

    @Nullable
    public final List<AvailabilityApiLocation> component2() {
        return this.gatedRestaurants;
    }

    @NotNull
    public final AvailabilityApiResponse copy(@Nullable List<AvailabilityApiLocation> restaurants, @Nullable List<AvailabilityApiLocation> gatedRestaurants) {
        return new AvailabilityApiResponse(restaurants, gatedRestaurants);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityApiResponse)) {
            return false;
        }
        AvailabilityApiResponse availabilityApiResponse = (AvailabilityApiResponse) other;
        return Intrinsics.areEqual(this.restaurants, availabilityApiResponse.restaurants) && Intrinsics.areEqual(this.gatedRestaurants, availabilityApiResponse.gatedRestaurants);
    }

    @Nullable
    public final List<AvailabilityApiLocation> getGatedRestaurants() {
        return this.gatedRestaurants;
    }

    @Nullable
    public final List<AvailabilityApiLocation> getRestaurants() {
        return this.restaurants;
    }

    public int hashCode() {
        List<AvailabilityApiLocation> list = this.restaurants;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AvailabilityApiLocation> list2 = this.gatedRestaurants;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AvailabilityApiResponse(restaurants=" + this.restaurants + ", gatedRestaurants=" + this.gatedRestaurants + ")";
    }
}
