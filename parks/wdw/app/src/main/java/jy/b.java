package jy;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<com.disney.wdpro.hawkeye.domain.guest.repository.e> {
    private final a module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.h> repositoryProvider;

    private b(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.h> jVar) {
        this.module = aVar;
        this.repositoryProvider = jVar;
    }

    public static b a(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.h> jVar) {
        return new b(aVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.e c(a aVar, com.disney.wdpro.hawkeye.domain.guest.repository.h hVar) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.e) jm0.i.e(aVar.a(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.e get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.h) this.repositoryProvider.get());
    }
}
