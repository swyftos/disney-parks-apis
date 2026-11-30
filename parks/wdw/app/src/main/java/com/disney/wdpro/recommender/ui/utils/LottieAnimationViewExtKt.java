package com.disney.wdpro.recommender.ui.utils;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"setFullProgress", "", "Lcom/airbnb/lottie/LottieAnimationView;", "setInitialProgress", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LottieAnimationViewExtKt {
    public static final void setFullProgress(@NotNull LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setProgress(1.0f);
    }

    public static final void setInitialProgress(@NotNull LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setProgress(0.0f);
    }
}
