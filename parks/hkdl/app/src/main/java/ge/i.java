package ge;

import android.graphics.PointF;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i implements n0<be.b> {
    public static final i a = new i();
    private static final he.c.a b = he.c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private i() {
    }

    @Override // ge.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public be.b a(he.c cVar, float f) throws IOException {
        be.b.a aVar = be.b.a.CENTER;
        cVar.f();
        be.b.a aVar2 = aVar;
        String strB = null;
        String strB2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        int iY = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zQ = true;
        while (cVar.l()) {
            switch (cVar.S(b)) {
                case 0:
                    strB = cVar.B();
                    break;
                case 1:
                    strB2 = cVar.B();
                    break;
                case 2:
                    fS = (float) cVar.s();
                    break;
                case 3:
                    int iY2 = cVar.y();
                    aVar2 = be.b.a.CENTER;
                    if (iY2 <= aVar2.ordinal() && iY2 >= 0) {
                        aVar2 = be.b.a.values()[iY2];
                    }
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    iY = cVar.y();
                    break;
                case 5:
                    fS2 = (float) cVar.s();
                    break;
                case 6:
                    fS3 = (float) cVar.s();
                    break;
                case 7:
                    iD = s.d(cVar);
                    break;
                case 8:
                    iD2 = s.d(cVar);
                    break;
                case 9:
                    fS4 = (float) cVar.s();
                    break;
                case 10:
                    zQ = cVar.q();
                    break;
                case 11:
                    cVar.b();
                    PointF pointF3 = new PointF(((float) cVar.s()) * f, ((float) cVar.s()) * f);
                    cVar.i();
                    pointF = pointF3;
                    break;
                case 12:
                    cVar.b();
                    PointF pointF4 = new PointF(((float) cVar.s()) * f, ((float) cVar.s()) * f);
                    cVar.i();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.T();
                    cVar.V();
                    break;
            }
        }
        cVar.k();
        return new be.b(strB, strB2, fS, aVar2, iY, fS2, fS3, iD, iD2, fS4, zQ, pointF, pointF2);
    }
}
