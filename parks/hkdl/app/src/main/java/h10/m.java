package h10;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m implements dl0.e<l> {
    private final dl0.j<zo.b> screenReporterProvider;

    private m(dl0.j<zo.b> jVar) {
        this.screenReporterProvider = jVar;
    }

    public static m a(dl0.j<zo.b> jVar) {
        return new m(jVar);
    }

    public static l c(zo.b bVar) {
        return new l(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((zo.b) this.screenReporterProvider.get());
    }
}
