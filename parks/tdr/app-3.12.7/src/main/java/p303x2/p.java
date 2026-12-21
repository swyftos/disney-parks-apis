package p303x2;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p316y2.c;

/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60353a = c.a.a("x", "y");

    /* JADX INFO: compiled from: JsonUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f60354a;

        static {
            int[] iArr = new int[c.b.values().length];
            f60354a = iArr;
            try {
                iArr[c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60354a[c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60354a[c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(c cVar, float f10) throws IOException {
        cVar.c();
        float fI = (float) cVar.I();
        float fI2 = (float) cVar.I();
        while (cVar.U() != c.b.END_ARRAY) {
            cVar.c0();
        }
        cVar.i();
        return new PointF(fI * f10, fI2 * f10);
    }

    private static PointF b(c cVar, float f10) throws IOException {
        float fI = (float) cVar.I();
        float fI2 = (float) cVar.I();
        while (cVar.D()) {
            cVar.c0();
        }
        return new PointF(fI * f10, fI2 * f10);
    }

    private static PointF c(c cVar, float f10) throws IOException {
        cVar.h();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.D()) {
            int iX = cVar.X(f60353a);
            if (iX == 0) {
                fG = g(cVar);
            } else if (iX != 1) {
                cVar.b0();
                cVar.c0();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.k();
        return new PointF(fG * f10, fG2 * f10);
    }

    static int d(c cVar) throws IOException {
        cVar.c();
        int I10 = (int) (cVar.I() * 255.0d);
        int I11 = (int) (cVar.I() * 255.0d);
        int I12 = (int) (cVar.I() * 255.0d);
        while (cVar.D()) {
            cVar.c0();
        }
        cVar.i();
        return Color.argb(255, I10, I11, I12);
    }

    static PointF e(c cVar, float f10) throws IOException {
        int i10 = a.f60354a[cVar.U().ordinal()];
        if (i10 == 1) {
            return b(cVar, f10);
        }
        if (i10 == 2) {
            return a(cVar, f10);
        }
        if (i10 == 3) {
            return c(cVar, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.U());
    }

    static List<PointF> f(c cVar, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.c();
        while (cVar.U() == c.b.BEGIN_ARRAY) {
            cVar.c();
            arrayList.add(e(cVar, f10));
            cVar.i();
        }
        cVar.i();
        return arrayList;
    }

    static float g(c cVar) throws IOException {
        c.b bVarU = cVar.U();
        int i10 = a.f60354a[bVarU.ordinal()];
        if (i10 == 1) {
            return (float) cVar.I();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarU);
        }
        cVar.c();
        float fI = (float) cVar.I();
        while (cVar.D()) {
            cVar.c0();
        }
        cVar.i();
        return fI;
    }
}
