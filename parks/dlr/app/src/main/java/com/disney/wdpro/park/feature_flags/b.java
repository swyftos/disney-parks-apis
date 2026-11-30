package com.disney.wdpro.park.feature_flags;

import kotlinx.coroutines.l0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements tk0.e<a> {
    private final j<l0> ioDispatcherProvider;
    private final j<f> mobileKeysProvider;

    private b(j<f> jVar, j<l0> jVar2) {
        this.mobileKeysProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static b a(j<f> jVar, j<l0> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(f fVar, l0 l0Var) {
        return new a(fVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((f) this.mobileKeysProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
