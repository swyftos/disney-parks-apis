package com.disney.wdpro.opp.dine.mvvm.menu.presentation.lottie;

import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DEFAULT_LOTTIE_PATH", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loadLottieOrDefault", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/airbnb/lottie/LottieAnimationView;", "url", "listener", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class KaleidoscopeMenuExtKt {

    @NotNull
    private static final String DEFAULT_LOTTIE_PATH = "lottie_anim/opp_menu_default.json";

    public static final void loadLottieOrDefault(@NotNull LottieAnimationView lottieAnimationView, @Nullable String str, @Nullable Kaleidoscope.Listener listener) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        if (str != null && str.length() > 0) {
            Kaleidoscope.load(str).setPlaceholder(new Kaleidoscope.LottiePlaceholder(DEFAULT_LOTTIE_PATH, false, 0, 6, (DefaultConstructorMarker) null)).listener(listener).into(lottieAnimationView);
            return;
        }
        lottieAnimationView.setAnimation(DEFAULT_LOTTIE_PATH);
        if (listener != null) {
            listener.onError(str);
        }
    }

    public static /* synthetic */ void loadLottieOrDefault$default(LottieAnimationView lottieAnimationView, String str, Kaleidoscope.Listener listener, int i, Object obj) {
        if ((i & 2) != 0) {
            listener = null;
        }
        loadLottieOrDefault(lottieAnimationView, str, listener);
    }
}
