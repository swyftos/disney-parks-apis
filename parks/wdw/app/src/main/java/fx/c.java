package fx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import ms.x;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<ModelMapper<x, is.a>> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static ModelMapper<x, is.a> c(a aVar) {
        return (ModelMapper) jm0.i.e(aVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<x, is.a> get() {
        return c(this.module);
    }
}
