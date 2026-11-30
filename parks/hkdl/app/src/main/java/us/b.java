package us;

import au.a0;
import java.util.List;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<l0> backgroundDispatcherProvider;
    private final dl0.j<qt.m> facilityManagerProvider;
    private final dl0.j<List<a0>> propertiesProvider;

    private b(dl0.j<qt.m> jVar, dl0.j<List<a0>> jVar2, dl0.j<l0> jVar3) {
        this.facilityManagerProvider = jVar;
        this.propertiesProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
    }

    public static b a(dl0.j<qt.m> jVar, dl0.j<List<a0>> jVar2, dl0.j<l0> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(qt.m mVar, List<a0> list, l0 l0Var) {
        return new a(mVar, list, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((qt.m) this.facilityManagerProvider.get(), (List) this.propertiesProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
