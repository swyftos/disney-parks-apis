package kv;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import jm0.i;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements jm0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(a aVar) {
        return (MADimensionSpecTransformer) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
