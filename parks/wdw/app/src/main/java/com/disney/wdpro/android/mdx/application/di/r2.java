package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class r2 implements jm0.e<com.disney.wdpro.park.deeplink.v> {
    private final jm0.j<com.disney.wdpro.park.deeplink.f> branchIoDeepLinkProcessorProvider;
    private final o2 module;

    private r2(o2 o2Var, jm0.j<com.disney.wdpro.park.deeplink.f> jVar) {
        this.module = o2Var;
        this.branchIoDeepLinkProcessorProvider = jVar;
    }

    public static r2 a(o2 o2Var, jm0.j<com.disney.wdpro.park.deeplink.f> jVar) {
        return new r2(o2Var, jVar);
    }

    public static com.disney.wdpro.park.deeplink.v c(o2 o2Var, com.disney.wdpro.park.deeplink.f fVar) {
        return (com.disney.wdpro.park.deeplink.v) jm0.i.e(o2Var.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.deeplink.v get() {
        return c(this.module, (com.disney.wdpro.park.deeplink.f) this.branchIoDeepLinkProcessorProvider.get());
    }
}
