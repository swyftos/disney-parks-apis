package pv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c0 implements dl0.e<b0> {
    private final dl0.j<zo.b> screenReporterProvider;

    private c0(dl0.j<zo.b> jVar) {
        this.screenReporterProvider = jVar;
    }

    public static c0 a(dl0.j<zo.b> jVar) {
        return new c0(jVar);
    }

    public static b0 c(zo.b bVar) {
        return new b0(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((zo.b) this.screenReporterProvider.get());
    }
}
