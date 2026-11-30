package ge;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class h0 implements n0<de.o> {
    public static final h0 a = new h0();
    private static final he.c.a b = he.c.a.a("c", "v", "i", "o");

    private h0() {
    }

    @Override // ge.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public de.o a(he.c cVar, float f) throws IOException {
        if (cVar.M() == he.c.b.BEGIN_ARRAY) {
            cVar.b();
        }
        cVar.f();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zQ = false;
        while (cVar.l()) {
            int iS = cVar.S(b);
            if (iS == 0) {
                zQ = cVar.q();
            } else if (iS == 1) {
                listF = s.f(cVar, f);
            } else if (iS == 2) {
                listF2 = s.f(cVar, f);
            } else if (iS != 3) {
                cVar.T();
                cVar.V();
            } else {
                listF3 = s.f(cVar, f);
            }
        }
        cVar.k();
        if (cVar.M() == he.c.b.END_ARRAY) {
            cVar.i();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new de.o(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listF.get(i);
            int i2 = i - 1;
            arrayList.add(new be.a(ie.j.a(listF.get(i2), listF3.get(i2)), ie.j.a(pointF2, listF2.get(i)), pointF2));
        }
        if (zQ) {
            PointF pointF3 = listF.get(0);
            int i3 = size - 1;
            arrayList.add(new be.a(ie.j.a(listF.get(i3), listF3.get(i3)), ie.j.a(pointF3, listF2.get(0)), pointF3));
        }
        return new de.o(pointF, zQ, arrayList);
    }
}
