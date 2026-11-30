package vx;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final k module;

    private n(k kVar) {
        this.module = kVar;
    }

    public static n a(k kVar) {
        return new n(kVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(k kVar) {
        return (MADimensionSpecTransformer) tk0.i.e(kVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
