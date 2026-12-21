package com.disney.wdpro.ma.view_commons.dimension;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: MADimensionToPixelTransformer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "()V", "transform", "context", "Landroid/content/Context;", "spec", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MADimensionToPixelTransformer implements MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer
    public MADimensionSpec.MADimensionInPx transform(Context context, MADimensionSpec spec) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Resources resources = context.getApplicationContext().getResources();
        if (spec instanceof MADimensionSpec.MADimensionInDp) {
            return new MADimensionSpec.MADimensionInPx(MathKt.roundToInt(TypedValue.applyDimension(1, ((MADimensionSpec.MADimensionInDp) spec).getDp(), resources.getDisplayMetrics())));
        }
        if (spec instanceof MADimensionSpec.MADimensionInPx) {
            return (MADimensionSpec.MADimensionInPx) spec;
        }
        if (spec instanceof MADimensionSpec.MADimensionRes) {
            return new MADimensionSpec.MADimensionInPx(MathKt.roundToInt(resources.getDimension(((MADimensionSpec.MADimensionRes) spec).getRef())));
        }
        throw new NoWhenBranchMatchedException();
    }
}
