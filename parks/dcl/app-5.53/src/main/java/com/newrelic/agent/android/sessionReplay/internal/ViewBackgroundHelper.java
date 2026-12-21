package com.newrelic.agent.android.sessionReplay.internal;

import android.R;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
            return toRGBAHexString(((ColorDrawable) drawable).getColor());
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
            }
        }
        return "";
    }

    private static String toRGBAHexString(int i) {
        return String.format("#%02x%02x%02x%02x", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Integer.valueOf(Color.alpha(i)));
    }

    public static void getBackGroundFromDrawable(StringBuilder sb, GradientDrawable gradientDrawable, float f) {
        float[] cornerRadii = gradientDrawable.getCornerRadii();
        if (cornerRadii != null) {
            sb.append(" border-radius: ");
            sb.append(getPixel(cornerRadii[0], f));
            sb.append("px;");
        } else {
            float pixel = getPixel(gradientDrawable.getCornerRadius(), f);
            if (pixel > 0.0f) {
                sb.append(" border-radius: ");
                sb.append(pixel);
                sb.append("px;");
            }
        }
        Paint strokePaint = getStrokePaint(gradientDrawable);
        if (strokePaint != null) {
            sb.append(" border:");
            sb.append(getPixel(strokePaint.getStrokeWidth(), f));
            sb.append("px");
            sb.append(" solid #");
            sb.append(Integer.toHexString(strokePaint.getColor()).substring(2));
            sb.append(";");
        }
    }

    public static Paint getFillPaint(GradientDrawable gradientDrawable) {
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mFillPaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Paint getStrokePaint(GradientDrawable gradientDrawable) {
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mStrokePaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }
}
