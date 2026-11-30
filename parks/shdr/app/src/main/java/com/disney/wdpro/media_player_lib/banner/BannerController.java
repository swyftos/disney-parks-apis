package com.disney.wdpro.media_player_lib.banner;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface BannerController {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final View getRealView(View controllerView) {
            Intrinsics.checkNotNullParameter(controllerView, "controllerView");
            return controllerView instanceof BaseBanner ? (View) SequencesKt.last(ViewGroupKt.getChildren((ViewGroup) controllerView)) : controllerView;
        }
    }

    default View getControllerView() {
        return null;
    }

    void onAttached(BaseBanner baseBanner);

    default void onBannerRefreshData(int i) {
    }

    default void onBannerStart() {
    }

    default void onBannerStop() {
    }

    default void onDetach() {
    }

    default void onIndicatorChanged(int i, int i2) {
    }

    default void onPageScrollStateChanged(int i) {
    }

    default void onPageScrolled(int i, float f, int i2) {
    }

    default void onPageSelected(int i) {
    }

    default void onStarCurrentBannerItem() {
    }

    default void onStopCurrentBannerItem() {
    }
}
