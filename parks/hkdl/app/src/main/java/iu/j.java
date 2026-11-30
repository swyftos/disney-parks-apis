package iu;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<us.d> facilityFetcherProvider;
    private final dl0.j<us.l> schedulesFetcherProvider;
    private final dl0.j<us.n> waitTimesFetcherProvider;

    private j(dl0.j<us.d> jVar, dl0.j<us.n> jVar2, dl0.j<us.l> jVar3) {
        this.facilityFetcherProvider = jVar;
        this.waitTimesFetcherProvider = jVar2;
        this.schedulesFetcherProvider = jVar3;
    }

    public static j a(dl0.j<us.d> jVar, dl0.j<us.n> jVar2, dl0.j<us.l> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(us.d dVar, us.n nVar, us.l lVar) {
        return new i(dVar, nVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((us.d) this.facilityFetcherProvider.get(), (us.n) this.waitTimesFetcherProvider.get(), (us.l) this.schedulesFetcherProvider.get());
    }
}
