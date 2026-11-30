package h4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l {
    public static int a(Context context, int i6, int i7) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i6, typedValue, true);
        return typedValue.resourceId != 0 ? i6 : i7;
    }

    public static boolean b(TypedArray typedArray, int i6, int i7, boolean z6) {
        return typedArray.getBoolean(i6, typedArray.getBoolean(i7, z6));
    }

    public static Drawable c(TypedArray typedArray, int i6, int i7) {
        Drawable drawable = typedArray.getDrawable(i6);
        return drawable == null ? typedArray.getDrawable(i7) : drawable;
    }

    public static int d(TypedArray typedArray, int i6, int i7, int i8) {
        return typedArray.getInt(i6, typedArray.getInt(i7, i8));
    }

    public static boolean e(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, boolean z6) {
        return !p(xmlPullParser, str) ? z6 : typedArray.getBoolean(i6, z6);
    }

    public static int f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        return !p(xmlPullParser, str) ? i7 : typedArray.getColor(i6, i7);
    }

    public static ColorStateList g(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6) {
        if (!p(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i6, typedValue);
        int i7 = typedValue.type;
        if (i7 != 2) {
            return (i7 < 28 || i7 > 31) ? c.d(typedArray.getResources(), typedArray.getResourceId(i6, 0), theme) : h(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i6 + ": " + typedValue);
    }

    private static ColorStateList h(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    public static d i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6, int i7) {
        if (p(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i6, typedValue);
            int i8 = typedValue.type;
            if (i8 >= 28 && i8 <= 31) {
                return d.b(typedValue.data);
            }
            d dVarG = d.g(typedArray.getResources(), typedArray.getResourceId(i6, 0), theme);
            if (dVarG != null) {
                return dVarG;
            }
        }
        return d.b(i7);
    }

    public static float j(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, float f6) {
        return !p(xmlPullParser, str) ? f6 : typedArray.getFloat(i6, f6);
    }

    public static int k(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        return !p(xmlPullParser, str) ? i7 : typedArray.getInt(i6, i7);
    }

    public static int l(TypedArray typedArray, int i6, int i7, int i8) {
        return typedArray.getResourceId(i6, typedArray.getResourceId(i7, i8));
    }

    public static String m(TypedArray typedArray, int i6, int i7) {
        String string = typedArray.getString(i6);
        return string == null ? typedArray.getString(i7) : string;
    }

    public static CharSequence n(TypedArray typedArray, int i6, int i7) {
        CharSequence text = typedArray.getText(i6);
        return text == null ? typedArray.getText(i7) : text;
    }

    public static CharSequence[] o(TypedArray typedArray, int i6, int i7) {
        CharSequence[] textArray = typedArray.getTextArray(i6);
        return textArray == null ? typedArray.getTextArray(i7) : textArray;
    }

    public static boolean p(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static TypedArray q(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
