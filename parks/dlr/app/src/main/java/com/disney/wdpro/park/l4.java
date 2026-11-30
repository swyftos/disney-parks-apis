package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l4 implements tk0.e<com.disney.wdpro.park.contentsquare.k> {
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.contentsquare.i> screenNameMappingsProvider;

    private l4(n1 n1Var, tk0.j<com.disney.wdpro.park.contentsquare.i> jVar) {
        this.module = n1Var;
        this.screenNameMappingsProvider = jVar;
    }

    public static l4 a(n1 n1Var, tk0.j<com.disney.wdpro.park.contentsquare.i> jVar) {
        return new l4(n1Var, jVar);
    }

    public static com.disney.wdpro.park.contentsquare.k c(n1 n1Var, com.disney.wdpro.park.contentsquare.i iVar) {
        return (com.disney.wdpro.park.contentsquare.k) tk0.i.e(n1Var.W0(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.contentsquare.k get() {
        return c(this.module, (com.disney.wdpro.park.contentsquare.i) this.screenNameMappingsProvider.get());
    }
}
