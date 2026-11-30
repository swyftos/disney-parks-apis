package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<e> {
    private final dl0.j<au.l> facilityDetailScreenConfigsWrapperProvider;

    private f(dl0.j<au.l> jVar) {
        this.facilityDetailScreenConfigsWrapperProvider = jVar;
    }

    public static f a(dl0.j<au.l> jVar) {
        return new f(jVar);
    }

    public static e c(au.l lVar) {
        return new e(lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((au.l) this.facilityDetailScreenConfigsWrapperProvider.get());
    }
}
