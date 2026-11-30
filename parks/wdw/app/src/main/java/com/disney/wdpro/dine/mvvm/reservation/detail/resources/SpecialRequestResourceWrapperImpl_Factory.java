package com.disney.wdpro.dine.mvvm.reservation.detail.resources;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SpecialRequestResourceWrapperImpl_Factory implements e<SpecialRequestResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private SpecialRequestResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static SpecialRequestResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new SpecialRequestResourceWrapperImpl_Factory(jVar);
    }

    public static SpecialRequestResourceWrapperImpl newInstance(Context context) {
        return new SpecialRequestResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestResourceWrapperImpl m505get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
