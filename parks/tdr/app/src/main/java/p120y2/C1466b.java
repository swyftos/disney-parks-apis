package p120y2;

import java.io.IOException;
import p072o2.d;
import p101u2.a;
import p101u2.b;
import p101u2.k;
import p125z2.c;

/* JADX INFO: renamed from: y2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1466b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21689a = c.a.a("a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c.a f21690b = c.a.a("fc", "sc", "sw", "t");

    public static k a(c cVar, d dVar) throws IOException {
        cVar.h();
        k kVarB = null;
        while (cVar.E()) {
            if (cVar.Z(f21689a) != 0) {
                cVar.b0();
                cVar.j0();
            } else {
                kVarB = b(cVar, dVar);
            }
        }
        cVar.k();
        return kVarB == null ? new k(null, null, null, null) : kVarB;
    }

    private static k b(c cVar, d dVar) throws IOException {
        cVar.h();
        a aVarC = null;
        a aVarC2 = null;
        b bVarE = null;
        b bVarE2 = null;
        while (cVar.E()) {
            int iZ = cVar.Z(f21690b);
            if (iZ == 0) {
                aVarC = C1468d.c(cVar, dVar);
            } else if (iZ == 1) {
                aVarC2 = C1468d.c(cVar, dVar);
            } else if (iZ == 2) {
                bVarE = C1468d.e(cVar, dVar);
            } else if (iZ != 3) {
                cVar.b0();
                cVar.j0();
            } else {
                bVarE2 = C1468d.e(cVar, dVar);
            }
        }
        cVar.k();
        return new k(aVarC, aVarC2, bVarE, bVarE2);
    }
}
