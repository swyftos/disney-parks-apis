package p303x2;

import com.disney.id.android.Guest;
import java.io.IOException;
import java.util.ArrayList;
import p238s2.d;
import p264u2.n;
import p316y2.c;

/* JADX INFO: renamed from: x2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C5687j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60343a = c.a.a("ch", "size", "w", "style", "fFamily", Guest.DATA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f60344b = c.a.a("shapes");

    static d a(c cVar, p173n2.d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.h();
        double dI = 0.0d;
        String strS = null;
        String strS2 = null;
        char cCharAt = 0;
        double dI2 = 0.0d;
        while (cVar.D()) {
            int iX = cVar.X(f60343a);
            if (iX == 0) {
                cCharAt = cVar.S().charAt(0);
            } else if (iX == 1) {
                dI2 = cVar.I();
            } else if (iX == 2) {
                dI = cVar.I();
            } else if (iX == 3) {
                strS = cVar.S();
            } else if (iX == 4) {
                strS2 = cVar.S();
            } else if (iX != 5) {
                cVar.b0();
                cVar.c0();
            } else {
                cVar.h();
                while (cVar.D()) {
                    if (cVar.X(f60344b) != 0) {
                        cVar.b0();
                        cVar.c0();
                    } else {
                        cVar.c();
                        while (cVar.D()) {
                            arrayList.add((n) C5684g.a(cVar, dVar));
                        }
                        cVar.i();
                    }
                }
                cVar.k();
            }
        }
        cVar.k();
        return new d(arrayList, cCharAt, dI2, dI, strS, strS2);
    }
}
