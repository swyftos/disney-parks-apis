package ce;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c extends p<de.d, de.d> {
    public c(List<je.a<de.d>> list) {
        super(b(list));
    }

    private static je.a<de.d> a(je.a<de.d> aVar) {
        de.d dVar = aVar.b;
        de.d dVar2 = aVar.c;
        if (dVar == null || dVar2 == null || dVar.e().length == dVar2.e().length) {
            return aVar;
        }
        float[] fArrC = c(dVar.e(), dVar2.e());
        return aVar.b(dVar.b(fArrC), dVar2.b(fArrC));
    }

    private static List<je.a<de.d>> b(List<je.a<de.d>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, a(list.get(i)));
        }
        return list;
    }

    static float[] c(float[] fArr, float[] fArr2) {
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

    @Override // ce.p, ce.o
    public /* bridge */ /* synthetic */ List i() {
        return super.i();
    }

    @Override // ce.p, ce.o
    public /* bridge */ /* synthetic */ boolean isStatic() {
        return super.isStatic();
    }

    @Override // ce.o
    public xd.a<de.d, de.d> j() {
        return new xd.e(this.a);
    }

    @Override // ce.p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
