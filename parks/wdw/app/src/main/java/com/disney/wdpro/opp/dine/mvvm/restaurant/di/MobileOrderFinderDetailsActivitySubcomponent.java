package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedModule;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedSubComponent;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorModule;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorSubComponent;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateModule;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateSubComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/di/MobileOrderFinderDetailsActivitySubcomponent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "plus", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/error_state/di/ArrivalWindowErrorStateSubComponent;", "module", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/error_state/di/ArrivalWindowErrorStateModule;", "Lcom/disney/wdpro/opp/dine/atw/order_limit_reached/di/ArrivalWindowOrderLimitReachedSubComponent;", "Lcom/disney/wdpro/opp/dine/atw/order_limit_reached/di/ArrivalWindowOrderLimitReachedModule;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorModule;", "inject", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "activity", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity;", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderFinderDetailsActivitySubcomponent {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/di/MobileOrderFinderDetailsActivitySubcomponent$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "build", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/di/MobileOrderFinderDetailsActivitySubcomponent;", "navigationProvider", "provider", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        MobileOrderFinderDetailsActivitySubcomponent build();

        @NotNull
        Builder navigationProvider(@NotNull NavigationProvider provider);
    }

    void inject(@NotNull MobileOrderFinderDetailsActivity activity);

    @NotNull
    ArrivalWindowOrderLimitReachedSubComponent plus(@NotNull ArrivalWindowOrderLimitReachedModule module);

    @NotNull
    MobileOrderArrivalWindowErrorSubComponent plus(@NotNull MobileOrderArrivalWindowErrorModule module);

    @NotNull
    ArrivalWindowErrorStateSubComponent plus(@NotNull ArrivalWindowErrorStateModule module);
}
