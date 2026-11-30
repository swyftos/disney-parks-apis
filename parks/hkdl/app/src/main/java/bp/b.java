package bp;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private b(dl0.j<com.disney.wdpro.commons.n> jVar) {
        this.parkAppConfigurationProvider = jVar;
    }

    public static b a(dl0.j<com.disney.wdpro.commons.n> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.commons.n nVar) {
        return new a(nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
