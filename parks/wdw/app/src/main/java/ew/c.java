package ew;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.i;
import jm0.j;
import ms.s;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<ModelMapper<s, wr.a>> {
    private final j<fs.a> manageScreenContentMapperProvider;
    private final a module;

    private c(a aVar, j<fs.a> jVar) {
        this.module = aVar;
        this.manageScreenContentMapperProvider = jVar;
    }

    public static c a(a aVar, j<fs.a> jVar) {
        return new c(aVar, jVar);
    }

    public static ModelMapper<s, wr.a> c(a aVar, fs.a aVar2) {
        return (ModelMapper) i.e(aVar.b(aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<s, wr.a> get() {
        return c(this.module, (fs.a) this.manageScreenContentMapperProvider.get());
    }
}
