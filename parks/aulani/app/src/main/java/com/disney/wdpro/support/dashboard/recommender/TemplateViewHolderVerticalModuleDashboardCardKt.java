package com.disney.wdpro.support.dashboard.recommender;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"loadImage", "", "context", "Landroid/content/Context;", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "placeHolder", "", "defaultVisibility", "fitCenterCropRight", "", "(Landroid/content/Context;Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Integer;IZ)V", "disney-support-lib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderVerticalModuleDashboardCardKt {
    public static /* synthetic */ void loadImage$default(Context context, LottieAnimationView lottieAnimationView, ImageDefinition imageDefinition, Integer num, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i2 & 16) != 0) {
            i = 8;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            z = false;
        }
        loadImage(context, lottieAnimationView, imageDefinition, num2, i3, z);
    }

    public static final void loadImage(Context context, LottieAnimationView lottieAnimationView, ImageDefinition imageDefinition, Integer num, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "view");
        if (imageDefinition != null) {
            lottieAnimationView.setVisibility(0);
            ImageUtils.loadImage$default(context, lottieAnimationView, imageDefinition, num, (Drawable) null, (ImageCallback) null, z, 48, (Object) null);
        } else {
            lottieAnimationView.setVisibility(i);
        }
    }
}
