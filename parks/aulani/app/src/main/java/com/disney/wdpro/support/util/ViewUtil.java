package com.disney.wdpro.support.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.view.animation.Transformation;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class ViewUtil {
    public static final float ALPHA_HIDDEN = 0.0f;
    public static final float ALPHA_VISIBLE = 1.0f;
    public static final int HERO_IMAGE_HEIGHT_RATIO = 9;
    public static final int HERO_IMAGE_WIDTH_RATIO = 16;
    public static final int NULL_RESOURCE_ID = 0;
    private static Paint peptasiaPaint;

    private ViewUtil() {
        throw new IllegalStateException("Utility class");
    }

    public static void setIdToView(View view) {
        view.setId(View.generateViewId());
    }

    public static String buildDateTag(int year, int month, int day) {
        return "" + year + month + day;
    }

    public static void setTextAppearance(TextView textView, int resId) {
        textView.setTextAppearance(resId);
    }

    public static void setBorder(Context context, View view, int widthId, int colorId, int radiusId) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(widthId);
        int color = ContextCompat.getColor(context, colorId);
        int color2 = ContextCompat.getColor(context, R.color.white);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(dimensionPixelOffset, color);
        gradientDrawable.setColor(color2);
        if (radiusId != -1) {
            gradientDrawable.setCornerRadius(context.getResources().getDimension(radiusId));
        }
        view.setBackground(gradientDrawable);
    }

    public static Drawable getDrawable(Context context, int drawableId) {
        return context.getResources().getDrawable(drawableId, null);
    }

    public static int getRealHeight(View view) {
        if (view == null) {
            return -2;
        }
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    public static GradientDrawable getDrawableBox(Context context, int color, int strokeColor, int strokeDimension) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (strokeColor != -1) {
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(strokeDimension), ContextCompat.getColor(context, strokeColor));
        }
        if (color != -1) {
            gradientDrawable.setColor(ContextCompat.getColor(context, color));
        }
        return gradientDrawable;
    }

    public static StateListDrawable makeStateListDrawable(Drawable selectedDrawable, Drawable normalDrawable) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_selected}, selectedDrawable);
        stateListDrawable.addState(new int[0], normalDrawable);
        return stateListDrawable;
    }

    public static Spanned getHtmlText(String text) {
        Spanned spannedFromHtml = Html.fromHtml(text, 0);
        return (Spanned) spannedFromHtml.subSequence(0, spannedFromHtml.toString().trim().length());
    }

    public static String toStringHtml(Spanned text) {
        return Html.toHtml(text, 0);
    }

    public static String getHyperlinkAnnouncementAccessibility(Context context, CharSequence contentDescription) {
        SpannableString spannableString = new SpannableString(contentDescription);
        return toStringHtml(spannableString).replaceAll(context.getString(R.string.accessibility_html_link_regex), context.getString(R.string.accessibility_announce_hyperlink));
    }

    public static void setHyperLinkTextViewContentDescription(TextView textView, CharSequence contentDescription) {
        textView.setContentDescription(getHtmlText(getHyperlinkAnnouncementAccessibility(textView.getContext(), contentDescription)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static int convertDpToPixel(float dp, Context context) {
        return (int) TypedValue.applyDimension(1, dp, context.getResources().getDisplayMetrics());
    }

    public static int convertSpToPixel(float sp, Context context) {
        return (int) TypedValue.applyDimension(2, sp, context.getResources().getDisplayMetrics());
    }

    public static void setHeroAspectRatio(final View view) {
        view.post(new Runnable() { // from class: com.disney.wdpro.support.util.ViewUtil$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ViewUtil.lambda$setHeroAspectRatio$0(view);
            }
        });
    }

    static /* synthetic */ void lambda$setHeroAspectRatio$0(View view) {
        view.getLayoutParams().height = (view.getWidth() * 9) / 16;
        view.requestLayout();
    }

    public static boolean isViewVisibleInScreen(View view, Context context, int percentage) {
        Preconditions.checkArgument(percentage >= 0 && percentage <= 100, "Percentage value should range 0-100");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int measuredHeight = view.getContext().findViewById(android.R.id.content).getMeasuredHeight();
        int i = displayMetrics.heightPixels - measuredHeight;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i2 = iArr[1] - i;
        int measuredHeight2 = view.getMeasuredHeight();
        return ((float) (i2 <= 0 ? i2 + measuredHeight2 : measuredHeight - i2)) >= ((float) (measuredHeight2 * percentage)) / 100.0f;
    }

    public static AppCompatActivity extractActivityFromContext(Context context) {
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof AppCompatActivity) {
                return contextWrapper.getBaseContext();
            }
        }
        throw new IllegalArgumentException("The context should be the Context from an activity");
    }

    public static int getScreenWidth(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x;
    }

    public static int[] getViewCoordinatesOnScreen(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static float dpToPixels(int dp, Context context) {
        return TypedValue.applyDimension(1, dp, context.getResources().getDisplayMetrics());
    }

    public static float pixelsToDp(float px, Context context) {
        return px / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static int computeImageHeightInDPBasedOnScreenWidth(Context context, float aspectRatio) {
        return Math.round((getScreenWidth(context) / context.getResources().getDisplayMetrics().density) / aspectRatio);
    }

    public static String peptasiaIconFromHex(Context context, String hexValue, int defaultIcon) {
        if (hexValue == null) {
            return context.getResources().getString(defaultIcon);
        }
        return peptasiaIconFromUnicodeString(context, new String(Character.toChars(Integer.valueOf(hexValue, 16).intValue())), defaultIcon);
    }

    public static String peptasiaIconFromUnicodeString(Context context, String value, int defaultIcon) {
        try {
            return Boolean.TRUE.equals(Boolean.valueOf(isPeptasiaIconValid(context, value).booleanValue() ^ true)) ? context.getResources().getString(defaultIcon) : value;
        } catch (Exception unused) {
            return context.getResources().getString(defaultIcon);
        }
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
            if (peptasiaPaint == null) {
                Paint paint = new Paint();
                peptasiaPaint = paint;
                paint.setTypeface(ResourcesCompat.getFont(context, R.font.peptasia));
            }
        }
        return Boolean.valueOf(peptasiaPaint.hasGlyph(peptasiaIcon));
    }

    public static int getSlideUpAnimationEndTimeWithDelay(Context context) {
        return context.getResources().getInteger(android.R.integer.config_longAnimTime) + context.getResources().getInteger(R.integer.slide_up_animation_time_end_delay);
    }

    public static void expand(final View view) {
        view.measure(-1, -2);
        expand(view, view.getMeasuredHeight(), null);
    }

    public static void expand(final View view, int duration) {
        view.measure(-1, -2);
        expand(view, view.getMeasuredHeight(), null, duration);
    }

    public static void expand(final View view, final int targetHeight, final Animation.AnimationListener listener) {
        expand(view, targetHeight, listener, view.getResources().getInteger(R.integer.anim_speed_medium));
    }

    public static void expand(final View view, final int targetHeight, final Animation.AnimationListener listener, int duration) {
        view.measure(-1, -2);
        view.setVisibility(0);
        view.getLayoutParams().height = view.getResources().getInteger(R.integer.fix_collapse_value);
        Animation animation = new Animation() { // from class: com.disney.wdpro.support.util.ViewUtil.1
            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }

            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                view.getLayoutParams().height = interpolatedTime == ((float) view.getResources().getInteger(R.integer.interpolator_completed_time)) ? -2 : (int) (targetHeight * interpolatedTime);
                view.requestLayout();
            }
        };
        animation.setDuration(duration);
        animation.setAnimationListener(listener);
        view.requestLayout();
        view.startAnimation(animation);
    }

    public static void collapse(final View view) {
        collapse(view, view.getMeasuredHeight(), null);
    }

    public static void collapse(final View view, int duration) {
        collapse(view, view.getMeasuredHeight(), null, duration);
    }

    public static void collapse(final View view, final Animation.AnimationListener listener) {
        collapse(view, view.getMeasuredHeight(), listener);
    }

    public static void collapse(final View view, final int initialHeight, final Animation.AnimationListener listener) {
        collapse(view, initialHeight, listener, view.getResources().getInteger(R.integer.anim_speed_medium));
    }

    public static void collapse(final View view, final int initialHeight, final Animation.AnimationListener listener, int duration) {
        Animation animation = new Animation() { // from class: com.disney.wdpro.support.util.ViewUtil.2
            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }

            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                if (interpolatedTime == view.getResources().getInteger(R.integer.interpolator_completed_time)) {
                    view.setVisibility(8);
                    view.getLayoutParams().height = initialHeight;
                } else {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    int i = initialHeight;
                    layoutParams.height = i - ((int) (i * interpolatedTime));
                    view.requestLayout();
                }
            }
        };
        animation.setDuration(duration);
        animation.setAnimationListener(listener);
        view.requestLayout();
        view.startAnimation(animation);
    }

    public static void rotate(View view, float degreesFrom, float degreesTo, int durationTime) {
        RotateAnimation rotateAnimation = new RotateAnimation(degreesFrom, degreesTo, view.getWidth() / 2, view.getWidth() / 2);
        rotateAnimation.setDuration(durationTime);
        rotateAnimation.setRepeatCount(0);
        rotateAnimation.setFillAfter(true);
        view.startAnimation(rotateAnimation);
    }

    public static int getViewHeight(View view) {
        if (view.getMeasuredHeight() == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        return view.getMeasuredHeight();
    }

    public static void expandTouchArea(final View parentView, final View viewToExpand, final int extraPadding) {
        parentView.post(new Runnable() { // from class: com.disney.wdpro.support.util.ViewUtil$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ViewUtil.lambda$expandTouchArea$1(viewToExpand, extraPadding, parentView);
            }
        });
    }

    static /* synthetic */ void lambda$expandTouchArea$1(View view, int i, View view2) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i;
        rect.left -= i;
        rect.right += i;
        rect.bottom += i;
        view2.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
