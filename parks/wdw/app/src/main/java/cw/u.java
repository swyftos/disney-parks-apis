package cw;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements jm0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final o module;

    private u(o oVar) {
        this.module = oVar;
    }

    public static u a(o oVar) {
        return new u(oVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(o oVar) {
        return (MADimensionSpecTransformer) jm0.i.e(oVar.f());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
