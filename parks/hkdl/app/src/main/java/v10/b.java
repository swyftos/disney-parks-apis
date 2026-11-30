package v10;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<h> branchIoEnvironmentProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<y20.u> parkLibSecretConfigProvider;

    private b(dl0.j<com.disney.wdpro.commons.n> jVar, dl0.j<h> jVar2, dl0.j<y20.u> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.branchIoEnvironmentProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
    }

    public static b a(dl0.j<com.disney.wdpro.commons.n> jVar, dl0.j<h> jVar2, dl0.j<y20.u> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(com.disney.wdpro.commons.n nVar, h hVar, y20.u uVar) {
        return new a(nVar, hVar, uVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (h) this.branchIoEnvironmentProvider.get(), (y20.u) this.parkLibSecretConfigProvider.get());
    }
}
