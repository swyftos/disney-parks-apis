package ax;

/* JADX INFO: loaded from: classes32.dex */
public final class e implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c> {
    private final d module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> repoProvider;

    private e(d dVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> jVar) {
        this.module = dVar;
        this.repoProvider = jVar;
    }

    public static e a(d dVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> jVar) {
        return new e(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c c(d dVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d dVar2) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c) tk0.i.e(dVar.a(dVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d) this.repoProvider.get());
    }
}
