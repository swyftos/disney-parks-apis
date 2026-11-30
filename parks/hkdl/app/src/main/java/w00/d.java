package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements dl0.e<com.disney.wdpro.commons.deeplink.x> {
    private final c module;
    private final dl0.j<n> providerProvider;

    private d(c cVar, dl0.j<n> jVar) {
        this.module = cVar;
        this.providerProvider = jVar;
    }

    public static d a(c cVar, dl0.j<n> jVar) {
        return new d(cVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.x c(c cVar, n nVar) {
        return (com.disney.wdpro.commons.deeplink.x) dl0.i.e(cVar.a(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.x get() {
        return c(this.module, (n) this.providerProvider.get());
    }
}
