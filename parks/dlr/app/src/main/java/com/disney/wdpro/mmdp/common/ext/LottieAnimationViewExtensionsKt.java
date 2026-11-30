package com.disney.wdpro.mmdp.common.ext;

import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationRepeatMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"setRepeatCountBasedOnMode", "", "Lcom/airbnb/lottie/LottieAnimationView;", "repeatMode", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LottieAnimationViewExtensionsKt {
    public static final void setRepeatCountBasedOnMode(@NotNull LottieAnimationView lottieAnimationView, @NotNull MmdpAnimationRepeatMode mmdpAnimationRepeatMode) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(mmdpAnimationRepeatMode, "repeatMode");
        lottieAnimationView.setRepeatCount(mmdpAnimationRepeatMode == MmdpAnimationRepeatMode.ONCE ? 0 : -1);
    }
}
