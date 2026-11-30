package com.disney.wdpro.park;

import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class z2 implements jm0.e<com.disney.wdpro.park.settings.o> {
    private final n1 module;
    private final jm0.j<Optional<com.disney.wdpro.park.settings.a0>> optionalFlutterFragmentProvider;
    private final jm0.j<com.disney.wdpro.park.settings.b0> tripExploreConfigProvider;

    private z2(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.b0> jVar, jm0.j<Optional<com.disney.wdpro.park.settings.a0>> jVar2) {
        this.module = n1Var;
        this.tripExploreConfigProvider = jVar;
        this.optionalFlutterFragmentProvider = jVar2;
    }

    public static z2 a(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.b0> jVar, jm0.j<Optional<com.disney.wdpro.park.settings.a0>> jVar2) {
        return new z2(n1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.settings.o c(n1 n1Var, com.disney.wdpro.park.settings.b0 b0Var, Optional<com.disney.wdpro.park.settings.a0> optional) {
        return (com.disney.wdpro.park.settings.o) jm0.i.e(n1Var.k0(b0Var, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.o get() {
        return c(this.module, (com.disney.wdpro.park.settings.b0) this.tripExploreConfigProvider.get(), (Optional) this.optionalFlutterFragmentProvider.get());
    }
}
