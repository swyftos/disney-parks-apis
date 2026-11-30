package com.disney.wdpro.ma.orion.pam.payments.di;

import android.content.Context;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/di/OrionPamDimensionsModule;", "", "<init>", "()V", "provideDpToPixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "context", "Landroid/content/Context;", "provideDpToPixelDimensionTransformer$orion_pam_payments_release", "provideSpecTransformerToPixel", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "transformer", "provideSpecTransformerToPixel$orion_pam_payments_release", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamDimensionsModule {
    public static final int $stable = 0;

    @NotNull
    public final MADimensionToPixelTransformer provideDpToPixelDimensionTransformer$orion_pam_payments_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideSpecTransformerToPixel$orion_pam_payments_release(@NotNull MADimensionToPixelTransformer transformer) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        return transformer;
    }
}
