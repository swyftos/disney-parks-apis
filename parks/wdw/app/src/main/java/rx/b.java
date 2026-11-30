package rx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.i;
import ms.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<ModelMapper<c0, js.a>> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static ModelMapper<c0, js.a> c(a aVar) {
        return (ModelMapper) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<c0, js.a> get() {
        return c(this.module);
    }
}
