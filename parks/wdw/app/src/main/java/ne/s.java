package ne;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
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
        float fK = (float) cVar.K();
        float fK2 = (float) cVar.K();
        while (cVar.X() != oe.c.b.END_ARRAY) {
            cVar.j0();
        }
        cVar.q();
        return new PointF(fK * f, fK2 * f);
    }

    private static PointF b(oe.c cVar, float f) throws IOException {
        float fK = (float) cVar.K();
        float fK2 = (float) cVar.K();
        while (cVar.F()) {
            cVar.j0();
        }
        return new PointF(fK * f, fK2 * f);
    }

    private static PointF c(oe.c cVar, float f) throws IOException {
        cVar.n();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                fG = g(cVar);
            } else if (iD0 != 1) {
                cVar.i0();
                cVar.j0();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.E();
        return new PointF(fG * f, fG2 * f);
    }

    static int d(oe.c cVar) throws IOException {
        cVar.b();
        int iK = (int) (cVar.K() * 255.0d);
        int iK2 = (int) (cVar.K() * 255.0d);
        int iK3 = (int) (cVar.K() * 255.0d);
        while (cVar.F()) {
            cVar.j0();
        }
        cVar.q();
        return Color.argb(255, iK, iK2, iK3);
    }

    static PointF e(oe.c cVar, float f) throws IOException {
        int i = a.a[cVar.X().ordinal()];
        if (i == 1) {
            return b(cVar, f);
        }
        if (i == 2) {
            return a(cVar, f);
        }
        if (i == 3) {
            return c(cVar, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.X());
    }

    static List<PointF> f(oe.c cVar, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.b();
        while (cVar.X() == oe.c.b.BEGIN_ARRAY) {
            cVar.b();
            arrayList.add(e(cVar, f));
            cVar.q();
        }
        cVar.q();
        return arrayList;
    }

    static float g(oe.c cVar) throws IOException {
        oe.c.b bVarX = cVar.X();
        int i = a.a[bVarX.ordinal()];
        if (i == 1) {
            return (float) cVar.K();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarX);
        }
        cVar.b();
        float fK = (float) cVar.K();
        while (cVar.F()) {
            cVar.j0();
        }
        cVar.q();
        return fK;
    }
}
