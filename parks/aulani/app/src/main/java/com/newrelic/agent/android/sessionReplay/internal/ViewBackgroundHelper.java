package com.newrelic.agent.android.sessionReplay.internal;

import android.R;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ViewBackgroundHelper {
    private static float getPixel(float f, float f2) {
        return f / f2;
    }

    public static String getBackgroundColor(View view) {
        Drawable background = view.getBackground();
        if (background == null) {
            return "";
        }
        if (view.getBackgroundTintList() != null) {
            return toRGBAHexString(view.getBackgroundTintList().getColorForState(new int[]{R.attr.state_enabled}, 0));
        }
        return getDrawableColor(background);
    }

    private static String getDrawableColor(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            String rGBAHexString = toRGBAHexString(((ColorDrawable) drawable).getColor());
            return rGBAHexString.length() > 3 ? rGBAHexString : "#FFFFFF";
        }
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            if (gradientDrawable.getColors() != null && gradientDrawable.getColors().length > 0) {
                return toRGBAHexString(gradientDrawable.getColors()[0]);
            }
            if (gradientDrawable.getColor() != null) {
                return toRGBAHexString(gradientDrawable.getColor().getDefaultColor());
            }
        } else {
            if (drawable instanceof InsetDrawable) {
                return getDrawableColor(((InsetDrawable) drawable).getDrawable());
            }
            if (drawable instanceof RippleDrawable) {
                RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                if (rippleDrawable.getNumberOfLayers() > 1) {
                    return getDrawableColor(rippleDrawable.getDrawable(1));
                }
            } else if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                if (layerDrawable.getNumberOfLayers() > 0) {
                    return getDrawableColor(layerDrawable.getDrawable(0));
                }
            } else {
                boolean z = drawable instanceof BitmapDrawable;
                return "";
            }
        }
        return "";
    }

    private static String toRGBAHexString(int i) {
        return String.format("#%02x%02x%02x%02x", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Integer.valueOf(Color.alpha(i)));
    }

    public static void getBackGroundFromDrawable(StringBuilder sb, GradientDrawable gradientDrawable, float f) {
        try {
            try {
                float[] cornerRadii = gradientDrawable.getCornerRadii();
                if (cornerRadii != null && cornerRadii.length > 0) {
                    sb.append(" border-radius: ").append(getPixel(cornerRadii[0], f)).append("px;");
                } else {
                    float pixel = getPixel(gradientDrawable.getCornerRadius(), f);
                    if (pixel > 0.0f) {
                        sb.append(" border-radius: ").append(pixel).append("px;");
                    }
                }
            } catch (Exception unused) {
            }
        } catch (NullPointerException unused2) {
            float pixel2 = getPixel(gradientDrawable.getCornerRadius(), f);
            if (pixel2 > 0.0f) {
                sb.append(" border-radius: ").append(pixel2).append("px;");
            }
        }
        Paint strokePaint = ReflectionUtils.getStrokePaint(gradientDrawable);
        if (strokePaint != null) {
            sb.append(" border:").append(getPixel(strokePaint.getStrokeWidth(), f)).append(ComposeSessionReplayConstants.CSS.PX_UNIT).append(" solid #").append(Integer.toHexString(strokePaint.getColor()).substring(2)).append(";");
        }
    }
}
