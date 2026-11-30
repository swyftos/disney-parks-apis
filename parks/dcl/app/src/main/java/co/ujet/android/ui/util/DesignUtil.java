package co.ujet.android.ui.util;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import androidx.core.content.res.ResourcesCompat;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.fallback_indication.element.FallbackIndicationElement;

/* JADX INFO: compiled from: DesignUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0007J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0007J2\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0007J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0007J\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0006H\u0007J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0007J\u0018\u0010#\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010$\u001a\u00020\u0006J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\fH\u0007J\u0018\u0010+\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u0011H\u0007J\u001a\u0010-\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010.\u001a\u00020\u0006H\u0007J\"\u0010-\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0007J\u0018\u00100\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0011H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lco/ujet/android/ui/util/DesignUtil;", "", "()V", "BITMAP_CONFIG", "Landroid/graphics/Bitmap$Config;", "COLOR_DRAWABLE_DIMENSION", "", "cachedFontMap", "", "", "Landroid/graphics/Typeface;", "createRoundedRectangleDrawable", "Landroid/graphics/drawable/Drawable;", "color", "strokeColor", "strokeWidth", "cornerRadiusPx", "", "dpToPx", "context", "Landroid/content/Context;", "dp", "findFont", "fontPath", "defaultFontPath", "typeface", "getBitmapFromDrawable", "Landroid/graphics/Bitmap;", "drawable", "getColor", "id", "getColorStateList", "Landroid/content/res/ColorStateList;", "defaultColor", "focusColor", "getDimensionPixelSize", "dimensionRes", "getDisplayMetrics", "Landroid/util/DisplayMetrics;", "getStateListDrawable", "Landroid/graphics/drawable/StateListDrawable;", "normalDrawable", "focusDrawable", "pxToSp", "px", "resolveColor", "attr", FallbackIndicationElement.ELEMENT, "spToPx", "sp", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DesignUtil {
    private static final int COLOR_DRAWABLE_DIMENSION = 2;
    public static final DesignUtil INSTANCE = new DesignUtil();
    private static final Bitmap.Config BITMAP_CONFIG = Bitmap.Config.ARGB_8888;
    private static final Map<String, Typeface> cachedFontMap = new HashMap();

    private DesignUtil() {
    }

    @JvmStatic
    public static final int pxToSp(Context context, float px) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MathKt.roundToInt(px / context.getResources().getDisplayMetrics().scaledDensity);
    }

    @JvmStatic
    public static final int spToPx(Context context, float sp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MathKt.roundToInt(sp * context.getResources().getDisplayMetrics().scaledDensity);
    }

    @JvmStatic
    public static final float dpToPx(Context context, float dp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TypedValue.applyDimension(1, dp, context.getResources().getDisplayMetrics());
    }

    @JvmStatic
    public static final float dpToPx(Context context, int dp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return dpToPx(context, dp);
    }

    @JvmStatic
    public static final DisplayMetrics getDisplayMetrics(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getApplicationContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static /* synthetic */ Typeface findFont$default(Context context, String str, String str2, Typeface typeface, int i, Object obj) {
        if ((i & 8) != 0) {
            typeface = null;
        }
        return findFont(context, str, str2, typeface);
    }

    @JvmStatic
    public static final Typeface findFont(Context context, String fontPath, String defaultFontPath, Typeface typeface) {
        String name;
        String[] list;
        List listAsList;
        List listAsList2;
        List listAsList3;
        List listAsList4;
        Intrinsics.checkNotNullParameter(context, "context");
        if (fontPath == null || fontPath.length() == 0) {
            return typeface == null ? Typeface.DEFAULT : typeface;
        }
        if (defaultFontPath == null || defaultFontPath.length() == 0) {
            name = "";
        } else {
            name = new File(defaultFontPath).getName();
            Intrinsics.checkNotNullExpressionValue(name, "defaultFontFile.name");
        }
        String fontName = new File(fontPath).getName();
        Map<String, Typeface> map = cachedFontMap;
        if (map.containsKey(fontName)) {
            return map.get(fontName);
        }
        if (map.containsKey(fontPath)) {
            return map.get(fontPath);
        }
        try {
            AssetManager assets = context.getResources().getAssets();
            String[] list2 = assets.list("");
            if (list2 != null && (listAsList4 = ArraysKt.asList(list2)) != null && listAsList4.contains(fontPath)) {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), fontName);
                Intrinsics.checkNotNullExpressionValue(fontName, "fontName");
                map.put(fontName, typefaceCreateFromAsset);
                return typefaceCreateFromAsset;
            }
            String[] list3 = assets.list("fonts");
            if (list3 != null && (listAsList3 = ArraysKt.asList(list3)) != null && listAsList3.contains(fontName)) {
                AssetManager assets2 = context.getAssets();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("fonts/%s", Arrays.copyOf(new Object[]{fontName}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                Typeface typefaceCreateFromAsset2 = Typeface.createFromAsset(assets2, str);
                Intrinsics.checkNotNullExpressionValue(fontName, "fontName");
                map.put(fontName, typefaceCreateFromAsset2);
                return typefaceCreateFromAsset2;
            }
            String[] list4 = assets.list("iconfonts");
            if (list4 != null && (listAsList2 = ArraysKt.asList(list4)) != null && listAsList2.contains(fontName)) {
                AssetManager assets3 = context.getAssets();
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format("iconfonts/%s", Arrays.copyOf(new Object[]{fontName}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                Typeface typefaceCreateFromAsset3 = Typeface.createFromAsset(assets3, str2);
                Intrinsics.checkNotNullExpressionValue(fontName, "fontName");
                map.put(fontName, typefaceCreateFromAsset3);
                return typefaceCreateFromAsset3;
            }
            if (defaultFontPath != null && defaultFontPath.length() != 0 && (list = assets.list("")) != null && (listAsList = ArraysKt.asList(list)) != null && listAsList.contains(defaultFontPath)) {
                Typeface typefaceCreateFromAsset4 = Typeface.createFromAsset(context.getAssets(), defaultFontPath);
                map.put(name, typefaceCreateFromAsset4);
                return typefaceCreateFromAsset4;
            }
            try {
                if (StringsKt.startsWith$default(fontPath, "res/font/", false, 2, (Object) null)) {
                    Intrinsics.checkNotNullExpressionValue(fontName, "fontName");
                    String strSubstring = fontName.substring(0, StringsKt.lastIndexOf$default((CharSequence) fontName, ".", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    int identifier = context.getResources().getIdentifier(strSubstring, "font", context.getPackageName());
                    if (identifier > 0) {
                        Typeface font = ResourcesCompat.getFont(context, identifier);
                        cachedFontMap.put(fontPath, font);
                        return font;
                    }
                }
            } catch (Exception unused) {
            }
            return typeface == null ? Typeface.DEFAULT : typeface;
        } catch (Exception unused2) {
        }
    }

    @JvmStatic
    public static final int getColor(Context context, int id) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(id);
    }

    @JvmStatic
    public static final int resolveColor(Context context, int attr) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.resolveColor(context, attr, 0);
    }

    public final int resolveColor(Context context, int attr, int fallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{attr});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…ributes(intArrayOf(attr))");
        try {
            return typedArrayObtainStyledAttributes.getColor(0, fallback);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @JvmStatic
    public static final StateListDrawable getStateListDrawable(Drawable normalDrawable, Drawable focusDrawable) {
        Intrinsics.checkNotNullParameter(normalDrawable, "normalDrawable");
        Intrinsics.checkNotNullParameter(focusDrawable, "focusDrawable");
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, focusDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_focused}, normalDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, normalDrawable);
        return stateListDrawable;
    }

    @JvmStatic
    public static final ColorStateList getColorStateList(int defaultColor, int focusColor) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_enabled}}, new int[]{focusColor, focusColor, defaultColor});
    }

    @JvmStatic
    public static final Drawable createRoundedRectangleDrawable(int color, int strokeColor, int strokeWidth, float cornerRadiusPx) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(color);
        gradientDrawable.setStroke(strokeWidth, strokeColor);
        gradientDrawable.setCornerRadius(cornerRadiusPx);
        return gradientDrawable;
    }

    @JvmStatic
    public static final Bitmap getBitmapFromDrawable(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmapCreateBitmap = Bitmap.createBitmap(2, 2, BITMAP_CONFIG);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), BITMAP_CONFIG);
            }
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "if (drawable is ColorDra…MAP_CONFIG)\n            }");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final int getDimensionPixelSize(Context context, int dimensionRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(dimensionRes);
    }
}
