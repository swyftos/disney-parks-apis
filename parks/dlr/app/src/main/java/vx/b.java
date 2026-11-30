package vx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.repository.e> {
    private final a module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.h> repositoryProvider;

    private b(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.h> jVar) {
        this.module = aVar;
        this.repositoryProvider = jVar;
    }

    public static b a(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.h> jVar) {
        return new b(aVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.e c(a aVar, com.disney.wdpro.hawkeye.domain.guest.repository.h hVar) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.e) tk0.i.e(aVar.a(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.e get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.h) this.repositoryProvider.get());
    }
}
