package p120y2;

import android.graphics.PointF;
import java.io.IOException;
import p125z2.c;

/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class y implements J<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f21726a = new y();

    private y() {
    }

    @Override // p120y2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(c cVar, float f5) throws IOException {
        c.b bVarU = cVar.U();
        if (bVarU == c.b.BEGIN_ARRAY) {
            return p.e(cVar, f5);
        }
        if (bVarU == c.b.BEGIN_OBJECT) {
            return p.e(cVar, f5);
        }
        if (bVarU == c.b.NUMBER) {
            PointF pointF = new PointF(((float) cVar.O()) * f5, ((float) cVar.O()) * f5);
            while (cVar.E()) {
                cVar.j0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarU);
    }
}
