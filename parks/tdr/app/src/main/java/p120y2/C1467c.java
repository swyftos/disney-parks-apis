package p120y2;

import B2.a;
import B2.d;
import android.graphics.PointF;
import java.io.IOException;
import p101u2.b;
import p101u2.e;
import p101u2.g;
import p101u2.i;
import p101u2.l;
import p101u2.m;
import p125z2.c;

/* JADX INFO: renamed from: y2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1467c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21691a = c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21692b = c.a.a("k");

    private static boolean a(e eVar) {
        if (eVar != null) {
            return eVar.isStatic() && eVar.b().get(0).f210b.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean b(m<PointF, PointF> mVar) {
        if (mVar != null) {
            return !(mVar instanceof i) && mVar.isStatic() && mVar.b().get(0).f210b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean c(b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((a) bVar.b().get(0)).f210b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(g gVar) {
        if (gVar != null) {
            return gVar.isStatic() && ((d) ((a) gVar.b().get(0)).f210b).a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((a) bVar.b().get(0)).f210b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean f(b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((a) bVar.b().get(0)).f210b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    public static l g(c cVar, p072o2.d dVar) throws IOException {
        b bVarF;
        p072o2.d dVar2 = dVar;
        boolean z4 = cVar.U() == c.b.BEGIN_OBJECT;
        if (z4) {
            cVar.h();
        }
        b bVar = null;
        e eVarA = null;
        m<PointF, PointF> mVarB = null;
        g gVarJ = null;
        b bVarF2 = null;
        b bVarF3 = null;
        p101u2.d dVarH = null;
        b bVarF4 = null;
        b bVarF5 = null;
        while (cVar.E()) {
            switch (cVar.Z(f21691a)) {
                case 0:
                    cVar.h();
                    while (cVar.E()) {
                        if (cVar.Z(f21692b) != 0) {
                            cVar.b0();
                            cVar.j0();
                        } else {
                            eVarA = C1465a.a(cVar, dVar);
                        }
                    }
                    cVar.k();
                    dVar2 = dVar;
                    break;
                case 1:
                    mVarB = C1465a.b(cVar, dVar);
                    dVar2 = dVar;
                    break;
                case 2:
                    gVarJ = C1468d.j(cVar, dVar);
                    dVar2 = dVar;
                    break;
                case 3:
                    dVar2.a("Lottie doesn't support 3D layers.");
                    bVarF = C1468d.f(cVar, dVar2, false);
                    if (bVarF.b().isEmpty()) {
                        bVarF.b().add(new a(dVar2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dVar2.f())));
                    } else if (((a) bVarF.b().get(0)).f210b == 0) {
                        bVarF.b().set(0, new a(dVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dVar.f())));
                    }
                    dVar2 = dVar;
                    bVar = bVarF;
                    break;
                case 4:
                    bVarF = C1468d.f(cVar, dVar2, false);
                    if (bVarF.b().isEmpty()) {
                        bVarF.b().add(new a(dVar2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dVar2.f())));
                    } else if (((a) bVarF.b().get(0)).f210b == 0) {
                        bVarF.b().set(0, new a(dVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(dVar.f())));
                    }
                    dVar2 = dVar;
                    bVar = bVarF;
                    break;
                case 5:
                    dVarH = C1468d.h(cVar, dVar);
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    bVarF4 = C1468d.f(cVar, dVar2, false);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    bVarF5 = C1468d.f(cVar, dVar2, false);
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    bVarF2 = C1468d.f(cVar, dVar2, false);
                    break;
                case 9:
                    bVarF3 = C1468d.f(cVar, dVar2, false);
                    break;
                default:
                    cVar.b0();
                    cVar.j0();
                    break;
            }
        }
        if (z4) {
            cVar.k();
        }
        e eVar = a(eVarA) ? null : eVarA;
        if (b(mVarB)) {
            mVarB = null;
        }
        return new l(eVar, mVarB, d(gVarJ) ? null : gVarJ, c(bVar) ? null : bVar, dVarH, bVarF4, bVarF5, f(bVarF2) ? null : bVarF2, e(bVarF3) ? null : bVarF3);
    }
}
