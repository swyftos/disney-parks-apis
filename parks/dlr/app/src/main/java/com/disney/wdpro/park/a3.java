package com.disney.wdpro.park;

import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class a3 implements tk0.e<com.disney.wdpro.park.settings.o> {
    private final n1 module;
    private final tk0.j<Optional<com.disney.wdpro.park.settings.z>> optionalFlutterFragmentProvider;
    private final tk0.j<com.disney.wdpro.park.settings.a0> tripExploreConfigProvider;

    private a3(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.a0> jVar, tk0.j<Optional<com.disney.wdpro.park.settings.z>> jVar2) {
        this.module = n1Var;
        this.tripExploreConfigProvider = jVar;
        this.optionalFlutterFragmentProvider = jVar2;
    }

    public static a3 a(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.a0> jVar, tk0.j<Optional<com.disney.wdpro.park.settings.z>> jVar2) {
        return new a3(n1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.settings.o c(n1 n1Var, com.disney.wdpro.park.settings.a0 a0Var, Optional<com.disney.wdpro.park.settings.z> optional) {
        return (com.disney.wdpro.park.settings.o) tk0.i.e(n1Var.l0(a0Var, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.o get() {
        return c(this.module, (com.disney.wdpro.park.settings.a0) this.tripExploreConfigProvider.get(), (Optional) this.optionalFlutterFragmentProvider.get());
    }
}
