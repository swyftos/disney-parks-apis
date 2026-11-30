package rw;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<com.disney.wdpro.hawkeye.domain.guest.repository.f> {
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.a> dlrNoCacheGuestRepositoryProvider;
    private final d module;

    private e(d dVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.a> jVar) {
        this.module = dVar;
        this.dlrNoCacheGuestRepositoryProvider = jVar;
    }

    public static e a(d dVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest.repository.a> jVar) {
        return new e(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.f c(d dVar, com.disney.wdpro.hawkeye.domain.guest.repository.a aVar) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.f) jm0.i.e(dVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.f get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.a) this.dlrNoCacheGuestRepositoryProvider.get());
    }
}
