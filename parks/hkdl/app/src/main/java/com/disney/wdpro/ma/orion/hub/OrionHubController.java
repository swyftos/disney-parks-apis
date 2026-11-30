package com.disney.wdpro.ma.orion.hub;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubController;", "", "setToolbarState", "", "viewModel", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel;", "state", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "setTabSelectedState", "tabType", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "setAppBarPositionOffset", "offset", "", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface OrionHubController {

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setAppBarPositionOffset(OrionHubController orionHubController, OrionHubViewModel orionHubViewModel, int i) {
            Intrinsics.checkNotNullParameter(orionHubViewModel, "viewModel");
            OrionHubController.super.setAppBarPositionOffset(orionHubViewModel, i);
        }

        @Deprecated
        public static void setTabSelectedState(OrionHubController orionHubController, OrionHubViewModel orionHubViewModel, OrionHubTabType orionHubTabType) {
            Intrinsics.checkNotNullParameter(orionHubViewModel, "viewModel");
            Intrinsics.checkNotNullParameter(orionHubTabType, "tabType");
            OrionHubController.super.setTabSelectedState(orionHubViewModel, orionHubTabType);
        }

        @Deprecated
        public static void setToolbarState(OrionHubController orionHubController, OrionHubViewModel orionHubViewModel, OrionHubViewModel.OrionHubToolbarState orionHubToolbarState) {
            Intrinsics.checkNotNullParameter(orionHubViewModel, "viewModel");
            Intrinsics.checkNotNullParameter(orionHubToolbarState, "state");
            OrionHubController.super.setToolbarState(orionHubViewModel, orionHubToolbarState);
        }
    }

    default void setAppBarPositionOffset(OrionHubViewModel viewModel, int offset) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.setAppBarPositionOffset$orion_hub_release(offset);
    }

    default void setTabSelectedState(OrionHubViewModel viewModel, OrionHubTabType tabType) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        viewModel.setTabSelected$orion_hub_release(tabType);
    }

    default void setToolbarState(OrionHubViewModel viewModel, OrionHubViewModel.OrionHubToolbarState state) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(state, "state");
        viewModel.setToolbarState$orion_hub_release(state);
    }
}
