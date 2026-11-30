package com.disney.wdpro.support.dashboard.recommender;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"loadImage", "", "context", "Landroid/content/Context;", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "placeHolder", "", "defaultVisibility", "fitCenterCropRight", "", "(Landroid/content/Context;Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Integer;IZ)V", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderVerticalModuleDashboardCardKt {
    public static final void loadImage(@NotNull Context context, @NotNull LottieAnimationView lottieAnimationView, @Nullable ImageDefinition imageDefinition, @Nullable Integer num, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "view");
        if (imageDefinition == null) {
            lottieAnimationView.setVisibility(i);
        } else {
            lottieAnimationView.setVisibility(0);
            com.disney.wdpro.facility.flex.r.j(context, lottieAnimationView, imageDefinition, num, null, null, z, 48, null);
        }
    }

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
}
