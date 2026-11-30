package us;

import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements dl0.e<d> {
    private final dl0.j<l0> backgroundDispatcherProvider;
    private final dl0.j<Bus> busProvider;
    private final dl0.j<qt.m> facilityManagerProvider;

    private g(dl0.j<qt.m> jVar, dl0.j<Bus> jVar2, dl0.j<l0> jVar3) {
        this.facilityManagerProvider = jVar;
        this.busProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
    }

    public static g a(dl0.j<qt.m> jVar, dl0.j<Bus> jVar2, dl0.j<l0> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static d c(qt.m mVar, Bus bus, l0 l0Var) {
        return new d(mVar, bus, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((qt.m) this.facilityManagerProvider.get(), (Bus) this.busProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
