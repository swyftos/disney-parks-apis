package com.disney.wdpro.park;

import java.util.Set;

/* JADX INFO: loaded from: classes22.dex */
public final class b3 implements jm0.e<com.disney.wdpro.park.deeplink.a0> {
    private final jm0.j<Set<com.disney.wdpro.commons.deeplink.w>> interceptorsProvider;

    private b3(jm0.j<Set<com.disney.wdpro.commons.deeplink.w>> jVar) {
        this.interceptorsProvider = jVar;
    }

    public static b3 a(jm0.j<Set<com.disney.wdpro.commons.deeplink.w>> jVar) {
        return new b3(jVar);
    }

    public static com.disney.wdpro.park.deeplink.a0 c(Set<com.disney.wdpro.commons.deeplink.w> set) {
        return (com.disney.wdpro.park.deeplink.a0) jm0.i.e(n1.m0(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.deeplink.a0 get() {
        return c((Set) this.interceptorsProvider.get());
    }
}
