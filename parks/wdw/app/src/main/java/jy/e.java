package jy;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<com.disney.wdpro.hawkeye.domain.guest.repository.b> {
    private final a module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.c> repoProvider;

    private e(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.c> jVar) {
        this.module = aVar;
        this.repoProvider = jVar;
    }

    public static e a(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.c> jVar) {
        return new e(aVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.b c(a aVar, com.disney.wdpro.hawkeye.domain.guest.repository.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.b) jm0.i.e(aVar.d(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.b get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.c) this.repoProvider.get());
    }
}
