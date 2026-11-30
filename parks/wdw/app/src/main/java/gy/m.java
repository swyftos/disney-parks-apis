package gy;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final j module;

    private m(j jVar) {
        this.module = jVar;
    }

    public static m a(j jVar) {
        return new m(jVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c(j jVar) {
        return (MADimensionSpecTransformer) jm0.i.e(jVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> get() {
        return c(this.module);
    }
}
