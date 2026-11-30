package dt;

import com.squareup.otto.Bus;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<d> {
    private final j<ps.c> actionLocationTrackerProvider;
    private final j<Bus> busProvider;

    private e(j<ps.c> jVar, j<Bus> jVar2) {
        this.actionLocationTrackerProvider = jVar;
        this.busProvider = jVar2;
    }

    public static e a(j<ps.c> jVar, j<Bus> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(ps.c cVar, Bus bus) {
        return new d(cVar, bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((ps.c) this.actionLocationTrackerProvider.get(), (Bus) this.busProvider.get());
    }
}
