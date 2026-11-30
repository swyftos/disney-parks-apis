package pv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<ModelMapper<as.a.a, nr.b>> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final e module;

    private i(e eVar, tk0.j<com.disney.wdpro.analytics.o> jVar) {
        this.module = eVar;
        this.crashHelperProvider = jVar;
    }

    public static i a(e eVar, tk0.j<com.disney.wdpro.analytics.o> jVar) {
        return new i(eVar, jVar);
    }

    public static ModelMapper<as.a.a, nr.b> c(e eVar, com.disney.wdpro.analytics.o oVar) {
        return (ModelMapper) tk0.i.e(eVar.d(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<as.a.a, nr.b> get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
