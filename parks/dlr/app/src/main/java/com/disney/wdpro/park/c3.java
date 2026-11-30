package com.disney.wdpro.park;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c3 implements tk0.e<com.disney.wdpro.park.deeplink.a0> {
    private final tk0.j<Set<com.disney.wdpro.commons.deeplink.v>> interceptorsProvider;

    private c3(tk0.j<Set<com.disney.wdpro.commons.deeplink.v>> jVar) {
        this.interceptorsProvider = jVar;
    }

    public static c3 a(tk0.j<Set<com.disney.wdpro.commons.deeplink.v>> jVar) {
        return new c3(jVar);
    }

    public static com.disney.wdpro.park.deeplink.a0 c(Set<com.disney.wdpro.commons.deeplink.v> set) {
        return (com.disney.wdpro.park.deeplink.a0) tk0.i.e(n1.n0(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.deeplink.a0 get() {
        return c((Set) this.interceptorsProvider.get());
    }
}
