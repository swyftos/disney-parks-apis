package l4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f17448a = new ThreadLocal<>();

    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    private static TypedValue c() {
        ThreadLocal<TypedValue> threadLocal = f17448a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static ColorStateList d(Resources resources, int i6, Resources.Theme theme) {
        try {
            return a(resources, resources.getXml(i6), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    private static ColorStateList e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i6 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrA = new int[20];
        int i7 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i6 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayH = h(resources, theme, attributeSet, i4.i.ColorStateListItem);
                int resourceId = typedArrayH.getResourceId(i4.i.ColorStateListItem_android_color, -1);
                if (resourceId == -1 || f(resources, resourceId)) {
                    color = typedArrayH.getColor(i4.i.ColorStateListItem_android_color, -65281);
                } else {
                    try {
                        color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayH.getColor(i4.i.ColorStateListItem_android_color, -65281);
                    }
                }
                float f6 = 1.0f;
                if (typedArrayH.hasValue(i4.i.ColorStateListItem_android_alpha)) {
                    f6 = typedArrayH.getFloat(i4.i.ColorStateListItem_android_alpha, 1.0f);
                } else if (typedArrayH.hasValue(i4.i.ColorStateListItem_alpha)) {
                    f6 = typedArrayH.getFloat(i4.i.ColorStateListItem_alpha, 1.0f);
                }
                float f7 = (Build.VERSION.SDK_INT < 31 || !typedArrayH.hasValue(i4.i.ColorStateListItem_android_lStar)) ? typedArrayH.getFloat(i4.i.ColorStateListItem_lStar, -1.0f) : typedArrayH.getFloat(i4.i.ColorStateListItem_android_lStar, -1.0f);
                typedArrayH.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i8 = 0;
                for (int i9 = 0; i9 < attributeCount; i9++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i9);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != i4.a.alpha && attributeNameResource != i4.a.lStar) {
                        int i10 = i8 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i8] = attributeNameResource;
                        i8 = i10;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i8);
                iArrA = g.a(iArrA, i7, g(color, f6, f7));
                iArr = (int[][]) g.b(iArr, i7, iArrTrimStateSet);
                i7++;
            }
            i6 = 1;
        }
        int[] iArr3 = new int[i7];
        int[][] iArr4 = new int[i7][];
        System.arraycopy(iArrA, 0, iArr3, 0, i7);
        System.arraycopy(iArr, 0, iArr4, 0, i7);
        return new ColorStateList(iArr4, iArr3);
    }

    private static boolean f(Resources resources, int i6) {
        TypedValue typedValueC = c();
        resources.getValue(i6, typedValueC, true);
        int i7 = typedValueC.type;
        return i7 >= 28 && i7 <= 31;
    }

    private static int g(int i6, float f6, float f7) {
        boolean z5 = f7 >= 0.0f && f7 <= 100.0f;
        if (f6 == 1.0f && !z5) {
            return i6;
        }
        int iC = r4.a.c((int) ((Color.alpha(i6) * f6) + 0.5f), 0, 255);
        if (z5) {
            a aVarC = a.c(i6);
            i6 = a.m(aVarC.j(), aVarC.i(), f7);
        }
        return (i6 & 16777215) | (iC << 24);
    }

    private static TypedArray h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
