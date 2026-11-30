package com.disney.wdpro.dinecheckin.dine.adapter.da;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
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
    public WiredDelegateAdapter<VB, VT> m138get() {
        return newInstance(tk0.d.c(this.viewBinderProvider));
    }
}
