package ho;

import com.squareup.otto.Bus;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f implements tk0.e<e> {
    private final j<ao.c> actionLocationTrackerProvider;
    private final j<Bus> busProvider;

    private f(j<ao.c> jVar, j<Bus> jVar2) {
        this.actionLocationTrackerProvider = jVar;
        this.busProvider = jVar2;
    }

    public static f a(j<ao.c> jVar, j<Bus> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(ao.c cVar, Bus bus) {
        return new e(cVar, bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((ao.c) this.actionLocationTrackerProvider.get(), (Bus) this.busProvider.get());
    }
}
