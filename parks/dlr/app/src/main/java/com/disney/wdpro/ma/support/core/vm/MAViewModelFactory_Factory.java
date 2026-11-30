package com.disney.wdpro.ma.support.core.vm;

import androidx.lifecycle.r1;
import sk0.a;
import tk0.d;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MAViewModelFactory_Factory<VM extends r1> implements e<MAViewModelFactory<VM>> {
    private final j<VM> viewModelLazyProvider;

    private MAViewModelFactory_Factory(j<VM> jVar) {
        this.viewModelLazyProvider = jVar;
    }

    public static <VM extends r1> MAViewModelFactory_Factory<VM> create(j<VM> jVar) {
        return new MAViewModelFactory_Factory<>(jVar);
    }

    public static <VM extends r1> MAViewModelFactory<VM> newInstance(a<VM> aVar) {
        return new MAViewModelFactory<>(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAViewModelFactory<VM> m18get() {
        return newInstance(d.c(this.viewModelLazyProvider));
    }
}
