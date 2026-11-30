package hv;

import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.repository.g> {
    private final j<com.disney.wdpro.hawkeye.domain.guest.repository.j> guestHubRepoProvider;
    private final b module;

    private h(b bVar, j<com.disney.wdpro.hawkeye.domain.guest.repository.j> jVar) {
        this.module = bVar;
        this.guestHubRepoProvider = jVar;
    }

    public static h a(b bVar, j<com.disney.wdpro.hawkeye.domain.guest.repository.j> jVar) {
        return new h(bVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.g c(b bVar, com.disney.wdpro.hawkeye.domain.guest.repository.j jVar) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.g) i.e(bVar.f(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.g get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.j) this.guestHubRepoProvider.get());
    }
}
