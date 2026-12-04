package p007b0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.R$attr;
import androidx.core.R$styleable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p037h0.a;

/* JADX INFO: compiled from: ColorStateListInflaterCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f13109a = new ThreadLocal<>();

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
            return d(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    private static TypedValue c() {
        ThreadLocal<TypedValue> threadLocal = f13109a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i5 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrA = new int[20];
        int i6 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i5 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayG = g(resources, theme, attributeSet, R$styleable.ColorStateListItem);
                int resourceId = typedArrayG.getResourceId(R$styleable.ColorStateListItem_android_color, -1);
                if (resourceId == -1 || e(resources, resourceId)) {
                    color = typedArrayG.getColor(R$styleable.ColorStateListItem_android_color, -65281);
                } else {
                    try {
                        color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayG.getColor(R$styleable.ColorStateListItem_android_color, -65281);
                    }
                }
                float f5 = 1.0f;
                if (typedArrayG.hasValue(R$styleable.ColorStateListItem_android_alpha)) {
                    f5 = typedArrayG.getFloat(R$styleable.ColorStateListItem_android_alpha, 1.0f);
                } else if (typedArrayG.hasValue(R$styleable.ColorStateListItem_alpha)) {
                    f5 = typedArrayG.getFloat(R$styleable.ColorStateListItem_alpha, 1.0f);
                }
                float f6 = (Build.VERSION.SDK_INT < 31 || !typedArrayG.hasValue(R$styleable.ColorStateListItem_android_lStar)) ? typedArrayG.getFloat(R$styleable.ColorStateListItem_lStar, -1.0f) : typedArrayG.getFloat(R$styleable.ColorStateListItem_android_lStar, -1.0f);
                typedArrayG.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i7 = 0;
                for (int i8 = 0; i8 < attributeCount; i8++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i8);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R$attr.alpha && attributeNameResource != R$attr.lStar) {
                        int i9 = i7 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i8, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i7] = attributeNameResource;
                        i7 = i9;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i7);
                iArrA = e.a(iArrA, i6, f(color, f5, f6));
                iArr = (int[][]) e.b(iArr, i6, iArrTrimStateSet);
                i6++;
            }
            i5 = 1;
        }
        int[] iArr3 = new int[i6];
        int[][] iArr4 = new int[i6][];
        System.arraycopy(iArrA, 0, iArr3, 0, i6);
        System.arraycopy(iArr, 0, iArr4, 0, i6);
        return new ColorStateList(iArr4, iArr3);
    }

    private static boolean e(Resources resources, int i5) {
        TypedValue typedValueC = c();
        resources.getValue(i5, typedValueC, true);
        int i6 = typedValueC.type;
        return i6 >= 28 && i6 <= 31;
    }

    private static int f(int i5, float f5, float f6) {
        boolean z4 = f6 >= 0.0f && f6 <= 100.0f;
        if (f5 == 1.0f && !z4) {
            return i5;
        }
        int iB = a.b((int) ((Color.alpha(i5) * f5) + 0.5f), 0, 255);
        if (z4) {
            a aVarC = a.c(i5);
            i5 = a.m(aVarC.j(), aVarC.i(), f6);
        }
        return (i5 & 16777215) | (iB << 24);
    }

    private static TypedArray g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
