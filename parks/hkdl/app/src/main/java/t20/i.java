package t20;

import dl0.j;
import js.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i implements dl0.e<h> {
    private final j<bp.a> appVersionUtilsProvider;
    private final j<z> linkToAccountRepositoryProvider;

    private i(j<bp.a> jVar, j<z> jVar2) {
        this.appVersionUtilsProvider = jVar;
        this.linkToAccountRepositoryProvider = jVar2;
    }

    public static i a(j<bp.a> jVar, j<z> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(bp.a aVar, z zVar) {
        return new h(aVar, zVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((bp.a) this.appVersionUtilsProvider.get(), (z) this.linkToAccountRepositoryProvider.get());
    }
}
