package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z4 implements dl0.e<com.disney.wdpro.commons.deeplink.x> {
    private final dl0.j<d5> hkdlProfileDeepLinkNavigationProvider;
    private final v4 module;

    private z4(v4 v4Var, dl0.j<d5> jVar) {
        this.module = v4Var;
        this.hkdlProfileDeepLinkNavigationProvider = jVar;
    }

    public static z4 a(v4 v4Var, dl0.j<d5> jVar) {
        return new z4(v4Var, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.x c(v4 v4Var, d5 d5Var) {
        return (com.disney.wdpro.commons.deeplink.x) dl0.i.e(v4Var.e(d5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.x get() {
        return c(this.module, (d5) this.hkdlProfileDeepLinkNavigationProvider.get());
    }
}
