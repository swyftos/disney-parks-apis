package com.disney.wdpro.park;

import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class s2 implements jm0.e<com.disney.wdpro.park.settings.n> {
    private final n1 module;
    private final jm0.j<Optional<com.disney.wdpro.park.settings.z>> optionalFlutterFragmentProvider;
    private final jm0.j<com.disney.wdpro.park.settings.b0> tripExploreConfigProvider;

    private s2(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.b0> jVar, jm0.j<Optional<com.disney.wdpro.park.settings.z>> jVar2) {
        this.module = n1Var;
        this.tripExploreConfigProvider = jVar;
        this.optionalFlutterFragmentProvider = jVar2;
    }

    public static s2 a(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.b0> jVar, jm0.j<Optional<com.disney.wdpro.park.settings.z>> jVar2) {
        return new s2(n1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.settings.n c(n1 n1Var, com.disney.wdpro.park.settings.b0 b0Var, Optional<com.disney.wdpro.park.settings.z> optional) {
        return (com.disney.wdpro.park.settings.n) jm0.i.e(n1Var.d0(b0Var, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.n get() {
        return c(this.module, (com.disney.wdpro.park.settings.b0) this.tripExploreConfigProvider.get(), (Optional) this.optionalFlutterFragmentProvider.get());
    }
}
