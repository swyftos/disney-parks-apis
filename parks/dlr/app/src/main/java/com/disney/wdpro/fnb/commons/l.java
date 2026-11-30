package com.disney.wdpro.fnb.commons;

import androidx.lifecycle.r1;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class l<VM extends r1> implements tk0.e<k<VM>> {
    private final tk0.j<VM> viewModelLazyProvider;

    private l(tk0.j<VM> jVar) {
        this.viewModelLazyProvider = jVar;
    }

    public static <VM extends r1> l<VM> a(tk0.j<VM> jVar) {
        return new l<>(jVar);
    }

    public static <VM extends r1> k<VM> c(sk0.a<VM> aVar) {
        return new k<>(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k<VM> get() {
        return c(tk0.d.c(this.viewModelLazyProvider));
    }
}
