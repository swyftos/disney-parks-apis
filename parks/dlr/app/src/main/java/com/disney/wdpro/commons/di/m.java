package com.disney.wdpro.commons.di;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<u1.c> {
    private final tk0.j<Map<Class<? extends r1>, Provider<r1>>> providersProvider;

    private m(tk0.j<Map<Class<? extends r1>, Provider<r1>>> jVar) {
        this.providersProvider = jVar;
    }

    public static m a(tk0.j<Map<Class<? extends r1>, Provider<r1>>> jVar) {
        return new m(jVar);
    }

    public static u1.c c(Map<Class<? extends r1>, Provider<r1>> map) {
        return (u1.c) tk0.i.e(c.j(map));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u1.c get() {
        return c((Map) this.providersProvider.get());
    }
}
