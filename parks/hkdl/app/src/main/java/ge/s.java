package ge;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class s {
    private static final he.c.a a = he.c.a.a("x", "y");

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[he.c.b.values().length];
            a = iArr;
            try {
                iArr[he.c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[he.c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[he.c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(he.c cVar, float f) throws IOException {
        cVar.b();
        float fS = (float) cVar.s();
        float fS2 = (float) cVar.s();
        while (cVar.M() != he.c.b.END_ARRAY) {
            cVar.V();
        }
        cVar.i();
        return new PointF(fS * f, fS2 * f);
    }

    private static PointF b(he.c cVar, float f) throws IOException {
        float fS = (float) cVar.s();
        float fS2 = (float) cVar.s();
        while (cVar.l()) {
            cVar.V();
        }
        return new PointF(fS * f, fS2 * f);
    }

    private static PointF c(he.c cVar, float f) throws IOException {
        cVar.f();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                fG = g(cVar);
            } else if (iS != 1) {
                cVar.T();
                cVar.V();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.k();
        return new PointF(fG * f, fG2 * f);
    }

    static int d(he.c cVar) throws IOException {
        cVar.b();
        int iS = (int) (cVar.s() * 255.0d);
        int iS2 = (int) (cVar.s() * 255.0d);
        int iS3 = (int) (cVar.s() * 255.0d);
        while (cVar.l()) {
            cVar.V();
        }
        cVar.i();
        return Color.argb(255, iS, iS2, iS3);
    }

    static PointF e(he.c cVar, float f) throws IOException {
        int i = a.a[cVar.M().ordinal()];
        if (i == 1) {
            return b(cVar, f);
        }
        if (i == 2) {
            return a(cVar, f);
        }
        if (i == 3) {
            return c(cVar, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.M());
    }

    static List<PointF> f(he.c cVar, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.b();
        while (cVar.M() == he.c.b.BEGIN_ARRAY) {
            cVar.b();
            arrayList.add(e(cVar, f));
            cVar.i();
        }
        cVar.i();
        return arrayList;
    }

    static float g(he.c cVar) throws IOException {
        he.c.b bVarM = cVar.M();
        int i = a.a[bVarM.ordinal()];
        if (i == 1) {
            return (float) cVar.s();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarM);
        }
        cVar.b();
        float fS = (float) cVar.s();
        while (cVar.l()) {
            cVar.V();
        }
        cVar.i();
        return fS;
    }
}
