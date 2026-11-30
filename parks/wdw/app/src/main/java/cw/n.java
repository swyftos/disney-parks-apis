package cw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<ModelMapper<su.w, List<ft.a>>> {
    private final jm0.j<et.a> mapperProvider;
    private final k module;

    private n(k kVar, jm0.j<et.a> jVar) {
        this.module = kVar;
        this.mapperProvider = jVar;
    }

    public static n a(k kVar, jm0.j<et.a> jVar) {
        return new n(kVar, jVar);
    }

    public static ModelMapper<su.w, List<ft.a>> c(k kVar, et.a aVar) {
        return (ModelMapper) jm0.i.e(kVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<su.w, List<ft.a>> get() {
        return c(this.module, (et.a) this.mapperProvider.get());
    }
}
