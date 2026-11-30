package iv;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements e<a> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<hr.b<lr.a>> configurationRepositoryProvider;
    private final j<dt.a> secretSettingsProvider;

    private b(j<hr.b<lr.a>> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<dt.a> jVar3) {
        this.configurationRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.secretSettingsProvider = jVar3;
    }

    public static b a(j<hr.b<lr.a>> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<dt.a> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(hr.b<lr.a> bVar, com.disney.wdpro.commons.utils.a aVar, dt.a aVar2) {
        return new a(bVar, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((hr.b) this.configurationRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (dt.a) this.secretSettingsProvider.get());
    }
}
