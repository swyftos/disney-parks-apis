package xv;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final d module;

    private i(d dVar) {
        this.module = dVar;
    }

    public static i a(d dVar) {
        return new i(dVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(d dVar) {
        return (MADimensionSpecTransformer) tk0.i.e(dVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
