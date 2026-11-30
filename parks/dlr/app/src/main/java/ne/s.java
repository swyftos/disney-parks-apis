package ne;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class s {
    private static final oe.c.a a = oe.c.a.a("x", "y");

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[oe.c.b.values().length];
            a = iArr;
            try {
                iArr[oe.c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[oe.c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[oe.c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(oe.c cVar, float f) throws IOException {
        cVar.b();
        float fH = (float) cVar.H();
        float fH2 = (float) cVar.H();
        while (cVar.V() != oe.c.b.END_ARRAY) {
            cVar.c0();
        }
        cVar.q();
        return new PointF(fH * f, fH2 * f);
    }

    private static PointF b(oe.c cVar, float f) throws IOException {
        float fH = (float) cVar.H();
        float fH2 = (float) cVar.H();
        while (cVar.w()) {
            cVar.c0();
        }
        return new PointF(fH * f, fH2 * f);
    }

    private static PointF c(oe.c cVar, float f) throws IOException {
        cVar.n();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                fG = g(cVar);
            } else if (iY != 1) {
                cVar.b0();
                cVar.c0();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.u();
        return new PointF(fG * f, fG2 * f);
    }

    static int d(oe.c cVar) throws IOException {
        cVar.b();
        int iH = (int) (cVar.H() * 255.0d);
        int iH2 = (int) (cVar.H() * 255.0d);
        int iH3 = (int) (cVar.H() * 255.0d);
        while (cVar.w()) {
            cVar.c0();
        }
        cVar.q();
        return Color.argb(255, iH, iH2, iH3);
    }

    static PointF e(oe.c cVar, float f) throws IOException {
        int i = a.a[cVar.V().ordinal()];
        if (i == 1) {
            return b(cVar, f);
        }
        if (i == 2) {
            return a(cVar, f);
        }
        if (i == 3) {
            return c(cVar, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.V());
    }

    static List<PointF> f(oe.c cVar, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.b();
        while (cVar.V() == oe.c.b.BEGIN_ARRAY) {
            cVar.b();
            arrayList.add(e(cVar, f));
            cVar.q();
        }
        cVar.q();
        return arrayList;
    }

    static float g(oe.c cVar) throws IOException {
        oe.c.b bVarV = cVar.V();
        int i = a.a[bVarV.ordinal()];
        if (i == 1) {
            return (float) cVar.H();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarV);
        }
        cVar.b();
        float fH = (float) cVar.H();
        while (cVar.w()) {
            cVar.c0();
        }
        cVar.q();
        return fH;
    }
}
