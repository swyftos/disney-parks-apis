package ne;

import android.graphics.PointF;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class i implements n0<ie.b> {
    public static final i a = new i();
    private static final oe.c.a b = oe.c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private i() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ie.b a(oe.c cVar, float f) throws IOException {
        ie.b.a aVar = ie.b.a.CENTER;
        cVar.n();
        ie.b.a aVar2 = aVar;
        String strP = null;
        String strP2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fH = 0.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        float fH4 = 0.0f;
        int iK = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zD = true;
        while (cVar.w()) {
            switch (cVar.Y(b)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strP = cVar.P();
                    break;
                case 1:
                    strP2 = cVar.P();
                    break;
                case 2:
                    fH = (float) cVar.H();
                    break;
                case 3:
                    int iK2 = cVar.K();
                    aVar2 = ie.b.a.CENTER;
                    if (iK2 <= aVar2.ordinal() && iK2 >= 0) {
                        aVar2 = ie.b.a.values()[iK2];
                    }
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    iK = cVar.K();
                    break;
                case 5:
                    fH2 = (float) cVar.H();
                    break;
                case 6:
                    fH3 = (float) cVar.H();
                    break;
                case 7:
                    iD = s.d(cVar);
                    break;
                case 8:
                    iD2 = s.d(cVar);
                    break;
                case 9:
                    fH4 = (float) cVar.H();
                    break;
                case 10:
                    zD = cVar.D();
                    break;
                case 11:
                    cVar.b();
                    PointF pointF3 = new PointF(((float) cVar.H()) * f, ((float) cVar.H()) * f);
                    cVar.q();
                    pointF = pointF3;
                    break;
                case 12:
                    cVar.b();
                    PointF pointF4 = new PointF(((float) cVar.H()) * f, ((float) cVar.H()) * f);
                    cVar.q();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        cVar.u();
        return new ie.b(strP, strP2, fH, aVar2, iK, fH2, fH3, iD, iD2, fH4, zD, pointF, pointF2);
    }
}
