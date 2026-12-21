package io.card.payment.ui;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ViewUtil {
    private static final Map<String, Integer> DIMENSION_STRING_CONSTANT = initDimensionStringConstantMap();
    static Pattern DIMENSION_VALUE_PATTERN = Pattern.compile("^\\s*(\\d+(\\.\\d+)*)\\s*([a-zA-Z]+)\\s*$");
    static HashMap<String, Float> pxDimensionLookupTable = new HashMap<>();

    @TargetApi(16)
    public static void setBackground(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    static Map<String, Integer> initDimensionStringConstantMap() {
        HashMap map = new HashMap();
        map.put("px", 0);
        map.put("dip", 1);
        map.put("dp", 1);
        map.put("sp", 2);
        map.put("pt", 3);
        map.put("in", 4);
        map.put("mm", 5);
        return Collections.unmodifiableMap(map);
    }

    public static int typedDimensionValueToPixelsInt(String str, Context context) {
        if (str == null) {
            return 0;
        }
        return (int) typedDimensionValueToPixels(str, context);
    }

    @SuppressLint({"DefaultLocale"})
    public static float typedDimensionValueToPixels(String str, Context context) {
        if (str == null) {
            return 0.0f;
        }
        String lowerCase = str.toLowerCase();
        if (pxDimensionLookupTable.containsKey(lowerCase)) {
            return pxDimensionLookupTable.get(lowerCase).floatValue();
        }
        Matcher matcher = DIMENSION_VALUE_PATTERN.matcher(lowerCase);
        if (!matcher.matches()) {
            throw new NumberFormatException();
        }
        float f = Float.parseFloat(matcher.group(1));
        Integer num = DIMENSION_STRING_CONSTANT.get(matcher.group(3).toLowerCase());
        if (num == null) {
            num = 1;
        }
        float fApplyDimension = TypedValue.applyDimension(num.intValue(), f, context.getResources().getDisplayMetrics());
        pxDimensionLookupTable.put(lowerCase, Float.valueOf(fApplyDimension));
        return fApplyDimension;
    }

    public static void setPadding(View view, String str, String str2, String str3, String str4) {
        Context context = view.getContext();
        view.setPadding(typedDimensionValueToPixelsInt(str, context), typedDimensionValueToPixelsInt(str2, context), typedDimensionValueToPixelsInt(str3, context), typedDimensionValueToPixelsInt(str4, context));
    }

    public static void setMargins(View view, String str, String str2, String str3, String str4) {
        Context context = view.getContext();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(typedDimensionValueToPixelsInt(str, context), typedDimensionValueToPixelsInt(str2, context), typedDimensionValueToPixelsInt(str3, context), typedDimensionValueToPixelsInt(str4, context));
        }
    }

    public static void setDimensions(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
    }

    public static void styleAsButton(Button button, boolean z, Context context, boolean z2) {
        Drawable drawableButtonBackgroundSecondary;
        setDimensions(button, -1, -2);
        button.setFocusable(true);
        setPadding(button, "10dip", "0dip", "10dip", "0dip");
        if (z2) {
            return;
        }
        if (z) {
            drawableButtonBackgroundSecondary = Appearance.buttonBackgroundPrimary(context);
        } else {
            drawableButtonBackgroundSecondary = Appearance.buttonBackgroundSecondary(context);
        }
        setBackground(button, drawableButtonBackgroundSecondary);
        button.setGravity(17);
        button.setMinimumHeight(typedDimensionValueToPixelsInt("54dip", context));
        button.setTextColor(-1);
        button.setTextSize(20.0f);
        button.setTypeface(Appearance.TYPEFACE_BUTTON);
    }
}
