package com.disney.wdpro.ma.view_commons.opacity;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpecToPixelTransformer;", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec$MAOpacityPixelValue;", "<init>", "()V", "transform", "spec", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "Companion", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAOpacitySpecToPixelTransformer implements MAOpacitySpecTransformer<MAOpacitySpec.MAOpacityPixelValue> {
    private static final int OPACITY_MAX_VALUE = 255;
    private static final int OPACITY_MIN_VALUE = 0;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpecTransformer
    @NotNull
    public MAOpacitySpec.MAOpacityPixelValue transform(@NotNull MAOpacitySpec spec) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (spec instanceof MAOpacitySpec.MAOpacityAlphaPercentage) {
            return new MAOpacitySpec.MAOpacityPixelValue(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(MathKt.roundToInt(((MAOpacitySpec.MAOpacityAlphaPercentage) spec).getPercentage() * OPACITY_MAX_VALUE), 0), OPACITY_MAX_VALUE));
        }
        if (spec instanceof MAOpacitySpec.MAOpacityPixelValue) {
            return (MAOpacitySpec.MAOpacityPixelValue) spec;
        }
        throw new NoWhenBranchMatchedException();
    }
}
