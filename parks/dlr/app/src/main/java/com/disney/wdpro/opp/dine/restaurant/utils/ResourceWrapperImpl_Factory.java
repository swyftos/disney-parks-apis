package com.disney.wdpro.opp.dine.restaurant.utils;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ResourceWrapperImpl_Factory implements e<ResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private ResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new ResourceWrapperImpl_Factory(jVar);
    }

    public static ResourceWrapperImpl newInstance(Context context) {
        return new ResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResourceWrapperImpl m370get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
