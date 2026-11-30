package gu;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q implements dl0.e<p> {
    private final dl0.j<hu.a> availabilitySourceProvider;

    private q(dl0.j<hu.a> jVar) {
        this.availabilitySourceProvider = jVar;
    }

    public static q a(dl0.j<hu.a> jVar) {
        return new q(jVar);
    }

    public static p c(hu.a aVar) {
        return new p(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((hu.a) this.availabilitySourceProvider.get());
    }
}
