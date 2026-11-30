package com.disney.wdpro.fnb.commons;

import androidx.lifecycle.r1;

/* JADX INFO: loaded from: classes4.dex */
public final class l<VM extends r1> implements jm0.e<k<VM>> {
    private final jm0.j<VM> viewModelLazyProvider;

    private l(jm0.j<VM> jVar) {
        this.viewModelLazyProvider = jVar;
    }

    public static <VM extends r1> l<VM> a(jm0.j<VM> jVar) {
        return new l<>(jVar);
    }

    public static <VM extends r1> k<VM> c(im0.a<VM> aVar) {
        return new k<>(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k<VM> get() {
        return c(jm0.d.c(this.viewModelLazyProvider));
    }
}
