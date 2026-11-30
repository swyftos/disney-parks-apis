package nx;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c> {
    private final d module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> repoProvider;

    private e(d dVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> jVar) {
        this.module = dVar;
        this.repoProvider = jVar;
    }

    public static e a(d dVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> jVar) {
        return new e(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c c(d dVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d dVar2) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c) jm0.i.e(dVar.a(dVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d) this.repoProvider.get());
    }
}
