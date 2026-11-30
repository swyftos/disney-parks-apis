package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<qt.m> facilityUIManagerProvider;
    private final dl0.j<gu.p> fdsFacilityAvailabilityCheckerProvider;
    private final d module;

    private o(d dVar, dl0.j<qt.m> jVar, dl0.j<gu.p> jVar2) {
        this.module = dVar;
        this.facilityUIManagerProvider = jVar;
        this.fdsFacilityAvailabilityCheckerProvider = jVar2;
    }

    public static o a(d dVar, dl0.j<qt.m> jVar, dl0.j<gu.p> jVar2) {
        return new o(dVar, jVar, jVar2);
    }

    public static androidx.lifecycle.r1 c(d dVar, qt.m mVar, gu.p pVar) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.l(mVar, pVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (qt.m) this.facilityUIManagerProvider.get(), (gu.p) this.fdsFacilityAvailabilityCheckerProvider.get());
    }
}
