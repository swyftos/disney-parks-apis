package wo;

import com.squareup.otto.Bus;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final j<qo.c> actionLocationTrackerProvider;
    private final j<Bus> busProvider;

    private f(j<qo.c> jVar, j<Bus> jVar2) {
        this.actionLocationTrackerProvider = jVar;
        this.busProvider = jVar2;
    }

    public static f a(j<qo.c> jVar, j<Bus> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(qo.c cVar, Bus bus) {
        return new e(cVar, bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((qo.c) this.actionLocationTrackerProvider.get(), (Bus) this.busProvider.get());
    }
}
