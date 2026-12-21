package p303x2;

import android.graphics.PointF;
import java.io.IOException;
import p316y2.c;

/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class y implements J<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f60370a = new y();

    private y() {
    }

    @Override // p303x2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(c cVar, float f10) throws IOException {
        c.b bVarU = cVar.U();
        if (bVarU == c.b.BEGIN_ARRAY) {
            return p.e(cVar, f10);
        }
        if (bVarU == c.b.BEGIN_OBJECT) {
            return p.e(cVar, f10);
        }
        if (bVarU == c.b.NUMBER) {
            PointF pointF = new PointF(((float) cVar.I()) * f10, ((float) cVar.I()) * f10);
            while (cVar.D()) {
                cVar.c0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarU);
    }
}
