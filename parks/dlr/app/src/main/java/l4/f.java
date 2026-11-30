package l4;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class f {
    private static a a(a aVar, int i6, int i7, boolean z5, int i8) {
        if (aVar != null) {
            return aVar;
        }
        return z5 ? new a(i6, i8, i7) : new a(i6, i7);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayQ = l.q(resources, theme, attributeSet, i4.i.F);
        float fJ = l.j(typedArrayQ, xmlPullParser, "startX", i4.i.O, 0.0f);
        float fJ2 = l.j(typedArrayQ, xmlPullParser, "startY", i4.i.P, 0.0f);
        float fJ3 = l.j(typedArrayQ, xmlPullParser, "endX", i4.i.Q, 0.0f);
        float fJ4 = l.j(typedArrayQ, xmlPullParser, "endY", i4.i.R, 0.0f);
        float fJ5 = l.j(typedArrayQ, xmlPullParser, "centerX", i4.i.J, 0.0f);
        float fJ6 = l.j(typedArrayQ, xmlPullParser, "centerY", i4.i.K, 0.0f);
        int iK = l.k(typedArrayQ, xmlPullParser, "type", i4.i.I, 0);
        int iF = l.f(typedArrayQ, xmlPullParser, "startColor", i4.i.G, 0);
        boolean zP = l.p(xmlPullParser, "centerColor");
        int iF2 = l.f(typedArrayQ, xmlPullParser, "centerColor", i4.i.N, 0);
        int iF3 = l.f(typedArrayQ, xmlPullParser, "endColor", i4.i.H, 0);
        int iK2 = l.k(typedArrayQ, xmlPullParser, "tileMode", i4.i.M, 0);
        float fJ7 = l.j(typedArrayQ, xmlPullParser, "gradientRadius", i4.i.L, 0.0f);
        typedArrayQ.recycle();
        a aVarA = a(c(resources, xmlPullParser, attributeSet, theme), iF, iF3, zP, iF2);
        if (iK != 1) {
            return iK != 2 ? new LinearGradient(fJ, fJ2, fJ3, fJ4, aVarA.f18109a, aVarA.f18110b, d(iK2)) : new SweepGradient(fJ5, fJ6, aVarA.f18109a, aVarA.f18110b);
        }
        if (fJ7 > 0.0f) {
            return new RadialGradient(fJ5, fJ6, fJ7, aVarA.f18109a, aVarA.f18110b, d(iK2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayQ = l.q(resources, theme, attributeSet, i4.i.S);
                boolean zHasValue = typedArrayQ.hasValue(i4.i.T);
                boolean zHasValue2 = typedArrayQ.hasValue(i4.i.U);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayQ.getColor(i4.i.T, 0);
                float f6 = typedArrayQ.getFloat(i4.i.U, 0.0f);
                typedArrayQ.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f6));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i6) {
        if (i6 != 1) {
            return i6 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f18109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float[] f18110b;

        a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f18109a = new int[size];
            this.f18110b = new float[size];
            for (int i6 = 0; i6 < size; i6++) {
                this.f18109a[i6] = list.get(i6).intValue();
                this.f18110b[i6] = list2.get(i6).floatValue();
            }
        }

        a(int i6, int i7) {
            this.f18109a = new int[]{i6, i7};
            this.f18110b = new float[]{0.0f, 1.0f};
        }

        a(int i6, int i7, int i8) {
            this.f18109a = new int[]{i6, i7, i8};
            this.f18110b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
