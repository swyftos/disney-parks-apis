package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import tk0.d;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class WiredDelegateAdapter_Factory<VB extends WiredViewBinder<VT>, VT extends g> implements e<WiredDelegateAdapter<VB, VT>> {
    private final j<VB> viewBinderProvider;

    private WiredDelegateAdapter_Factory(j<VB> jVar) {
        this.viewBinderProvider = jVar;
    }

    public static <VB extends WiredViewBinder<VT>, VT extends g> WiredDelegateAdapter_Factory<VB, VT> create(j<VB> jVar) {
        return new WiredDelegateAdapter_Factory<>(jVar);
    }

    public static <VB extends WiredViewBinder<VT>, VT extends g> WiredDelegateAdapter<VB, VT> newInstance(sk0.a<VB> aVar) {
        return new WiredDelegateAdapter<>(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WiredDelegateAdapter<VB, VT> m218get() {
        return newInstance(d.c(this.viewBinderProvider));
    }
}
