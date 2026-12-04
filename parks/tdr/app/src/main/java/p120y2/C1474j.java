package p120y2;

import com.disney.id.android.Guest;
import java.io.IOException;
import java.util.ArrayList;
import p097t2.d;
import p106v2.n;
import p125z2.c;

/* JADX INFO: renamed from: y2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1474j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21699a = c.a.a("ch", "size", "w", "style", "fFamily", Guest.DATA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21700b = c.a.a("shapes");

    static d a(c cVar, p072o2.d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.h();
        double dO = 0.0d;
        String strR = null;
        String strR2 = null;
        char cCharAt = 0;
        double dO2 = 0.0d;
        while (cVar.E()) {
            int iZ = cVar.Z(f21699a);
            if (iZ == 0) {
                cCharAt = cVar.R().charAt(0);
            } else if (iZ == 1) {
                dO2 = cVar.O();
            } else if (iZ == 2) {
                dO = cVar.O();
            } else if (iZ == 3) {
                strR = cVar.R();
            } else if (iZ == 4) {
                strR2 = cVar.R();
            } else if (iZ != 5) {
                cVar.b0();
                cVar.j0();
            } else {
                cVar.h();
                while (cVar.E()) {
                    if (cVar.Z(f21700b) != 0) {
                        cVar.b0();
                        cVar.j0();
                    } else {
                        cVar.c();
                        while (cVar.E()) {
                            arrayList.add((n) C1471g.a(cVar, dVar));
                        }
                        cVar.i();
                    }
                }
                cVar.k();
            }
        }
        cVar.k();
        return new d(arrayList, cCharAt, dO2, dO, strR, strR2);
    }
}
