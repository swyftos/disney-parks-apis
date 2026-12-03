package N4;

import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class T5 extends N5 {
    final /* synthetic */ U5 c;

    T5(U5 u9) {
        this.c = u9;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        G1.a(i, this.c.e, "index");
        U5 u9 = this.c;
        int i2 = i + i;
        Object obj = u9.d[i2];
        obj.getClass();
        Object obj2 = u9.d[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.e;
    }
}
