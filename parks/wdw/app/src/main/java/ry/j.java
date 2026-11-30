package ry;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final e module;

    private j(e eVar) {
        this.module = eVar;
    }

    public static j a(e eVar) {
        return new j(eVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(e eVar) {
        return (MADimensionSpecTransformer) jm0.i.e(eVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
