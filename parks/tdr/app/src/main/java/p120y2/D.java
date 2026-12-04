package p120y2;

import A2.g;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p097t2.a;
import p106v2.l;
import p125z2.c;

/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class D implements J<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f21680a = new D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21681b = c.a.a("c", "v", "i", "o");

    private D() {
    }

    @Override // p120y2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l a(c cVar, float f5) throws IOException {
        if (cVar.U() == c.b.BEGIN_ARRAY) {
            cVar.c();
        }
        cVar.h();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zG = false;
        while (cVar.E()) {
            int iZ = cVar.Z(f21681b);
            if (iZ == 0) {
                zG = cVar.G();
            } else if (iZ == 1) {
                listF = p.f(cVar, f5);
            } else if (iZ == 2) {
                listF2 = p.f(cVar, f5);
            } else if (iZ != 3) {
                cVar.b0();
                cVar.j0();
            } else {
                listF3 = p.f(cVar, f5);
            }
        }
        cVar.k();
        if (cVar.U() == c.b.END_ARRAY) {
            cVar.i();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new l(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i5 = 1; i5 < size; i5++) {
            PointF pointF2 = listF.get(i5);
            int i6 = i5 - 1;
            arrayList.add(new a(g.a(listF.get(i6), listF3.get(i6)), g.a(pointF2, listF2.get(i5)), pointF2));
        }
        if (zG) {
            PointF pointF3 = listF.get(0);
            int i7 = size - 1;
            arrayList.add(new a(g.a(listF.get(i7), listF3.get(i7)), g.a(pointF3, listF2.get(0)), pointF3));
        }
        return new l(pointF, zG, arrayList);
    }
}
