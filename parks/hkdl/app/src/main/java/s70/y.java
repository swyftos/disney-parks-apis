package s70;

import dl0.e;
import dl0.i;
import dl0.j;
import y20.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class y implements e<i0> {
    private final t module;
    private final j<z> tripExploreOmnibusConfigProvider;

    private y(t tVar, j<z> jVar) {
        this.module = tVar;
        this.tripExploreOmnibusConfigProvider = jVar;
    }

    public static y a(t tVar, j<z> jVar) {
        return new y(tVar, jVar);
    }

    public static i0 c(t tVar, z zVar) {
        return (i0) i.e(tVar.e(zVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 get() {
        return c(this.module, (z) this.tripExploreOmnibusConfigProvider.get());
    }
}
