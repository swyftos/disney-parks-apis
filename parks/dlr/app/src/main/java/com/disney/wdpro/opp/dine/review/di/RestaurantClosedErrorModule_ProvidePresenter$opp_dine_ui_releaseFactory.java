package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.review.RestaurantClosedErrorPresenter;
import com.disney.wdpro.opp.dine.review.RestaurantClosedErrorPresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class RestaurantClosedErrorModule_ProvidePresenter$opp_dine_ui_releaseFactory implements e<RestaurantClosedErrorPresenter> {
    private final j<RestaurantClosedErrorPresenterImpl> implProvider;
    private final RestaurantClosedErrorModule module;

    private RestaurantClosedErrorModule_ProvidePresenter$opp_dine_ui_releaseFactory(RestaurantClosedErrorModule restaurantClosedErrorModule, j<RestaurantClosedErrorPresenterImpl> jVar) {
        this.module = restaurantClosedErrorModule;
        this.implProvider = jVar;
    }

    public static RestaurantClosedErrorModule_ProvidePresenter$opp_dine_ui_releaseFactory create(RestaurantClosedErrorModule restaurantClosedErrorModule, j<RestaurantClosedErrorPresenterImpl> jVar) {
        return new RestaurantClosedErrorModule_ProvidePresenter$opp_dine_ui_releaseFactory(restaurantClosedErrorModule, jVar);
    }

    public static RestaurantClosedErrorPresenter providePresenter$opp_dine_ui_release(RestaurantClosedErrorModule restaurantClosedErrorModule, RestaurantClosedErrorPresenterImpl restaurantClosedErrorPresenterImpl) {
        return (RestaurantClosedErrorPresenter) i.e(restaurantClosedErrorModule.providePresenter$opp_dine_ui_release(restaurantClosedErrorPresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantClosedErrorPresenter m398get() {
        return providePresenter$opp_dine_ui_release(this.module, (RestaurantClosedErrorPresenterImpl) this.implProvider.get());
    }
}
