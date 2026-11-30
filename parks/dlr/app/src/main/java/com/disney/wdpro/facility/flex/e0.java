package com.disney.wdpro.facility.flex;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.d;
import androidx.core.content.a;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.m;
import h70.c;
import h70.f;
import h70.l;
import l4.h;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class e0 {
    public static final float ALPHA_HIDDEN = 0.0f;
    public static final float ALPHA_VISIBLE = 1.0f;
    public static final int HERO_IMAGE_HEIGHT_RATIO = 9;
    public static final int HERO_IMAGE_WIDTH_RATIO = 16;
    public static final int NULL_RESOURCE_ID = 0;
    private static o crashHelper;
    private static Paint peptasiaPaint;

    private e0() {
        throw new IllegalStateException("Utility class");
    }

    public static int a(Context context, int i, String str, int i2) {
        if (i != 0) {
            return a.getColor(context, i);
        }
        try {
            if (str == null) {
                return a.getColor(context, i2);
            }
            return Color.parseColor("#" + str);
        } catch (Exception unused) {
            return a.getColor(context, i2);
        }
    }

    public static int b(Context context, String str, int i) {
        return a(context, 0, str, i);
    }

    public static int c(Context context, float f) {
        return Math.round((m(context) / context.getResources().getDisplayMetrics().density) / f);
    }

    public static int d(float f, Context context) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static String e(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        return Character.toString((char) Integer.parseInt(str, 16));
    }

    public static float f(int i, Context context) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static d g(Context context) {
        if (context instanceof d) {
            return (d) context;
        }
        if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof d) {
                return contextWrapper.getBaseContext();
            }
        }
        throw new IllegalArgumentException("The context should be the Context from an activity");
    }

    public static Drawable h(Context context, int i) {
        return context.getResources().getDrawable(i, null);
    }

    public static GradientDrawable i(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (i2 != -1) {
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(i3), a.getColor(context, i2));
        }
        if (i != -1) {
            gradientDrawable.setColor(a.getColor(context, i));
        }
        return gradientDrawable;
    }

    public static Spanned j(String str) {
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        return (Spanned) spannedFromHtml.subSequence(0, spannedFromHtml.toString().trim().length());
    }

    public static String k(Context context, CharSequence charSequence) {
        try {
            return x(new SpannableString(charSequence)).replaceAll(context.getString(l.accessibility_html_link_regex), m.a(context.getString(l.accessibility_announce_hyperlink)));
        } catch (Exception e) {
            o oVar = crashHelper;
            if (oVar != null) {
                oVar.recordHandledException(new n("Error building hyperlink announcement: " + e.getMessage()));
            }
            return charSequence.toString();
        }
    }

    public static int l(View view) {
        if (view == null) {
            return -2;
        }
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    public static int m(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x;
    }

    private static Boolean n(Context context, String str) {
        synchronized (e0.class) {
            try {
                if (peptasiaPaint == null) {
                    Paint paint = new Paint();
                    peptasiaPaint = paint;
                    paint.setTypeface(h.h(context, f.peptasia));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(peptasiaPaint.hasGlyph(str));
    }

    private static boolean o(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.matches("^0[xX][0-9a-fA-F]+$|^[0-9a-fA-F]+$");
    }

    public static StateListDrawable p(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable);
        stateListDrawable.addState(new int[0], drawable2);
        return stateListDrawable;
    }

    public static String q(Context context, String str, int i) {
        if (str == null || str.trim().isEmpty()) {
            str = context.getResources().getString(i);
        }
        return o(str) ? r(context, new String(Character.toChars(Integer.valueOf(str, 16).intValue())), i) : str;
    }

    public static String r(Context context, String str, int i) {
        try {
            return Boolean.TRUE.equals(Boolean.valueOf(n(context, str).booleanValue() ^ true)) ? context.getResources().getString(i) : str;
        } catch (Exception unused) {
            return context.getResources().getString(i);
        }
    }

    public static float s(float f, Context context) {
        return f / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static void t(Context context, View view, int i, int i2, int i3) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(i);
        int color = a.getColor(context, i2);
        int color2 = a.getColor(context, c.white);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(dimensionPixelOffset, color);
        gradientDrawable.setColor(color2);
        if (i3 != -1) {
            gradientDrawable.setCornerRadius(context.getResources().getDimension(i3));
        }
        view.setBackground(gradientDrawable);
    }

    public static void u(o oVar) {
        crashHelper = oVar;
    }

    public static void v(View view) {
        view.setId(View.generateViewId());
    }

    public static void w(TextView textView, int i) {
        textView.setTextAppearance(i);
    }

    public static String x(Spanned spanned) {
        return Html.toHtml(spanned, 0);
    }
}
