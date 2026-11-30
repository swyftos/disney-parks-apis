package com.disney.wdpro.ma.support.core.vm;

import androidx.lifecycle.r1;
import bl0.a;
import dl0.d;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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
    public MAViewModelFactory<VM> m10get() {
        return newInstance(d.b(this.viewModelLazyProvider));
    }
}
