package p303x2;

import java.io.IOException;
import p173n2.d;
import p251t2.a;
import p251t2.b;
import p251t2.k;
import p316y2.c;

/* JADX INFO: renamed from: x2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5679b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60333a = c.a.a("a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c.a f60334b = c.a.a("fc", "sc", "sw", "t");

    public static k a(c cVar, d dVar) throws IOException {
        cVar.h();
        k kVarB = null;
        while (cVar.D()) {
            if (cVar.X(f60333a) != 0) {
                cVar.b0();
                cVar.c0();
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
        while (cVar.D()) {
            int iX = cVar.X(f60334b);
            if (iX == 0) {
                aVarC = C5681d.c(cVar, dVar);
            } else if (iX == 1) {
                aVarC2 = C5681d.c(cVar, dVar);
            } else if (iX == 2) {
                bVarE = C5681d.e(cVar, dVar);
            } else if (iX != 3) {
                cVar.b0();
                cVar.c0();
            } else {
                bVarE2 = C5681d.e(cVar, dVar);
            }
        }
        cVar.k();
        return new k(aVarC, aVarC2, bVarE, bVarE2);
    }
}
