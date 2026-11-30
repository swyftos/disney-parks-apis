package ne;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class h0 implements n0<ke.o> {
    public static final h0 a = new h0();
    private static final oe.c.a b = oe.c.a.a("c", "v", "i", "o");

    private h0() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ke.o a(oe.c cVar, float f) throws IOException {
        if (cVar.V() == oe.c.b.BEGIN_ARRAY) {
            cVar.b();
        }
        cVar.n();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zD = false;
        while (cVar.w()) {
            int iY = cVar.Y(b);
            if (iY == 0) {
                zD = cVar.D();
            } else if (iY == 1) {
                listF = s.f(cVar, f);
            } else if (iY == 2) {
                listF2 = s.f(cVar, f);
            } else if (iY != 3) {
                cVar.b0();
                cVar.c0();
            } else {
                listF3 = s.f(cVar, f);
            }
        }
        cVar.u();
        if (cVar.V() == oe.c.b.END_ARRAY) {
            cVar.q();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new ke.o(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listF.get(i);
            int i2 = i - 1;
            arrayList.add(new ie.a(pe.j.a(listF.get(i2), listF3.get(i2)), pe.j.a(pointF2, listF2.get(i)), pointF2));
        }
        if (zD) {
            PointF pointF3 = listF.get(0);
            int i3 = size - 1;
            arrayList.add(new ie.a(pe.j.a(listF.get(i3), listF3.get(i3)), pe.j.a(pointF3, listF2.get(0)), pointF3));
        }
        return new ke.o(pointF, zD, arrayList);
    }
}
