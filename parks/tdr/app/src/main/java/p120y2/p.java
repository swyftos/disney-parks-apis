package p120y2;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p125z2.c;

/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21709a = c.a.a("x", "y");

    /* JADX INFO: compiled from: JsonUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21710a;

        static {
            int[] iArr = new int[c.b.values().length];
            f21710a = iArr;
            try {
                iArr[c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21710a[c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21710a[c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(c cVar, float f5) throws IOException {
        cVar.c();
        float fO = (float) cVar.O();
        float fO2 = (float) cVar.O();
        while (cVar.U() != c.b.END_ARRAY) {
            cVar.j0();
        }
        cVar.i();
        return new PointF(fO * f5, fO2 * f5);
    }

    private static PointF b(c cVar, float f5) throws IOException {
        float fO = (float) cVar.O();
        float fO2 = (float) cVar.O();
        while (cVar.E()) {
            cVar.j0();
        }
        return new PointF(fO * f5, fO2 * f5);
    }

    private static PointF c(c cVar, float f5) throws IOException {
        cVar.h();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.E()) {
            int iZ = cVar.Z(f21709a);
            if (iZ == 0) {
                fG = g(cVar);
            } else if (iZ != 1) {
                cVar.b0();
                cVar.j0();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.k();
        return new PointF(fG * f5, fG2 * f5);
    }

    static int d(c cVar) throws IOException {
        cVar.c();
        int iO = (int) (cVar.O() * 255.0d);
        int iO2 = (int) (cVar.O() * 255.0d);
        int iO3 = (int) (cVar.O() * 255.0d);
        while (cVar.E()) {
            cVar.j0();
        }
        cVar.i();
        return Color.argb(255, iO, iO2, iO3);
    }

    static PointF e(c cVar, float f5) throws IOException {
        int i5 = a.f21710a[cVar.U().ordinal()];
        if (i5 == 1) {
            return b(cVar, f5);
        }
        if (i5 == 2) {
            return a(cVar, f5);
        }
        if (i5 == 3) {
            return c(cVar, f5);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.U());
    }

    static List<PointF> f(c cVar, float f5) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.c();
        while (cVar.U() == c.b.BEGIN_ARRAY) {
            cVar.c();
            arrayList.add(e(cVar, f5));
            cVar.i();
        }
        cVar.i();
        return arrayList;
    }

    static float g(c cVar) throws IOException {
        c.b bVarU = cVar.U();
        int i5 = a.f21710a[bVarU.ordinal()];
        if (i5 == 1) {
            return (float) cVar.O();
        }
        if (i5 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarU);
        }
        cVar.c();
        float fO = (float) cVar.O();
        while (cVar.E()) {
            cVar.j0();
        }
        cVar.i();
        return fO;
    }
}
