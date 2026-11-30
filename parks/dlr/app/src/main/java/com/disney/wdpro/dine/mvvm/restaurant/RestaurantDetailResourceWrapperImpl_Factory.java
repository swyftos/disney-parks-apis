package com.disney.wdpro.dine.mvvm.restaurant;

import android.content.Context;
import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class RestaurantDetailResourceWrapperImpl_Factory implements tk0.e<RestaurantDetailResourceWrapperImpl> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<x> timeProvider;

    private RestaurantDetailResourceWrapperImpl_Factory(tk0.j<Context> jVar, tk0.j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static RestaurantDetailResourceWrapperImpl_Factory create(tk0.j<Context> jVar, tk0.j<x> jVar2) {
        return new RestaurantDetailResourceWrapperImpl_Factory(jVar, jVar2);
    }

    public static RestaurantDetailResourceWrapperImpl newInstance(Context context, x xVar) {
        return new RestaurantDetailResourceWrapperImpl(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantDetailResourceWrapperImpl m439get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
