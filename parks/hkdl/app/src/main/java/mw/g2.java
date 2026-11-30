package mw;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class g2 implements dl0.e<f2> {
    private final dl0.j<u> itineraryCacheDaoProvider;

    private g2(dl0.j<u> jVar) {
        this.itineraryCacheDaoProvider = jVar;
    }

    public static g2 a(dl0.j<u> jVar) {
        return new g2(jVar);
    }

    public static f2 c(u uVar) {
        return new f2(uVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f2 get() {
        return c((u) this.itineraryCacheDaoProvider.get());
    }
}
