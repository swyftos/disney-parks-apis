package p303x2;

import java.io.IOException;
import p238s2.b;
import p314y0.e;
import p316y2.c;

/* JADX INFO: renamed from: x2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5685h implements J<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5685h f60340a = new C5685h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f60341b = c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private C5685h() {
    }

    @Override // p303x2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(c cVar, float f10) throws IOException {
        b.a aVar = b.a.CENTER;
        cVar.h();
        b.a aVar2 = aVar;
        String strS = null;
        String strS2 = null;
        float fI = 0.0f;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        float fI4 = 0.0f;
        int iK = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zH = true;
        while (cVar.D()) {
            switch (cVar.X(f60341b)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    strS2 = cVar.S();
                    break;
                case 2:
                    fI = (float) cVar.I();
                    break;
                case 3:
                    int iK2 = cVar.K();
                    aVar2 = b.a.CENTER;
                    if (iK2 <= aVar2.ordinal() && iK2 >= 0) {
                        aVar2 = b.a.values()[iK2];
                    }
                    break;
                case 4:
                    iK = cVar.K();
                    break;
                case 5:
                    fI2 = (float) cVar.I();
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fI3 = (float) cVar.I();
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    iD = p.d(cVar);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    iD2 = p.d(cVar);
                    break;
                case 9:
                    fI4 = (float) cVar.I();
                    break;
                case 10:
                    zH = cVar.H();
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        cVar.k();
        return new b(strS, strS2, fI, aVar2, iK, fI2, fI3, iD, iD2, fI4, zH);
    }
}
