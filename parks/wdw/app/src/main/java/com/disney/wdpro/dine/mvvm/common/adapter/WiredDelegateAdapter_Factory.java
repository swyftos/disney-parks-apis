package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import jm0.d;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class WiredDelegateAdapter_Factory<VB extends WiredViewBinder<VT>, VT extends g> implements e<WiredDelegateAdapter<VB, VT>> {
    private final j<VB> viewBinderProvider;

    private WiredDelegateAdapter_Factory(j<VB> jVar) {
        this.viewBinderProvider = jVar;
    }

    public static <VB extends WiredViewBinder<VT>, VT extends g> WiredDelegateAdapter_Factory<VB, VT> create(j<VB> jVar) {
        return new WiredDelegateAdapter_Factory<>(jVar);
    }

    public static <VB extends WiredViewBinder<VT>, VT extends g> WiredDelegateAdapter<VB, VT> newInstance(im0.a<VB> aVar) {
        return new WiredDelegateAdapter<>(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WiredDelegateAdapter<VB, VT> m273get() {
        return newInstance(d.c(this.viewBinderProvider));
    }
}
