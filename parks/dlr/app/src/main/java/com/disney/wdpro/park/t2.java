package com.disney.wdpro.park;

import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class t2 implements tk0.e<com.disney.wdpro.park.settings.n> {
    private final n1 module;
    private final tk0.j<Optional<com.disney.wdpro.park.settings.y>> optionalFlutterFragmentProvider;
    private final tk0.j<com.disney.wdpro.park.settings.a0> tripExploreConfigProvider;

    private t2(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.a0> jVar, tk0.j<Optional<com.disney.wdpro.park.settings.y>> jVar2) {
        this.module = n1Var;
        this.tripExploreConfigProvider = jVar;
        this.optionalFlutterFragmentProvider = jVar2;
    }

    public static t2 a(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.a0> jVar, tk0.j<Optional<com.disney.wdpro.park.settings.y>> jVar2) {
        return new t2(n1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.settings.n c(n1 n1Var, com.disney.wdpro.park.settings.a0 a0Var, Optional<com.disney.wdpro.park.settings.y> optional) {
        return (com.disney.wdpro.park.settings.n) tk0.i.e(n1Var.e0(a0Var, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.n get() {
        return c(this.module, (com.disney.wdpro.park.settings.a0) this.tripExploreConfigProvider.get(), (Optional) this.optionalFlutterFragmentProvider.get());
    }
}
