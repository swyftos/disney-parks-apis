package com.disney.wdpro.opp.dine.mvvm.router.presentation.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/di/MobileOrderRouterActivitySubcomponent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "inject", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "activity", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity;", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderRouterActivitySubcomponent {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/di/MobileOrderRouterActivitySubcomponent$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "build", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/di/MobileOrderRouterActivitySubcomponent;", "navigationProvider", "provider", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        MobileOrderRouterActivitySubcomponent build();

        @NotNull
        Builder navigationProvider(@NotNull NavigationProvider provider);
    }

    void inject(@NotNull MobileOrderRouterActivity activity);
}
