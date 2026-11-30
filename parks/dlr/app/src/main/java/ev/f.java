package ev;

/* JADX INFO: loaded from: classes31.dex */
public final class f implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.db.d> {
    private final c module;

    private f(c cVar) {
        this.module = cVar;
    }

    public static f a(c cVar) {
        return new f(cVar);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.db.d c(c cVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.db.d) tk0.i.e(cVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.db.d get() {
        return c(this.module);
    }
}
