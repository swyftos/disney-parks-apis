package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class s implements tk0.e<com.disney.wdpro.park.tutorial.a> {
    private final r module;

    private s(r rVar) {
        this.module = rVar;
    }

    public static s a(r rVar) {
        return new s(rVar);
    }

    public static com.disney.wdpro.park.tutorial.a c(r rVar) {
        return (com.disney.wdpro.park.tutorial.a) tk0.i.e(rVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.tutorial.a get() {
        return c(this.module);
    }
}
