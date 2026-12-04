package p120y2;

import A2.g;
import android.graphics.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p106v2.c;

/* JADX INFO: compiled from: GradientColorParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l implements J<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21702a;

    public l(int i5) {
        this.f21702a = i5;
    }

    private void b(c cVar, List<Float> list) {
        int i5 = this.f21702a * 4;
        if (list.size() <= i5) {
            return;
        }
        int size = (list.size() - i5) / 2;
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int i6 = 0;
        while (i5 < list.size()) {
            if (i5 % 2 == 0) {
                dArr[i6] = list.get(i5).floatValue();
            } else {
                dArr2[i6] = list.get(i5).floatValue();
                i6++;
            }
            i5++;
        }
        for (int i7 = 0; i7 < cVar.c(); i7++) {
            int i8 = cVar.a()[i7];
            cVar.a()[i7] = Color.argb(c(cVar.b()[i7], dArr, dArr2), Color.red(i8), Color.green(i8), Color.blue(i8));
        }
    }

    private int c(double d5, double[] dArr, double[] dArr2) {
        double dJ;
        for (int i5 = 1; i5 < dArr.length; i5++) {
            int i6 = i5 - 1;
            double d6 = dArr[i6];
            double d7 = dArr[i5];
            if (d7 >= d5) {
                dJ = g.j(dArr2[i6], dArr2[i5], g.b((d5 - d6) / (d7 - d6), 0.0d, 1.0d));
                return (int) (dJ * 255.0d);
            }
        }
        dJ = dArr2[dArr2.length - 1];
        return (int) (dJ * 255.0d);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    @Override // p120y2.J
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c a(p125z2.c cVar, float f5) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z4 = cVar.U() == z2.c.b.BEGIN_ARRAY;
        if (z4) {
            cVar.c();
        }
        while (cVar.E()) {
            arrayList.add(Float.valueOf((float) cVar.O()));
        }
        if (z4) {
            cVar.i();
        }
        if (this.f21702a == -1) {
            this.f21702a = arrayList.size() / 4;
        }
        int i5 = this.f21702a;
        float[] fArr = new float[i5];
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < this.f21702a * 4; i8++) {
            int i9 = i8 / 4;
            double dFloatValue = arrayList.get(i8).floatValue();
            int i10 = i8 % 4;
            if (i10 != 0) {
                if (i10 == 1) {
                    i6 = (int) (dFloatValue * 255.0d);
                } else if (i10 == 2) {
                    i7 = (int) (dFloatValue * 255.0d);
                } else if (i10 == 3) {
                    iArr[i9] = Color.argb(255, i6, i7, (int) (dFloatValue * 255.0d));
                }
            } else if (i9 > 0) {
                float f6 = (float) dFloatValue;
                if (fArr[i9 - 1] >= f6) {
                    fArr[i9] = f6 + 0.01f;
                } else {
                    fArr[i9] = (float) dFloatValue;
                }
            } else {
                fArr[i9] = (float) dFloatValue;
            }
        }
        c cVar2 = new c(fArr, iArr);
        b(cVar2, arrayList);
        return cVar2;
    }
}
