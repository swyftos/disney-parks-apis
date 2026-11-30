package v10;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class z implements dl0.e<y> {
    private final dl0.j<List<u>> parkLocationsProvider;

    private z(dl0.j<List<u>> jVar) {
        this.parkLocationsProvider = jVar;
    }

    public static z a(dl0.j<List<u>> jVar) {
        return new z(jVar);
    }

    public static y c(List<u> list) {
        return new y(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((List) this.parkLocationsProvider.get());
    }
}
