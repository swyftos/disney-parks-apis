package nx;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final f module;

    private i(f fVar) {
        this.module = fVar;
    }

    public static i a(f fVar) {
        return new i(fVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(f fVar) {
        return (MADimensionSpecTransformer) jm0.i.e(fVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
