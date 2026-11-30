package com.disney.wdpro.mmdp.common.viewmodel;

import androidx.lifecycle.r1;
import im0.a;
import jm0.d;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class ViewModelFactory_Factory<VM extends r1> implements e<ViewModelFactory<VM>> {
    private final j<VM> viewModelLazyProvider;

    private ViewModelFactory_Factory(j<VM> jVar) {
        this.viewModelLazyProvider = jVar;
    }

    public static <VM extends r1> ViewModelFactory_Factory<VM> create(j<VM> jVar) {
        return new ViewModelFactory_Factory<>(jVar);
    }

    public static <VM extends r1> ViewModelFactory<VM> newInstance(a<VM> aVar) {
        return new ViewModelFactory<>(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewModelFactory<VM> m66get() {
        return newInstance(d.c(this.viewModelLazyProvider));
    }
}
