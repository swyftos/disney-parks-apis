package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f0 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<qt.g> calendarSchedulesFacilityManagerProvider;
    private final d module;

    private f0(d dVar, dl0.j<qt.g> jVar) {
        this.module = dVar;
        this.calendarSchedulesFacilityManagerProvider = jVar;
    }

    public static f0 a(d dVar, dl0.j<qt.g> jVar) {
        return new f0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, qt.g gVar) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.C(gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (qt.g) this.calendarSchedulesFacilityManagerProvider.get());
    }
}
