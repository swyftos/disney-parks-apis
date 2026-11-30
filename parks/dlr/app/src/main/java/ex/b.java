package ex;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.i;
import yr.c0;

/* JADX INFO: loaded from: classes32.dex */
public final class b implements tk0.e<ModelMapper<c0, vr.a>> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static ModelMapper<c0, vr.a> c(a aVar) {
        return (ModelMapper) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<c0, vr.a> get() {
        return c(this.module);
    }
}
