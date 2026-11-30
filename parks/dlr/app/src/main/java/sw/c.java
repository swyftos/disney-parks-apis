package sw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import yr.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<ModelMapper<x, ur.a>> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static ModelMapper<x, ur.a> c(a aVar) {
        return (ModelMapper) tk0.i.e(aVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<x, ur.a> get() {
        return c(this.module);
    }
}
