package N4;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class M5 extends N5 {
    final transient int c;
    final transient int d;
    final /* synthetic */ N5 e;

    M5(N5 n9, int i, int i2) {
        this.e = n9;
        this.c = i;
        this.d = i2;
    }

    @Override // N4.M4
    final int d() {
        return this.e.g() + this.c + this.d;
    }

    @Override // N4.M4
    final int g() {
        return this.e.g() + this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        G1.a(i, this.d, "index");
        return this.e.get(i + this.c);
    }

    @Override // N4.M4
    final Object[] h() {
        return this.e.h();
    }

    @Override // N4.N5
    /* JADX INFO: renamed from: i */
    public final N5 subList(int i, int i2) {
        G1.c(i, i2, this.d);
        N5 n9 = this.e;
        int i3 = this.c;
        return n9.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // N4.N5, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
