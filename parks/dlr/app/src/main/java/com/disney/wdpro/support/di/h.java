package com.disney.wdpro.support.di;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class h implements tk0.e<com.disney.wdpro.support.permissions.a0> {
    private final c module;

    private h(c cVar) {
        this.module = cVar;
    }

    public static h a(c cVar) {
        return new h(cVar);
    }

    public static com.disney.wdpro.support.permissions.a0 c(c cVar) {
        return (com.disney.wdpro.support.permissions.a0) tk0.i.e(cVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.permissions.a0 get() {
        return c(this.module);
    }
}
