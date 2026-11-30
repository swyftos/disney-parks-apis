package com.disney.wdpro.recommender.ui.lottie;

import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DEFAULT_LOTTIE_PATH", "", "loadLottieOrDefault", "", "Lcom/airbnb/lottie/LottieAnimationView;", "url", "autoPlay", "", "recommender-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class KaleidoscopeMenuExtKt {

    @NotNull
    private static final String DEFAULT_LOTTIE_PATH = "lottie_anim/tab_menu_default.json";

    public static final void loadLottieOrDefault(@NotNull LottieAnimationView lottieAnimationView, @Nullable String str, boolean z) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        if (str == null || str.length() <= 0) {
            lottieAnimationView.setAnimation(DEFAULT_LOTTIE_PATH);
        } else {
            Kaleidoscope.load(str).setAutoPlay(z).into(lottieAnimationView);
        }
    }

    public static /* synthetic */ void loadLottieOrDefault$default(LottieAnimationView lottieAnimationView, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        loadLottieOrDefault(lottieAnimationView, str, z);
    }
}
