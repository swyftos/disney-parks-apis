package xv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<ModelMapper<ms.l, vr.a>> {
    private final jm0.j<vr.b> mapperProvider;
    private final m module;

    private o(m mVar, jm0.j<vr.b> jVar) {
        this.module = mVar;
        this.mapperProvider = jVar;
    }

    public static o a(m mVar, jm0.j<vr.b> jVar) {
        return new o(mVar, jVar);
    }

    public static ModelMapper<ms.l, vr.a> c(m mVar, vr.b bVar) {
        return (ModelMapper) jm0.i.e(mVar.b(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ms.l, vr.a> get() {
        return c(this.module, (vr.b) this.mapperProvider.get());
    }
}
