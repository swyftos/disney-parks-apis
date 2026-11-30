package je;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class c extends p<ke.d, ke.d> {
    public c(List<qe.a<ke.d>> list) {
        super(c(list));
    }

    private static qe.a<ke.d> b(qe.a<ke.d> aVar) {
        ke.d dVar = aVar.b;
        ke.d dVar2 = aVar.c;
        if (dVar == null || dVar2 == null || dVar.e().length == dVar2.e().length) {
            return aVar;
        }
        float[] fArrD = d(dVar.e(), dVar2.e());
        return aVar.b(dVar.b(fArrD), dVar2.b(fArrD));
    }

    private static List<qe.a<ke.d>> c(List<qe.a<ke.d>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, b(list.get(i)));
        }
        return list;
    }

    static float[] d(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // je.o
    public ee.a<ke.d, ke.d> a() {
        return new ee.e(this.a);
    }

    @Override // je.p, je.o
    public /* bridge */ /* synthetic */ boolean isStatic() {
        return super.isStatic();
    }

    @Override // je.p, je.o
    public /* bridge */ /* synthetic */ List q() {
        return super.q();
    }

    @Override // je.p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
