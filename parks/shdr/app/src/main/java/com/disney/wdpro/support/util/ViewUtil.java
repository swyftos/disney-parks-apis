package com.disney.wdpro.support.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewUtil {
    public static final float ALPHA_HIDDEN = 0.0f;
    public static final float ALPHA_VISIBLE = 1.0f;
    public static final float MIN_CURVED_SCREEN_ASPECT_RADIO = 2.0f;
    private static final AtomicInteger nextGeneratedId = new AtomicInteger(1);
    private static float screenAspectRatio;

    private ViewUtil() {
    }

    public static Bitmap bitmapScale(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static String buildDateTag(int i, int i2, int i3) {
        return "" + i + i2 + i3;
    }

    public static int convertDpToPixel(float f, Context context) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AppCompatActivity extractActivityFromContext(Context context) {
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof AppCompatActivity) {
                return (AppCompatActivity) contextWrapper.getBaseContext();
            }
        }
        throw new IllegalArgumentException("The context should be the Context from an activity");
    }

    private static int generateViewId() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = nextGeneratedId;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    public static Drawable getDrawable(Context context, int i) {
        return context.getResources().getDrawable(i, null);
    }

    public static GradientDrawable getDrawableBox(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (i2 != -1) {
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(i3), ContextCompat.getColor(context, i2));
        }
        if (i != -1) {
            gradientDrawable.setColor(ContextCompat.getColor(context, i));
        }
        return gradientDrawable;
    }

    public static Spanned getHtmlText(String str) {
        return AndroidVersionUtil.isNougatOrAbove() ? Html.fromHtml(str, 0) : Html.fromHtml(str);
    }

    public static String getHyperlinkAnnouncementAccessibility(Context context, CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(charSequence);
        return toStringHtml(spannableString).replaceAll(context.getString(R.string.accessibility_html_link_regex), context.getString(R.string.accessibility_announce_hyperlink));
    }

    public static int getRealHeight(View view) {
        if (view == null) {
            return -2;
        }
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    public static float getScreenAspectRatio(Context context) {
        if (screenAspectRatio == 0.0f) {
            Point point = new Point();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point);
            screenAspectRatio = point.y / point.x;
        }
        return screenAspectRatio;
    }

    public static boolean isCurvedScreen(Context context) {
        return getScreenAspectRatio(context) > 2.0f;
    }

    public static boolean isViewVisibleInScreen(View view, Context context, int i) {
        Preconditions.checkArgument(i >= 0 && i <= 100, "Percentage value should range 0-100");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int measuredHeight = ((AppCompatActivity) view.getContext()).findViewById(android.R.id.content).getMeasuredHeight();
        int i2 = displayMetrics.heightPixels - measuredHeight;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i3 = iArr[1] - i2;
        int measuredHeight2 = view.getMeasuredHeight();
        return ((float) (i3 <= 0 ? i3 + measuredHeight2 : measuredHeight - i3)) >= ((float) (measuredHeight2 * i)) / 100.0f;
    }

    public static Spannable linkifyHtml(String str, int i) {
        Spanned spannedFromHtml;
        if (TextUtils.isEmpty(str) || (spannedFromHtml = Html.fromHtml(str, 0)) == null) {
            return null;
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        SpannableString spannableString = new SpannableString(spannedFromHtml);
        Linkify.addLinks(spannableString, i);
        if (uRLSpanArr != null) {
            for (URLSpan uRLSpan : uRLSpanArr) {
                spannableString.setSpan(uRLSpan, spannedFromHtml.getSpanStart(uRLSpan), spannedFromHtml.getSpanEnd(uRLSpan), 0);
            }
        }
        return spannableString;
    }

    public static StateListDrawable makeStateListDrawable(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_selected}, drawable);
        stateListDrawable.addState(new int[0], drawable2);
        return stateListDrawable;
    }

    public static void setBorder(Context context, View view, int i, int i2, int i3) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(i);
        int color = ContextCompat.getColor(context, i2);
        int color2 = ContextCompat.getColor(context, R.color.white);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(dimensionPixelOffset, color);
        gradientDrawable.setColor(color2);
        if (i3 != -1) {
            gradientDrawable.setCornerRadius(context.getResources().getDimension(i3));
        }
        view.setBackground(gradientDrawable);
    }

    public static void setHyperLinkTextViewContentDescription(TextView textView, CharSequence charSequence) {
        textView.setContentDescription(getHtmlText(getHyperlinkAnnouncementAccessibility(textView.getContext(), charSequence)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void setIdToView(View view) {
        view.setId(View.generateViewId());
    }

    public static void setTextAppearance(TextView textView, int i) {
        textView.setTextAppearance(i);
    }

    public static String toStringHtml(Spanned spanned) {
        return AndroidVersionUtil.isNougatOrAbove() ? Html.toHtml(spanned, 0) : Html.toHtml(spanned);
    }
}
