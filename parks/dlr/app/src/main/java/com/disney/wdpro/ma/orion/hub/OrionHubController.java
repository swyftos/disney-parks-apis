package com.disney.wdpro.ma.orion.hub;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubController;", "", "setToolbarState", "", "viewModel", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel;", "state", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "setTabSelectedState", "tabType", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "setAppBarPositionOffset", "offset", "", "orion-hub_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionHubController {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setAppBarPositionOffset(@NotNull OrionHubController orionHubController, @NotNull OrionHubViewModel orionHubViewModel, int i) {
            Intrinsics.checkNotNullParameter(orionHubViewModel, "viewModel");
            OrionHubController.super.setAppBarPositionOffset(orionHubViewModel, i);
        }

        @Deprecated
        public static void setTabSelectedState(@NotNull OrionHubController orionHubController, @NotNull OrionHubViewModel orionHubViewModel, @NotNull OrionHubTabType orionHubTabType) {
            Intrinsics.checkNotNullParameter(orionHubViewModel, "viewModel");
            Intrinsics.checkNotNullParameter(orionHubTabType, "tabType");
            OrionHubController.super.setTabSelectedState(orionHubViewModel, orionHubTabType);
        }

        @Deprecated
        public static void setToolbarState(@NotNull OrionHubController orionHubController, @NotNull OrionHubViewModel orionHubViewModel, @NotNull OrionHubViewModel.OrionHubToolbarState orionHubToolbarState) {
            Intrinsics.checkNotNullParameter(orionHubViewModel, "viewModel");
            Intrinsics.checkNotNullParameter(orionHubToolbarState, "state");
            OrionHubController.super.setToolbarState(orionHubViewModel, orionHubToolbarState);
        }
    }

    default void setAppBarPositionOffset(@NotNull OrionHubViewModel viewModel, int offset) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.setAppBarPositionOffset$orion_hub_release(offset);
    }

    default void setTabSelectedState(@NotNull OrionHubViewModel viewModel, @NotNull OrionHubTabType tabType) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        viewModel.setTabSelected$orion_hub_release(tabType);
    }

    default void setToolbarState(@NotNull OrionHubViewModel viewModel, @NotNull OrionHubViewModel.OrionHubToolbarState state) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(state, "state");
        viewModel.setToolbarState$orion_hub_release(state);
    }
}
