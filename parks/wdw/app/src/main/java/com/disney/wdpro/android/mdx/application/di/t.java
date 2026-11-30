package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class t implements jm0.e<com.disney.wdpro.park.o6> {
    private final d module;
    private final jm0.j<com.disney.wdpro.park.p6> profileParksImplProvider;

    private t(d dVar, jm0.j<com.disney.wdpro.park.p6> jVar) {
        this.module = dVar;
        this.profileParksImplProvider = jVar;
    }

    public static t a(d dVar, jm0.j<com.disney.wdpro.park.p6> jVar) {
        return new t(dVar, jVar);
    }

    public static com.disney.wdpro.park.o6 c(d dVar, com.disney.wdpro.park.p6 p6Var) {
        return (com.disney.wdpro.park.o6) jm0.i.e(dVar.p(p6Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.o6 get() {
        return c(this.module, (com.disney.wdpro.park.p6) this.profileParksImplProvider.get());
    }
}
