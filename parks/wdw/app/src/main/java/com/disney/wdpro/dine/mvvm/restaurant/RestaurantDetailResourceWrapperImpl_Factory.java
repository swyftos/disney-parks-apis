package com.disney.wdpro.dine.mvvm.restaurant;

import android.content.Context;
import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: classes33.dex */
public final class RestaurantDetailResourceWrapperImpl_Factory implements jm0.e<RestaurantDetailResourceWrapperImpl> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<x> timeProvider;

    private RestaurantDetailResourceWrapperImpl_Factory(jm0.j<Context> jVar, jm0.j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static RestaurantDetailResourceWrapperImpl_Factory create(jm0.j<Context> jVar, jm0.j<x> jVar2) {
        return new RestaurantDetailResourceWrapperImpl_Factory(jVar, jVar2);
    }

    public static RestaurantDetailResourceWrapperImpl newInstance(Context context, x xVar) {
        return new RestaurantDetailResourceWrapperImpl(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantDetailResourceWrapperImpl m514get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
