package com.disney.wdpro.ma.support.images.views.scaling;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.views.scaling.strategies.MAProportionalImageHeightScalingStrategy;
import com.disney.wdpro.ma.support.images.views.scaling.strategies.MAProportionalImageWidthScalingStrategy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageViewDependencyProvider;", MMEConstants.EMPTY, "scalingStrategy", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView$ImageScalingStrategy;", "<init>", "(Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView$ImageScalingStrategy;)V", "inject", MMEConstants.EMPTY, "proportionalScalingImageView", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAProportionalScalingImageViewDependencyProvider {
    private final MAProportionalScalingImageView.ImageScalingStrategy scalingStrategy;

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAProportionalScalingImageView.ImageScalingStrategy.values().length];
            try {
                iArr[MAProportionalScalingImageView.ImageScalingStrategy.SCALE_HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAProportionalScalingImageView.ImageScalingStrategy.SCALE_WIDTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MAProportionalScalingImageViewDependencyProvider(MAProportionalScalingImageView.ImageScalingStrategy imageScalingStrategy) {
        Intrinsics.checkNotNullParameter(imageScalingStrategy, "scalingStrategy");
        this.scalingStrategy = imageScalingStrategy;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void inject(MAProportionalScalingImageView proportionalScalingImageView) throws NoWhenBranchMatchedException {
        MAProportionalImageSizeScalingStrategy mAProportionalImageHeightScalingStrategy;
        Intrinsics.checkNotNullParameter(proportionalScalingImageView, "proportionalScalingImageView");
        int i = WhenMappings.$EnumSwitchMapping$0[this.scalingStrategy.ordinal()];
        if (i == 1) {
            mAProportionalImageHeightScalingStrategy = new MAProportionalImageHeightScalingStrategy();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mAProportionalImageHeightScalingStrategy = new MAProportionalImageWidthScalingStrategy();
        }
        proportionalScalingImageView.setImageSizeScalingStrategy$ma_images_release(mAProportionalImageHeightScalingStrategy);
    }
}
