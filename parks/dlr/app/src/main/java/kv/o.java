package kv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<ModelMapper<yr.l, hr.a>> {
    private final tk0.j<hr.b> mapperProvider;
    private final m module;

    private o(m mVar, tk0.j<hr.b> jVar) {
        this.module = mVar;
        this.mapperProvider = jVar;
    }

    public static o a(m mVar, tk0.j<hr.b> jVar) {
        return new o(mVar, jVar);
    }

    public static ModelMapper<yr.l, hr.a> c(m mVar, hr.b bVar) {
        return (ModelMapper) tk0.i.e(mVar.b(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.l, hr.a> get() {
        return c(this.module, (hr.b) this.mapperProvider.get());
    }
}
