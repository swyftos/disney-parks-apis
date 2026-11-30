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
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.TextView;
import androidx.appcompat.app.d;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.m;
import h80.c;
import h80.f;
import h80.h;
import h80.l;

/* JADX INFO: loaded from: classes12.dex */
public final class f0 {
    public static final float ALPHA_HIDDEN = 0.0f;
    public static final float ALPHA_VISIBLE = 1.0f;
    public static final int HERO_IMAGE_HEIGHT_RATIO = 9;
    public static final int HERO_IMAGE_WIDTH_RATIO = 16;
    public static final int NULL_RESOURCE_ID = 0;
    private static o crashHelper;
    private static Paint peptasiaPaint;

    class a extends Animation {
        final /* synthetic */ int val$targetHeight;
        final /* synthetic */ View val$view;

        a(View view, int i) {
            this.val$view = view;
            this.val$targetHeight = i;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f, Transformation transformation) {
            this.val$view.getLayoutParams().height = f == ((float) this.val$view.getResources().getInteger(h.interpolator_completed_time)) ? -2 : (int) (this.val$targetHeight * f);
            this.val$view.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    class b extends Animation {
        final /* synthetic */ int val$initialHeight;
        final /* synthetic */ View val$view;

        b(View view, int i) {
            this.val$view = view;
            this.val$initialHeight = i;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f, Transformation transformation) {
            if (f == this.val$view.getResources().getInteger(h.interpolator_completed_time)) {
                this.val$view.setVisibility(8);
                this.val$view.getLayoutParams().height = this.val$initialHeight;
            } else {
                ViewGroup.LayoutParams layoutParams = this.val$view.getLayoutParams();
                int i = this.val$initialHeight;
                layoutParams.height = i - ((int) (i * f));
                this.val$view.requestLayout();
            }
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    private f0() {
        throw new IllegalStateException("Utility class");
    }

    public static void A(View view) {
        view.setId(View.generateViewId());
    }

    public static void B(TextView textView, int i) {
        textView.setTextAppearance(i);
    }

    public static String C(Spanned spanned) {
        return Html.toHtml(spanned, 0);
    }

    public static void a(View view, int i) {
        b(view, view.getMeasuredHeight(), null, i);
    }

    public static void b(View view, int i, Animation.AnimationListener animationListener, int i2) {
        b bVar = new b(view, i);
        bVar.setDuration(i2);
        bVar.setAnimationListener(animationListener);
        view.requestLayout();
        view.startAnimation(bVar);
    }

    public static int c(Context context, int i, String str, int i2) {
        if (i != 0) {
            return androidx.core.content.a.getColor(context, i);
        }
        try {
            if (str == null) {
                return androidx.core.content.a.getColor(context, i2);
            }
            return Color.parseColor("#" + str);
        } catch (Exception unused) {
            return androidx.core.content.a.getColor(context, i2);
        }
    }

    public static int d(Context context, String str, int i) {
        return c(context, 0, str, i);
    }

    public static int e(Context context, float f) {
        return Math.round((q(context) / context.getResources().getDisplayMetrics().density) / f);
    }

    public static int f(float f, Context context) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static String g(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        return Character.toString((char) Integer.parseInt(str, 16));
    }

    public static float h(int i, Context context) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static void i(View view, int i) {
        view.measure(-1, -2);
        j(view, view.getMeasuredHeight(), null, i);
    }

    public static void j(View view, int i, Animation.AnimationListener animationListener, int i2) {
        view.measure(-1, -2);
        view.setVisibility(0);
        view.getLayoutParams().height = view.getResources().getInteger(h.fix_collapse_value);
        a aVar = new a(view, i);
        aVar.setDuration(i2);
        aVar.setAnimationListener(animationListener);
        view.requestLayout();
        view.startAnimation(aVar);
    }

    public static d k(Context context) {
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

    public static Drawable l(Context context, int i) {
        return context.getResources().getDrawable(i, null);
    }

    public static GradientDrawable m(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (i2 != -1) {
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(i3), androidx.core.content.a.getColor(context, i2));
        }
        if (i != -1) {
            gradientDrawable.setColor(androidx.core.content.a.getColor(context, i));
        }
        return gradientDrawable;
    }

    public static Spanned n(String str) {
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        return (Spanned) spannedFromHtml.subSequence(0, spannedFromHtml.toString().trim().length());
    }

    public static String o(Context context, CharSequence charSequence) {
        try {
            return C(new SpannableString(charSequence)).replaceAll(context.getString(l.accessibility_html_link_regex), m.a(context.getString(l.accessibility_announce_hyperlink)));
        } catch (Exception e) {
            o oVar = crashHelper;
            if (oVar != null) {
                oVar.recordHandledException(new o("Error building hyperlink announcement: " + e.getMessage()));
            }
            return charSequence.toString();
        }
    }

    public static int p(View view) {
        if (view == null) {
            return -2;
        }
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    public static int q(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x;
    }

    public static int r(Context context) {
        return context.getResources().getInteger(R.integer.config_longAnimTime) + context.getResources().getInteger(h.slide_up_animation_time_end_delay);
    }

    private static Boolean s(Context context, String str) {
        synchronized (f0.class) {
            try {
                if (peptasiaPaint == null) {
                    Paint paint = new Paint();
                    peptasiaPaint = paint;
                    paint.setTypeface(l4.h.h(context, f.peptasia));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(peptasiaPaint.hasGlyph(str));
    }

    private static boolean t(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.matches("^0[xX][0-9a-fA-F]+$|^[0-9a-fA-F]+$");
    }

    public static StateListDrawable u(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable);
        stateListDrawable.addState(new int[0], drawable2);
        return stateListDrawable;
    }

    public static String v(Context context, String str, int i) {
        if (str == null || str.trim().isEmpty()) {
            str = context.getResources().getString(i);
        }
        return t(str) ? w(context, new String(Character.toChars(Integer.valueOf(str, 16).intValue())), i) : str;
    }

    public static String w(Context context, String str, int i) {
        try {
            return Boolean.TRUE.equals(Boolean.valueOf(s(context, str).booleanValue() ^ true)) ? context.getResources().getString(i) : str;
        } catch (Exception unused) {
            return context.getResources().getString(i);
        }
    }

    public static float x(float f, Context context) {
        return f / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static void y(Context context, View view, int i, int i2, int i3) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(i);
        int color = androidx.core.content.a.getColor(context, i2);
        int color2 = androidx.core.content.a.getColor(context, c.white);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(dimensionPixelOffset, color);
        gradientDrawable.setColor(color2);
        if (i3 != -1) {
            gradientDrawable.setCornerRadius(context.getResources().getDimension(i3));
        }
        view.setBackground(gradientDrawable);
    }

    public static void z(o oVar) {
        crashHelper = oVar;
    }
}
