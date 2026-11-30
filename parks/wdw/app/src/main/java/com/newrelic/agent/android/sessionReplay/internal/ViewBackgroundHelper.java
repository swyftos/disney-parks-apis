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
import com.disney.wdpro.friendsservices.utils.Constants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public class ViewBackgroundHelper {
    public static void getBackGroundFromDrawable(StringBuilder sb, GradientDrawable gradientDrawable, float f) {
        try {
            try {
                float[] cornerRadii = gradientDrawable.getCornerRadii();
                if (cornerRadii == null || cornerRadii.length <= 0) {
                    float pixel = getPixel(gradientDrawable.getCornerRadius(), f);
                    if (pixel > 0.0f) {
                        sb.append(" border-radius: ");
                        sb.append(pixel);
                        sb.append("px;");
                    }
                } else {
                    sb.append(" border-radius: ");
                    sb.append(getPixel(cornerRadii[0], f));
                    sb.append("px;");
                }
            } catch (Exception unused) {
            }
        } catch (NullPointerException unused2) {
            float pixel2 = getPixel(gradientDrawable.getCornerRadius(), f);
            if (pixel2 > 0.0f) {
                sb.append(" border-radius: ");
                sb.append(pixel2);
                sb.append("px;");
            }
        }
        Paint strokePaint = ReflectionUtils.getStrokePaint(gradientDrawable);
        if (strokePaint != null) {
            String str = String.format("%06x", Integer.valueOf(strokePaint.getColor() & 16777215));
            sb.append(" border:");
            sb.append(getPixel(strokePaint.getStrokeWidth(), f));
            sb.append(ComposeSessionReplayConstants.CSS.PX_UNIT);
            sb.append(" solid #");
            sb.append(str);
            sb.append(Constants.SEMICOLON_STRING);
        }
    }

    public static String getBackgroundColor(View view) {
        Drawable background = view.getBackground();
        if (background == null) {
            return "";
        }
        return view.getBackgroundTintList() != null ? toRGBAHexString(view.getBackgroundTintList().getColorForState(new int[]{R.attr.state_enabled}, 0)) : getDrawableColor(background);
    }

    private static String getDrawableColor(Drawable drawable) {
        Integer reactNativeBackgroundColor = ReflectionUtils.getReactNativeBackgroundColor(drawable);
        if (reactNativeBackgroundColor != null) {
            return toRGBAHexString(reactNativeBackgroundColor.intValue());
        }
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
                for (int i = 0; i < layerDrawable.getNumberOfLayers(); i++) {
                    Drawable drawable2 = layerDrawable.getDrawable(i);
                    if (drawable2 != null) {
                        String drawableColor = getDrawableColor(drawable2);
                        if (!drawableColor.isEmpty()) {
                            return drawableColor;
                        }
                    }
                }
            }
        }
        return "";
    }

    private static float getPixel(float f, float f2) {
        return f / f2;
    }

    private static String toRGBAHexString(int i) {
        return String.format("#%02x%02x%02x", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Integer.valueOf(Color.alpha(i)));
    }
}
