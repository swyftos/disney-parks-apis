package com.disney.wdpro.async_messaging.auth;

import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes33.dex */
public final class f implements jm0.e<e> {
    private final j<l0> ioDispatcherProvider;
    private final j<a> jsonWebTokenManagerProvider;

    private f(j<a> jVar, j<l0> jVar2) {
        this.jsonWebTokenManagerProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static f a(j<a> jVar, j<l0> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(a aVar, l0 l0Var) {
        return new e(aVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((a) this.jsonWebTokenManagerProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
