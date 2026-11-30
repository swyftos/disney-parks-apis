package ne;

import android.graphics.PointF;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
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
        String strU = null;
        String strU2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fK = 0.0f;
        float fK2 = 0.0f;
        float fK3 = 0.0f;
        float fK4 = 0.0f;
        int iM = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zH = true;
        while (cVar.F()) {
            switch (cVar.d0(b)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strU = cVar.U();
                    break;
                case 1:
                    strU2 = cVar.U();
                    break;
                case 2:
                    fK = (float) cVar.K();
                    break;
                case 3:
                    int iM2 = cVar.M();
                    aVar2 = ie.b.a.CENTER;
                    if (iM2 <= aVar2.ordinal() && iM2 >= 0) {
                        aVar2 = ie.b.a.values()[iM2];
                    }
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    iM = cVar.M();
                    break;
                case 5:
                    fK2 = (float) cVar.K();
                    break;
                case 6:
                    fK3 = (float) cVar.K();
                    break;
                case 7:
                    iD = s.d(cVar);
                    break;
                case 8:
                    iD2 = s.d(cVar);
                    break;
                case 9:
                    fK4 = (float) cVar.K();
                    break;
                case 10:
                    zH = cVar.H();
                    break;
                case 11:
                    cVar.b();
                    PointF pointF3 = new PointF(((float) cVar.K()) * f, ((float) cVar.K()) * f);
                    cVar.q();
                    pointF = pointF3;
                    break;
                case 12:
                    cVar.b();
                    PointF pointF4 = new PointF(((float) cVar.K()) * f, ((float) cVar.K()) * f);
                    cVar.q();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.i0();
                    cVar.j0();
                    break;
            }
        }
        cVar.E();
        return new ie.b(strU, strU2, fK, aVar2, iM, fK2, fK3, iD, iD2, fK4, zH, pointF, pointF2);
    }
}
