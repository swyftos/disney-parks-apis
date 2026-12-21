package com.disney.wdpro.ma.support.images.peptasia;

import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawableCircularCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawableCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawableNoneStrategy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAFontDrawableCropStrategyFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/images/peptasia/MAFontDrawableCropStrategyFactory;", "", "()V", "createFontDrawableCropStrategy", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "imageCropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAFontDrawableCropStrategyFactory {

    /* JADX INFO: compiled from: MAFontDrawableCropStrategyFactory.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAImageCropStrategy.values().length];
            try {
                iArr[MAImageCropStrategy.CIRCULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MAFontDrawableCropStrategyFactory() {
    }

    public final MAFontDrawableCropStrategy createFontDrawableCropStrategy(MAImageCropStrategy imageCropStrategy) {
        Intrinsics.checkNotNullParameter(imageCropStrategy, "imageCropStrategy");
        if (WhenMappings.$EnumSwitchMapping$0[imageCropStrategy.ordinal()] == 1) {
            return new MAFontDrawableCircularCropStrategy();
        }
        return new MAFontDrawableNoneStrategy();
    }
}
