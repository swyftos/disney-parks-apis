package com.disney.wdpro.support.util;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$font;
import com.disney.wdpro.support.R$string;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ViewUtil {
    private static CrashHelper crashHelper;
    private static Paint peptasiaPaint;

    private ViewUtil() {
        throw new IllegalStateException("Utility class");
    }

    public static void setIdToView(View view) {
        view.setId(View.generateViewId());
    }

    public static void setTextAppearance(TextView textView, int resId) {
        textView.setTextAppearance(resId);
    }

    public static void setBorder(Context context, View view, int widthId, int colorId, int radiusId) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(widthId);
        int color = ContextCompat.getColor(context, colorId);
        int color2 = ContextCompat.getColor(context, R$color.white);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(dimensionPixelOffset, color);
        gradientDrawable.setColor(color2);
        if (radiusId != -1) {
            gradientDrawable.setCornerRadius(context.getResources().getDimension(radiusId));
        }
        view.setBackground(gradientDrawable);
    }

    public static int getRealHeight(View view) {
        if (view == null) {
            return -2;
        }
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    public static Spanned getHtmlText(String text) {
        Spanned spannedFromHtml = Html.fromHtml(text, 0);
        return (Spanned) spannedFromHtml.subSequence(0, spannedFromHtml.toString().trim().length());
    }

    public static String toStringHtml(Spanned text) {
        return Html.toHtml(text, 0);
    }

    public static String getHyperlinkAnnouncementAccessibility(Context context, CharSequence contentDescription) {
        try {
            return toStringHtml(new SpannableString(contentDescription)).replaceAll(context.getString(R$string.accessibility_html_link_regex), GlueTextUtilKt.asGlueText(context.getString(R$string.accessibility_announce_hyperlink)));
        } catch (Exception e) {
            CrashHelper crashHelper2 = crashHelper;
            if (crashHelper2 != null) {
                crashHelper2.recordHandledException(new HyperlinkAnnouncementException("Error building hyperlink announcement: " + e.getMessage()));
            }
            return contentDescription.toString();
        }
    }

    public static int convertDpToPixel(float dp, Context context) {
        return (int) TypedValue.applyDimension(1, dp, context.getResources().getDisplayMetrics());
    }

    public static int getScreenWidth(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x;
    }

    public static float dpToPixels(int dp, Context context) {
        return TypedValue.applyDimension(1, dp, context.getResources().getDisplayMetrics());
    }

    public static int computeImageHeightInDPBasedOnScreenWidth(Context context, float aspectRatio) {
        return Math.round((getScreenWidth(context) / context.getResources().getDisplayMetrics().density) / aspectRatio);
    }

    public static String peptasiaIconFromHex(Context context, String hexValue, int defaultIcon) {
        if (hexValue == null || hexValue.trim().isEmpty()) {
            hexValue = context.getResources().getString(defaultIcon);
        }
        return isValidHex(hexValue) ? peptasiaIconFromUnicodeString(context, new String(Character.toChars(Integer.valueOf(hexValue, 16).intValue())), defaultIcon) : hexValue;
    }

    public static String peptasiaIconFromUnicodeString(Context context, String value, int defaultIcon) {
        try {
            return Boolean.TRUE.equals(Boolean.valueOf(isPeptasiaIconValid(context, value).booleanValue() ^ true)) ? context.getResources().getString(defaultIcon) : value;
        } catch (Exception unused) {
            return context.getResources().getString(defaultIcon);
        }
    }

    public static String convertIconString(String iconText) {
        return Character.toString((char) Integer.parseInt(iconText, 16));
    }

    public static int computeEffectiveColor(Context context, int resColor, String hexColor, int defaultColor) {
        if (resColor != 0) {
            return ContextCompat.getColor(context, resColor);
        }
        try {
            if (hexColor != null) {
                return Color.parseColor("#" + hexColor);
            }
            return ContextCompat.getColor(context, defaultColor);
        } catch (Exception unused) {
            return ContextCompat.getColor(context, defaultColor);
        }
    }

    public static int computeEffectiveColor(Context context, String hexColor, int defaultColor) {
        return computeEffectiveColor(context, 0, hexColor, defaultColor);
    }

    private static Boolean isPeptasiaIconValid(Context context, String peptasiaIcon) {
        synchronized (ViewUtil.class) {
            try {
                if (peptasiaPaint == null) {
                    Paint paint = new Paint();
                    peptasiaPaint = paint;
                    paint.setTypeface(ResourcesCompat.getFont(context, R$font.peptasia));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(peptasiaPaint.hasGlyph(peptasiaIcon));
    }

    private static boolean isValidHex(String string) {
        if (string == null || string.isEmpty()) {
            return false;
        }
        return string.matches("^0[xX][0-9a-fA-F]+$|^[0-9a-fA-F]+$");
    }
}
