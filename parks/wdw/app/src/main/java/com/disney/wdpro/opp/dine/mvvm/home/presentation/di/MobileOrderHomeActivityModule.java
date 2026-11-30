package com.disney.wdpro.opp.dine.mvvm.home.presentation.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.CompleteFiltersUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FilterLocationsUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FreezeArrivalTimeWindowUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.GetHomeListTogglesUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.GetQuickFiltersUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.IsGuestOnPropertyUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationServicesStateUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationServicesStateUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.ToggleFilterUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtilsImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007JP\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001dH\u0007¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/di/MobileOrderHomeActivityModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideLocationServicesUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/LocationServicesStateUseCase;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/LocationServicesStateUseCaseImpl;", "provideHomeUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "fetchListLocationsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "getHomeListTogglesUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetHomeListTogglesUseCase;", "getQuickFiltersUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase;", "completeFiltersUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/CompleteFiltersUseCase;", "toggleFilterUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/ToggleFilterUseCase;", "isGuestOnPropertyUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;", "freezeArrivalTimeWindowUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FreezeArrivalTimeWindowUseCase;", "filterLocationsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "locationServicesStateUseCase", "provideAnalyticsUtils", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtilsImpl;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeActivityModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderHomeAnalyticsUtils provideAnalyticsUtils(@NotNull MobileOrderHomeAnalyticsUtilsImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderHomeUseCases provideHomeUseCases(@NotNull FetchHomeLocationsUseCase fetchListLocationsUseCase, @NotNull GetHomeListTogglesUseCase getHomeListTogglesUseCase, @NotNull GetQuickFiltersUseCase getQuickFiltersUseCase, @NotNull CompleteFiltersUseCase completeFiltersUseCase, @NotNull ToggleFilterUseCase toggleFilterUseCase, @NotNull IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, @NotNull FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase, @NotNull FilterLocationsUseCase filterLocationsUseCase, @NotNull LocationServicesStateUseCase locationServicesStateUseCase) {
        Intrinsics.checkNotNullParameter(fetchListLocationsUseCase, "fetchListLocationsUseCase");
        Intrinsics.checkNotNullParameter(getHomeListTogglesUseCase, "getHomeListTogglesUseCase");
        Intrinsics.checkNotNullParameter(getQuickFiltersUseCase, "getQuickFiltersUseCase");
        Intrinsics.checkNotNullParameter(completeFiltersUseCase, "completeFiltersUseCase");
        Intrinsics.checkNotNullParameter(toggleFilterUseCase, "toggleFilterUseCase");
        Intrinsics.checkNotNullParameter(isGuestOnPropertyUseCase, "isGuestOnPropertyUseCase");
        Intrinsics.checkNotNullParameter(freezeArrivalTimeWindowUseCase, "freezeArrivalTimeWindowUseCase");
        Intrinsics.checkNotNullParameter(filterLocationsUseCase, "filterLocationsUseCase");
        Intrinsics.checkNotNullParameter(locationServicesStateUseCase, "locationServicesStateUseCase");
        return new MobileOrderHomeUseCases(fetchListLocationsUseCase, getHomeListTogglesUseCase, getQuickFiltersUseCase, completeFiltersUseCase, toggleFilterUseCase, isGuestOnPropertyUseCase, freezeArrivalTimeWindowUseCase, filterLocationsUseCase, locationServicesStateUseCase);
    }

    @NotNull
    public final LocationServicesStateUseCase provideLocationServicesUseCase(@NotNull LocationServicesStateUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
