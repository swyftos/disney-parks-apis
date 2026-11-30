package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\t\u0010.\u001a\u00020\u0011HÆ\u0003J\t\u0010/\u001a\u00020\u0013HÆ\u0003Jc\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00068"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchListLocationsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "getHomeListTogglesUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetHomeListTogglesUseCase;", "getQuickFiltersUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase;", "completeFiltersUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/CompleteFiltersUseCase;", "toggleFilterUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/ToggleFilterUseCase;", "isGuestOnPropertyUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;", "freezeArrivalTimeWindowUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FreezeArrivalTimeWindowUseCase;", "filterLocationsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "locationServicesUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/LocationServicesStateUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetHomeListTogglesUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/CompleteFiltersUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/ToggleFilterUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FreezeArrivalTimeWindowUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/LocationServicesStateUseCase;)V", "getFetchListLocationsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "getGetHomeListTogglesUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetHomeListTogglesUseCase;", "getGetQuickFiltersUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase;", "getCompleteFiltersUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/CompleteFiltersUseCase;", "getToggleFilterUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/ToggleFilterUseCase;", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;", "getFreezeArrivalTimeWindowUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FreezeArrivalTimeWindowUseCase;", "getFilterLocationsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "getLocationServicesUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/LocationServicesStateUseCase;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderHomeUseCases {
    public static final int $stable = 8;

    @NotNull
    private final CompleteFiltersUseCase completeFiltersUseCase;

    @NotNull
    private final FetchHomeLocationsUseCase fetchListLocationsUseCase;

    @NotNull
    private final FilterLocationsUseCase filterLocationsUseCase;

    @NotNull
    private final FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase;

    @NotNull
    private final GetHomeListTogglesUseCase getHomeListTogglesUseCase;

    @NotNull
    private final GetQuickFiltersUseCase getQuickFiltersUseCase;

    @NotNull
    private final IsGuestOnPropertyUseCase isGuestOnPropertyUseCase;

    @NotNull
    private final LocationServicesStateUseCase locationServicesUseCase;

    @NotNull
    private final ToggleFilterUseCase toggleFilterUseCase;

    public MobileOrderHomeUseCases(@NotNull FetchHomeLocationsUseCase fetchHomeLocationsUseCase, @NotNull GetHomeListTogglesUseCase getHomeListTogglesUseCase, @NotNull GetQuickFiltersUseCase getQuickFiltersUseCase, @NotNull CompleteFiltersUseCase completeFiltersUseCase, @NotNull ToggleFilterUseCase toggleFilterUseCase, @NotNull IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, @NotNull FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase, @NotNull FilterLocationsUseCase filterLocationsUseCase, @NotNull LocationServicesStateUseCase locationServicesStateUseCase) {
        Intrinsics.checkNotNullParameter(fetchHomeLocationsUseCase, "fetchListLocationsUseCase");
        Intrinsics.checkNotNullParameter(getHomeListTogglesUseCase, "getHomeListTogglesUseCase");
        Intrinsics.checkNotNullParameter(getQuickFiltersUseCase, "getQuickFiltersUseCase");
        Intrinsics.checkNotNullParameter(completeFiltersUseCase, "completeFiltersUseCase");
        Intrinsics.checkNotNullParameter(toggleFilterUseCase, "toggleFilterUseCase");
        Intrinsics.checkNotNullParameter(isGuestOnPropertyUseCase, "isGuestOnPropertyUseCase");
        Intrinsics.checkNotNullParameter(freezeArrivalTimeWindowUseCase, "freezeArrivalTimeWindowUseCase");
        Intrinsics.checkNotNullParameter(filterLocationsUseCase, "filterLocationsUseCase");
        Intrinsics.checkNotNullParameter(locationServicesStateUseCase, "locationServicesUseCase");
        this.fetchListLocationsUseCase = fetchHomeLocationsUseCase;
        this.getHomeListTogglesUseCase = getHomeListTogglesUseCase;
        this.getQuickFiltersUseCase = getQuickFiltersUseCase;
        this.completeFiltersUseCase = completeFiltersUseCase;
        this.toggleFilterUseCase = toggleFilterUseCase;
        this.isGuestOnPropertyUseCase = isGuestOnPropertyUseCase;
        this.freezeArrivalTimeWindowUseCase = freezeArrivalTimeWindowUseCase;
        this.filterLocationsUseCase = filterLocationsUseCase;
        this.locationServicesUseCase = locationServicesStateUseCase;
    }

    public static /* synthetic */ MobileOrderHomeUseCases copy$default(MobileOrderHomeUseCases mobileOrderHomeUseCases, FetchHomeLocationsUseCase fetchHomeLocationsUseCase, GetHomeListTogglesUseCase getHomeListTogglesUseCase, GetQuickFiltersUseCase getQuickFiltersUseCase, CompleteFiltersUseCase completeFiltersUseCase, ToggleFilterUseCase toggleFilterUseCase, IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase, FilterLocationsUseCase filterLocationsUseCase, LocationServicesStateUseCase locationServicesStateUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            fetchHomeLocationsUseCase = mobileOrderHomeUseCases.fetchListLocationsUseCase;
        }
        if ((i & 2) != 0) {
            getHomeListTogglesUseCase = mobileOrderHomeUseCases.getHomeListTogglesUseCase;
        }
        if ((i & 4) != 0) {
            getQuickFiltersUseCase = mobileOrderHomeUseCases.getQuickFiltersUseCase;
        }
        if ((i & 8) != 0) {
            completeFiltersUseCase = mobileOrderHomeUseCases.completeFiltersUseCase;
        }
        if ((i & 16) != 0) {
            toggleFilterUseCase = mobileOrderHomeUseCases.toggleFilterUseCase;
        }
        if ((i & 32) != 0) {
            isGuestOnPropertyUseCase = mobileOrderHomeUseCases.isGuestOnPropertyUseCase;
        }
        if ((i & 64) != 0) {
            freezeArrivalTimeWindowUseCase = mobileOrderHomeUseCases.freezeArrivalTimeWindowUseCase;
        }
        if ((i & 128) != 0) {
            filterLocationsUseCase = mobileOrderHomeUseCases.filterLocationsUseCase;
        }
        if ((i & 256) != 0) {
            locationServicesStateUseCase = mobileOrderHomeUseCases.locationServicesUseCase;
        }
        FilterLocationsUseCase filterLocationsUseCase2 = filterLocationsUseCase;
        LocationServicesStateUseCase locationServicesStateUseCase2 = locationServicesStateUseCase;
        IsGuestOnPropertyUseCase isGuestOnPropertyUseCase2 = isGuestOnPropertyUseCase;
        FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase2 = freezeArrivalTimeWindowUseCase;
        ToggleFilterUseCase toggleFilterUseCase2 = toggleFilterUseCase;
        GetQuickFiltersUseCase getQuickFiltersUseCase2 = getQuickFiltersUseCase;
        return mobileOrderHomeUseCases.copy(fetchHomeLocationsUseCase, getHomeListTogglesUseCase, getQuickFiltersUseCase2, completeFiltersUseCase, toggleFilterUseCase2, isGuestOnPropertyUseCase2, freezeArrivalTimeWindowUseCase2, filterLocationsUseCase2, locationServicesStateUseCase2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FetchHomeLocationsUseCase getFetchListLocationsUseCase() {
        return this.fetchListLocationsUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GetHomeListTogglesUseCase getGetHomeListTogglesUseCase() {
        return this.getHomeListTogglesUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GetQuickFiltersUseCase getGetQuickFiltersUseCase() {
        return this.getQuickFiltersUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CompleteFiltersUseCase getCompleteFiltersUseCase() {
        return this.completeFiltersUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ToggleFilterUseCase getToggleFilterUseCase() {
        return this.toggleFilterUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final IsGuestOnPropertyUseCase getIsGuestOnPropertyUseCase() {
        return this.isGuestOnPropertyUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FreezeArrivalTimeWindowUseCase getFreezeArrivalTimeWindowUseCase() {
        return this.freezeArrivalTimeWindowUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FilterLocationsUseCase getFilterLocationsUseCase() {
        return this.filterLocationsUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocationServicesStateUseCase getLocationServicesUseCase() {
        return this.locationServicesUseCase;
    }

    @NotNull
    public final MobileOrderHomeUseCases copy(@NotNull FetchHomeLocationsUseCase fetchListLocationsUseCase, @NotNull GetHomeListTogglesUseCase getHomeListTogglesUseCase, @NotNull GetQuickFiltersUseCase getQuickFiltersUseCase, @NotNull CompleteFiltersUseCase completeFiltersUseCase, @NotNull ToggleFilterUseCase toggleFilterUseCase, @NotNull IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, @NotNull FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase, @NotNull FilterLocationsUseCase filterLocationsUseCase, @NotNull LocationServicesStateUseCase locationServicesUseCase) {
        Intrinsics.checkNotNullParameter(fetchListLocationsUseCase, "fetchListLocationsUseCase");
        Intrinsics.checkNotNullParameter(getHomeListTogglesUseCase, "getHomeListTogglesUseCase");
        Intrinsics.checkNotNullParameter(getQuickFiltersUseCase, "getQuickFiltersUseCase");
        Intrinsics.checkNotNullParameter(completeFiltersUseCase, "completeFiltersUseCase");
        Intrinsics.checkNotNullParameter(toggleFilterUseCase, "toggleFilterUseCase");
        Intrinsics.checkNotNullParameter(isGuestOnPropertyUseCase, "isGuestOnPropertyUseCase");
        Intrinsics.checkNotNullParameter(freezeArrivalTimeWindowUseCase, "freezeArrivalTimeWindowUseCase");
        Intrinsics.checkNotNullParameter(filterLocationsUseCase, "filterLocationsUseCase");
        Intrinsics.checkNotNullParameter(locationServicesUseCase, "locationServicesUseCase");
        return new MobileOrderHomeUseCases(fetchListLocationsUseCase, getHomeListTogglesUseCase, getQuickFiltersUseCase, completeFiltersUseCase, toggleFilterUseCase, isGuestOnPropertyUseCase, freezeArrivalTimeWindowUseCase, filterLocationsUseCase, locationServicesUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderHomeUseCases)) {
            return false;
        }
        MobileOrderHomeUseCases mobileOrderHomeUseCases = (MobileOrderHomeUseCases) other;
        return Intrinsics.areEqual(this.fetchListLocationsUseCase, mobileOrderHomeUseCases.fetchListLocationsUseCase) && Intrinsics.areEqual(this.getHomeListTogglesUseCase, mobileOrderHomeUseCases.getHomeListTogglesUseCase) && Intrinsics.areEqual(this.getQuickFiltersUseCase, mobileOrderHomeUseCases.getQuickFiltersUseCase) && Intrinsics.areEqual(this.completeFiltersUseCase, mobileOrderHomeUseCases.completeFiltersUseCase) && Intrinsics.areEqual(this.toggleFilterUseCase, mobileOrderHomeUseCases.toggleFilterUseCase) && Intrinsics.areEqual(this.isGuestOnPropertyUseCase, mobileOrderHomeUseCases.isGuestOnPropertyUseCase) && Intrinsics.areEqual(this.freezeArrivalTimeWindowUseCase, mobileOrderHomeUseCases.freezeArrivalTimeWindowUseCase) && Intrinsics.areEqual(this.filterLocationsUseCase, mobileOrderHomeUseCases.filterLocationsUseCase) && Intrinsics.areEqual(this.locationServicesUseCase, mobileOrderHomeUseCases.locationServicesUseCase);
    }

    @NotNull
    public final CompleteFiltersUseCase getCompleteFiltersUseCase() {
        return this.completeFiltersUseCase;
    }

    @NotNull
    public final FetchHomeLocationsUseCase getFetchListLocationsUseCase() {
        return this.fetchListLocationsUseCase;
    }

    @NotNull
    public final FilterLocationsUseCase getFilterLocationsUseCase() {
        return this.filterLocationsUseCase;
    }

    @NotNull
    public final FreezeArrivalTimeWindowUseCase getFreezeArrivalTimeWindowUseCase() {
        return this.freezeArrivalTimeWindowUseCase;
    }

    @NotNull
    public final GetHomeListTogglesUseCase getGetHomeListTogglesUseCase() {
        return this.getHomeListTogglesUseCase;
    }

    @NotNull
    public final GetQuickFiltersUseCase getGetQuickFiltersUseCase() {
        return this.getQuickFiltersUseCase;
    }

    @NotNull
    public final LocationServicesStateUseCase getLocationServicesUseCase() {
        return this.locationServicesUseCase;
    }

    @NotNull
    public final ToggleFilterUseCase getToggleFilterUseCase() {
        return this.toggleFilterUseCase;
    }

    public int hashCode() {
        return (((((((((((((((this.fetchListLocationsUseCase.hashCode() * 31) + this.getHomeListTogglesUseCase.hashCode()) * 31) + this.getQuickFiltersUseCase.hashCode()) * 31) + this.completeFiltersUseCase.hashCode()) * 31) + this.toggleFilterUseCase.hashCode()) * 31) + this.isGuestOnPropertyUseCase.hashCode()) * 31) + this.freezeArrivalTimeWindowUseCase.hashCode()) * 31) + this.filterLocationsUseCase.hashCode()) * 31) + this.locationServicesUseCase.hashCode();
    }

    @NotNull
    public final IsGuestOnPropertyUseCase isGuestOnPropertyUseCase() {
        return this.isGuestOnPropertyUseCase;
    }

    @NotNull
    public String toString() {
        return "MobileOrderHomeUseCases(fetchListLocationsUseCase=" + this.fetchListLocationsUseCase + ", getHomeListTogglesUseCase=" + this.getHomeListTogglesUseCase + ", getQuickFiltersUseCase=" + this.getQuickFiltersUseCase + ", completeFiltersUseCase=" + this.completeFiltersUseCase + ", toggleFilterUseCase=" + this.toggleFilterUseCase + ", isGuestOnPropertyUseCase=" + this.isGuestOnPropertyUseCase + ", freezeArrivalTimeWindowUseCase=" + this.freezeArrivalTimeWindowUseCase + ", filterLocationsUseCase=" + this.filterLocationsUseCase + ", locationServicesUseCase=" + this.locationServicesUseCase + ")";
    }
}
