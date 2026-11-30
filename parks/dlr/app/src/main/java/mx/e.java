package mx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.repository.g> {
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.j> guestHubRepoProvider;
    private final d module;

    private e(d dVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.j> jVar) {
        this.module = dVar;
        this.guestHubRepoProvider = jVar;
    }

    public static e a(d dVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.j> jVar) {
        return new e(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.g c(d dVar, com.disney.wdpro.hawkeye.domain.guest.repository.j jVar) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.g) tk0.i.e(dVar.a(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.g get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.j) this.guestHubRepoProvider.get());
    }
}
