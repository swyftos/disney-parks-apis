package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y implements dl0.e<com.disney.wdpro.commons.deeplink.x> {
    private final w module;
    private final dl0.j<c7> providerProvider;

    private y(w wVar, dl0.j<c7> jVar) {
        this.module = wVar;
        this.providerProvider = jVar;
    }

    public static y a(w wVar, dl0.j<c7> jVar) {
        return new y(wVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.x c(w wVar, c7 c7Var) {
        return (com.disney.wdpro.commons.deeplink.x) dl0.i.e(wVar.b(c7Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.x get() {
        return c(this.module, (c7) this.providerProvider.get());
    }
}
