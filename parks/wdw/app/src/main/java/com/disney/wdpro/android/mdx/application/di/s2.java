package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class s2 implements jm0.e<com.disney.wdpro.park.deeplink.w> {
    private final jm0.j<com.disney.wdpro.park.deeplink.a> branchIoConfigHelperProvider;
    private final o2 module;

    private s2(o2 o2Var, jm0.j<com.disney.wdpro.park.deeplink.a> jVar) {
        this.module = o2Var;
        this.branchIoConfigHelperProvider = jVar;
    }

    public static s2 a(o2 o2Var, jm0.j<com.disney.wdpro.park.deeplink.a> jVar) {
        return new s2(o2Var, jVar);
    }

    public static com.disney.wdpro.park.deeplink.w c(o2 o2Var, com.disney.wdpro.park.deeplink.a aVar) {
        return (com.disney.wdpro.park.deeplink.w) jm0.i.e(o2Var.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.deeplink.w get() {
        return c(this.module, (com.disney.wdpro.park.deeplink.a) this.branchIoConfigHelperProvider.get());
    }
}
