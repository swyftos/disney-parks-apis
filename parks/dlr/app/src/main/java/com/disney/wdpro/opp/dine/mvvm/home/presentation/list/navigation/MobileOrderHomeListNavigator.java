package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.FreezeArrivalTimeWindowResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.MobileOrderHomeListErrorFragment;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/navigation/MobileOrderHomeListNavigator;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "navigationProvider", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/FreezeArrivalTimeWindowResponse;", WasabiAnalyticsHelper.KEY_RESULT, "Lro/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isDeeplink", "isQrCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toMenuScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/FreezeArrivalTimeWindowResponse;Lro/x;ZZ)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", "toGetDirections", "(Ljava/lang/String;)V", "toOrderLimitReachedFragment", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "params", "toArrivalWindowErrorScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeListNavigator {
    public static final int $stable = 8;

    @NotNull
    private final y0 facilityConfig;

    @NotNull
    private final NavigationProvider navigationProvider;

    @Inject
    public MobileOrderHomeListNavigator(@NotNull NavigationProvider navigationProvider, @NotNull y0 y0Var) {
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        this.navigationProvider = navigationProvider;
        this.facilityConfig = y0Var;
    }

    public final void toArrivalWindowErrorScreen(@NotNull ArrivalWindowErrorModel params) {
        Intrinsics.checkNotNullParameter(params, "params");
        c navigator = this.navigationProvider.getNavigator();
        if (navigator != null) {
            navigator.o(MobileOrderArrivalWindowErrorFragment.Companion.createNavigationEntry$default(MobileOrderArrivalWindowErrorFragment.INSTANCE, params, false, false, 2, null));
        }
    }

    public final void toGetDirections(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        c navigator = this.navigationProvider.getNavigator();
        if (navigator == null) {
            return;
        }
        this.facilityConfig.getWayfindingFacilityConfig().a();
        navigator.h();
        throw null;
    }

    public final void toMenuScreen(@NotNull FreezeArrivalTimeWindowResponse result, @NotNull x finderItem, boolean isDeeplink, boolean isQrCode) {
        Intrinsics.checkNotNullParameter(result, WasabiAnalyticsHelper.KEY_RESULT);
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        c navigator = this.navigationProvider.getNavigator();
        if (navigator != null) {
            Activity activityH = navigator.h();
            FreezeArrivalWindowResponseModel successfulResponseModel = result.getSuccessfulResponseModel();
            String requestId = successfulResponseModel != null ? successfulResponseModel.getRequestId() : null;
            FreezeArrivalWindowResponseModel successfulResponseModel2 = result.getSuccessfulResponseModel();
            navigator.o(OppDineActivity.createIntentNavigationToMenuList(activityH, finderItem, new FrozenArrivalWindow(requestId, successfulResponseModel2 != null ? successfulResponseModel2.getOffer() : null), new com.disney.wdpro.support.anim.c(), MobileOrderHomeActivity.class, true, true, result.isNowTimeBrickSelected(), isQrCode, isDeeplink));
        }
    }

    public final void toOrderLimitReachedFragment() {
        c navigator = this.navigationProvider.getNavigator();
        if (navigator != null) {
            navigator.o(MobileOrderHomeListErrorFragment.INSTANCE.createNavigationEntry());
        }
    }
}
