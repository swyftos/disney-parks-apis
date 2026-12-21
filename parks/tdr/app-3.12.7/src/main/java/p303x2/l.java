package p303x2;

import android.graphics.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p264u2.c;
import p329z2.g;

/* JADX INFO: compiled from: GradientColorParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l implements J<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f60346a;

    public l(int i10) {
        this.f60346a = i10;
    }

    private void b(c cVar, List<Float> list) {
        int i10 = this.f60346a * 4;
        if (list.size() <= i10) {
            return;
        }
        int size = (list.size() - i10) / 2;
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int i11 = 0;
        while (i10 < list.size()) {
            if (i10 % 2 == 0) {
                dArr[i11] = list.get(i10).floatValue();
            } else {
                dArr2[i11] = list.get(i10).floatValue();
                i11++;
            }
            i10++;
        }
        for (int i12 = 0; i12 < cVar.c(); i12++) {
            int i13 = cVar.a()[i12];
            cVar.a()[i12] = Color.argb(c(cVar.b()[i12], dArr, dArr2), Color.red(i13), Color.green(i13), Color.blue(i13));
        }
    }

    private int c(double d10, double[] dArr, double[] dArr2) {
        double dJ;
        for (int i10 = 1; i10 < dArr.length; i10++) {
            int i11 = i10 - 1;
            double d11 = dArr[i11];
            double d12 = dArr[i10];
            if (d12 >= d10) {
                dJ = g.j(dArr2[i11], dArr2[i10], g.b((d10 - d11) / (d12 - d11), 0.0d, 1.0d));
                return (int) (dJ * 255.0d);
            }
        }
        dJ = dArr2[dArr2.length - 1];
        return (int) (dJ * 255.0d);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    @Override // p303x2.J
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c a(p316y2.c cVar, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z10 = cVar.U() == y2.c.b.BEGIN_ARRAY;
        if (z10) {
            cVar.c();
        }
        while (cVar.D()) {
            arrayList.add(Float.valueOf((float) cVar.I()));
        }
        if (z10) {
            cVar.i();
        }
        if (this.f60346a == -1) {
            this.f60346a = arrayList.size() / 4;
        }
        int i10 = this.f60346a;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f60346a * 4; i13++) {
            int i14 = i13 / 4;
            double dFloatValue = arrayList.get(i13).floatValue();
            int i15 = i13 % 4;
            if (i15 != 0) {
                if (i15 == 1) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 2) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 3) {
                    iArr[i14] = Color.argb(255, i11, i12, (int) (dFloatValue * 255.0d));
                }
            } else if (i14 > 0) {
                float f11 = (float) dFloatValue;
                if (fArr[i14 - 1] >= f11) {
                    fArr[i14] = f11 + 0.01f;
                } else {
                    fArr[i14] = (float) dFloatValue;
                }
            } else {
                fArr[i14] = (float) dFloatValue;
            }
        }
        c cVar2 = new c(fArr, iArr);
        b(cVar2, arrayList);
        return cVar2;
    }
}
