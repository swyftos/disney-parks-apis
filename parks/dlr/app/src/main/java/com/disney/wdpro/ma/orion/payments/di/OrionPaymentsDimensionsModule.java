package com.disney.wdpro.ma.orion.payments.di;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0006J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/di/OrionPaymentsDimensionsModule;", MAAnalyticsSList.EMPTY, "<init>", "()V", "provideDpToPixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "provideDpToPixelDimensionTransformer$orion_payments_release", "provideSpecTransformerToPixel", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "transformer", "provideSpecTransformerToPixel$orion_payments_release", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentsDimensionsModule {
    @NotNull
    public final MADimensionToPixelTransformer provideDpToPixelDimensionTransformer$orion_payments_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideSpecTransformerToPixel$orion_payments_release(@NotNull MADimensionToPixelTransformer transformer) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        return transformer;
    }
}
