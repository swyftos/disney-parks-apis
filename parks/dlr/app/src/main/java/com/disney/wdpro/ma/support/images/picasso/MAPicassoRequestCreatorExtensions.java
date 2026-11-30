package com.disney.wdpro.ma.support.images.picasso;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.support.util.f;
import com.squareup.picasso.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/images/picasso/MAPicassoRequestCreatorExtensions;", "", "Lcom/squareup/picasso/c0;", "Landroid/widget/ImageView;", "imageView", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", "", "into", "(Lcom/squareup/picasso/c0;Landroid/widget/ImageView;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)V", "ma-images_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAPicassoRequestCreatorExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void into(@NotNull MAPicassoRequestCreatorExtensions mAPicassoRequestCreatorExtensions, @NotNull c0 c0Var, @NotNull ImageView imageView, @NotNull MAImageCropStrategy mAImageCropStrategy) {
            Intrinsics.checkNotNullParameter(c0Var, "$receiver");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
            MAPicassoRequestCreatorExtensions.super.into(c0Var, imageView, mAImageCropStrategy);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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

    default void into(@NotNull c0 c0Var, @NotNull ImageView imageView, @NotNull MAImageCropStrategy mAImageCropStrategy) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[mAImageCropStrategy.ordinal()];
        imageView.setScaleType((i == 1 || i == 2) ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER);
        int i2 = iArr[mAImageCropStrategy.ordinal()];
        if (i2 == 1 || i2 == 3) {
            c0Var = c0Var.u(new f());
        }
        c0Var.j(imageView);
    }
}
