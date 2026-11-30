package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.BookingFlowNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivityModule_ProvideRestaurantDetailNavigator$dine_ui_releaseFactory implements e<RestaurantDetailNavigator> {
    private final j<BookingFlowNavigator> bookingFlowNavigatorProvider;
    private final DineSearchActivityModule module;

    private DineSearchActivityModule_ProvideRestaurantDetailNavigator$dine_ui_releaseFactory(DineSearchActivityModule dineSearchActivityModule, j<BookingFlowNavigator> jVar) {
        this.module = dineSearchActivityModule;
        this.bookingFlowNavigatorProvider = jVar;
    }

    public static DineSearchActivityModule_ProvideRestaurantDetailNavigator$dine_ui_releaseFactory create(DineSearchActivityModule dineSearchActivityModule, j<BookingFlowNavigator> jVar) {
        return new DineSearchActivityModule_ProvideRestaurantDetailNavigator$dine_ui_releaseFactory(dineSearchActivityModule, jVar);
    }

    public static RestaurantDetailNavigator provideRestaurantDetailNavigator$dine_ui_release(DineSearchActivityModule dineSearchActivityModule, BookingFlowNavigator bookingFlowNavigator) {
        return (RestaurantDetailNavigator) i.e(dineSearchActivityModule.provideRestaurantDetailNavigator$dine_ui_release(bookingFlowNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantDetailNavigator m196get() {
        return provideRestaurantDetailNavigator$dine_ui_release(this.module, (BookingFlowNavigator) this.bookingFlowNavigatorProvider.get());
    }
}
