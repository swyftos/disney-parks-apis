package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/navigation/MobileOrderRecommendArrivalWindowNavigator;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigationProvider", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;)V", "toMenuScreen", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "params", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "isQRCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isDeepLink", "toFinderDetailPage", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "completionDeeplink", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderRecommendArrivalWindowNavigator {
    public static final int $stable = 8;

    @NotNull
    private final NavigationProvider navigationProvider;

    @Inject
    public MobileOrderRecommendArrivalWindowNavigator(@NotNull NavigationProvider navigationProvider) {
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        this.navigationProvider = navigationProvider;
    }

    public static /* synthetic */ void toMenuScreen$default(MobileOrderRecommendArrivalWindowNavigator mobileOrderRecommendArrivalWindowNavigator, ArrivalWindowErrorModel arrivalWindowErrorModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        mobileOrderRecommendArrivalWindowNavigator.toMenuScreen(arrivalWindowErrorModel, z, z2);
    }

    public final void toFinderDetailPage(@NotNull String facilityId, @NotNull String completionDeeplink) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(completionDeeplink, "completionDeeplink");
        c navigator = this.navigationProvider.getNavigator();
        if (navigator != null) {
            MobileOrderFinderDetailsActivity.Companion companion = MobileOrderFinderDetailsActivity.INSTANCE;
            Activity activityH = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            navigator.w(companion.createNavigationEntryFromArrivalWindowErrorScreen(activityH, facilityId, completionDeeplink)).withAnimations(new com.disney.wdpro.support.anim.c()).v(1101).navigate();
        }
    }

    public final void toMenuScreen(@Nullable ArrivalWindowErrorModel params, boolean isQRCode, boolean isDeepLink) {
        c navigator;
        if (params == null || (navigator = this.navigationProvider.getNavigator()) == null) {
            return;
        }
        navigator.o(OppDineActivity.createIntentNavigationToMenuList(navigator.h(), params.getFinderItem(), new FrozenArrivalWindow(params.getRequestId(), params.getRecommendedOffer()), new com.disney.wdpro.support.anim.c(), navigator.h().getClass(), params.getNowBrickSelected(), true, isQRCode, isDeepLink, params.getCompletionDeepLink()));
    }
}
