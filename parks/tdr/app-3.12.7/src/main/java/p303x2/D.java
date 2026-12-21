package p303x2;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p238s2.a;
import p264u2.l;
import p316y2.c;
import p329z2.g;

/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class D implements J<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f60324a = new D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f60325b = c.a.a("c", "v", "i", "o");

    private D() {
    }

    @Override // p303x2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l a(c cVar, float f10) throws IOException {
        if (cVar.U() == c.b.BEGIN_ARRAY) {
            cVar.c();
        }
        cVar.h();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zH = false;
        while (cVar.D()) {
            int iX = cVar.X(f60325b);
            if (iX == 0) {
                zH = cVar.H();
            } else if (iX == 1) {
                listF = p.f(cVar, f10);
            } else if (iX == 2) {
                listF2 = p.f(cVar, f10);
            } else if (iX != 3) {
                cVar.b0();
                cVar.c0();
            } else {
                listF3 = p.f(cVar, f10);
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
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = listF.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new a(g.a(listF.get(i11), listF3.get(i11)), g.a(pointF2, listF2.get(i10)), pointF2));
        }
        if (zH) {
            PointF pointF3 = listF.get(0);
            int i12 = size - 1;
            arrayList.add(new a(g.a(listF.get(i12), listF3.get(i12)), g.a(pointF3, listF2.get(0)), pointF3));
        }
        return new l(pointF, zH, arrayList);
    }
}
