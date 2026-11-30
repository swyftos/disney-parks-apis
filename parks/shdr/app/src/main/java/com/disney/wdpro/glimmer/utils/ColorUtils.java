package com.disney.wdpro.glimmer.utils;

import android.content.res.Resources;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.widget.TextView;
import com.disney.wdpro.glimmer.R$color;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ColorUtils {
    public static final ColorUtils INSTANCE = new ColorUtils();

    private ColorUtils() {
    }

    public final void setTextViewStyles(TextView textView, float[] positions) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(positions, "positions");
        Resources resources = textView.getContext().getResources();
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().measureText(textView.getText().toString()) * 1.0f, 0.0f, new int[]{resources.getColor(R$color.star_tips_color_1, null), resources.getColor(R$color.star_tips_color_2, null), resources.getColor(R$color.star_tips_color_3, null), resources.getColor(R$color.star_tips_color_1, null)}, positions, Shader.TileMode.CLAMP));
        textView.invalidate();
    }
}
