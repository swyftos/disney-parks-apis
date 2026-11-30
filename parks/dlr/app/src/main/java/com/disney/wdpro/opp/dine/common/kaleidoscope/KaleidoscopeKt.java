package com.disney.wdpro.opp.dine.common.kaleidoscope;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setAnimationFromUrl", "", "Lcom/airbnb/lottie/LottieAnimationView;", "url", "", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class KaleidoscopeKt {
    public static final void setAnimationFromUrl(@NotNull LottieAnimationView lottieAnimationView, @NotNull String str) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Kaleidoscope.load(str).into(lottieAnimationView);
    }
}
