package com.disney.wdpro.ma.support.images.peptasia;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawableCircularCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawableCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawableNoneStrategy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/images/peptasia/MAFontDrawableCropStrategyFactory;", MMEConstants.EMPTY, "<init>", "()V", "createFontDrawableCropStrategy", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "imageCropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAFontDrawableCropStrategyFactory {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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
        return WhenMappings.$EnumSwitchMapping$0[imageCropStrategy.ordinal()] == 1 ? new MAFontDrawableCircularCropStrategy() : new MAFontDrawableNoneStrategy();
    }
}
