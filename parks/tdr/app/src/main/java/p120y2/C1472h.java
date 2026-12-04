package p120y2;

import java.io.IOException;
import p097t2.b;
import p123z0.e;
import p125z2.c;

/* JADX INFO: renamed from: y2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1472h implements J<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1472h f21696a = new C1472h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21697b = c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private C1472h() {
    }

    @Override // p120y2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(c cVar, float f5) throws IOException {
        b.a aVar = b.a.CENTER;
        cVar.h();
        b.a aVar2 = aVar;
        String strR = null;
        String strR2 = null;
        float fO = 0.0f;
        float fO2 = 0.0f;
        float fO3 = 0.0f;
        float fO4 = 0.0f;
        int iP = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zG = true;
        while (cVar.E()) {
            switch (cVar.Z(f21697b)) {
                case 0:
                    strR = cVar.R();
                    break;
                case 1:
                    strR2 = cVar.R();
                    break;
                case 2:
                    fO = (float) cVar.O();
                    break;
                case 3:
                    int iP2 = cVar.P();
                    aVar2 = b.a.CENTER;
                    if (iP2 <= aVar2.ordinal() && iP2 >= 0) {
                        aVar2 = b.a.values()[iP2];
                    }
                    break;
                case 4:
                    iP = cVar.P();
                    break;
                case 5:
                    fO2 = (float) cVar.O();
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fO3 = (float) cVar.O();
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    iD = p.d(cVar);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    iD2 = p.d(cVar);
                    break;
                case 9:
                    fO4 = (float) cVar.O();
                    break;
                case 10:
                    zG = cVar.G();
                    break;
                default:
                    cVar.b0();
                    cVar.j0();
                    break;
            }
        }
        cVar.k();
        return new b(strR, strR2, fO, aVar2, iP, fO2, fO3, iD, iD2, fO4, zG);
    }
}
