package com.disney.wdpro.ma.support.images.picasso;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.support.util.CircleCropTransform;
import com.squareup.picasso.RequestCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/images/picasso/MAPicassoRequestCreatorExtensions;", "", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MAPicassoRequestCreatorExtensions {

    /* JADX INFO: compiled from: Extensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAImageCropStrategy.values().length];
            try {
                iArr[MAImageCropStrategy.CENTER_CIRCULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAImageCropStrategy.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MAImageCropStrategy.CIRCULAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: Extensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void into(MAPicassoRequestCreatorExtensions mAPicassoRequestCreatorExtensions, RequestCreator receiver, ImageView imageView, MAImageCropStrategy cropStrategy) {
            ImageView.ScaleType scaleType;
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            int i = iArr[cropStrategy.ordinal()];
            if (i == 1 || i == 2) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
            int i2 = iArr[cropStrategy.ordinal()];
            if (i2 == 1 || i2 == 3) {
                receiver = receiver.transform(new CircleCropTransform());
            }
            receiver.into(imageView);
        }
    }
}
