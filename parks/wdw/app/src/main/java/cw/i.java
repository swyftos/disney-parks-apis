package cw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<ModelMapper<os.a.a, bs.b>> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final e module;

    private i(e eVar, jm0.j<com.disney.wdpro.analytics.o> jVar) {
        this.module = eVar;
        this.crashHelperProvider = jVar;
    }

    public static i a(e eVar, jm0.j<com.disney.wdpro.analytics.o> jVar) {
        return new i(eVar, jVar);
    }

    public static ModelMapper<os.a.a, bs.b> c(e eVar, com.disney.wdpro.analytics.o oVar) {
        return (ModelMapper) jm0.i.e(eVar.d(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<os.a.a, bs.b> get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
