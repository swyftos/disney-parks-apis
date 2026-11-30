package com.disney.wdpro.media_player_lib.banner.page_transformer;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DepthPageTransformer implements ViewPager2.PageTransformer {
    private final float minScale;

    public DepthPageTransformer(float f) {
        this.minScale = f;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        int width = page.getWidth();
        if (f < -1.0f) {
            page.setAlpha(0.0f);
            return;
        }
        if (f <= 0.0f) {
            page.setAlpha(1.0f);
            page.setTranslationX(0.0f);
            page.setTranslationZ(0.0f);
            page.setScaleX(1.0f);
            page.setScaleY(1.0f);
            return;
        }
        if (f > 1.0f) {
            page.setAlpha(0.0f);
            return;
        }
        float f2 = 1;
        page.setAlpha(f2 - f);
        page.setTranslationX(width * (-f));
        page.setTranslationZ(-1.0f);
        float f3 = this.minScale;
        float fAbs = f3 + ((f2 - f3) * (f2 - Math.abs(f)));
        page.setScaleX(fAbs);
        page.setScaleY(fAbs);
    }
}
