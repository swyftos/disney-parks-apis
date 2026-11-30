package qy;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final g module;

    private j(g gVar) {
        this.module = gVar;
    }

    public static j a(g gVar) {
        return new j(gVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(g gVar) {
        return (MADimensionSpecTransformer) jm0.i.e(gVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
