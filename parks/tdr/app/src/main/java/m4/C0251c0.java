package M4;

import java.util.List;

/* JADX INFO: renamed from: M4.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0251c0 extends AbstractC0263d0 {
    final transient int d;
    final transient int e;
    final /* synthetic */ AbstractC0263d0 f;

    C0251c0(AbstractC0263d0 abstractC0263d0, int i, int i2) {
        this.f = abstractC0263d0;
        this.d = i;
        this.e = i2;
    }

    @Override // M4.Y
    final int d() {
        return this.f.g() + this.d + this.e;
    }

    @Override // M4.Y
    final int g() {
        return this.f.g() + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C0384o.a(i, this.e, "index");
        return this.f.get(i + this.d);
    }

    @Override // M4.Y
    final Object[] i() {
        return this.f.i();
    }

    @Override // M4.AbstractC0263d0
    /* JADX INFO: renamed from: j */
    public final AbstractC0263d0 subList(int i, int i2) {
        C0384o.d(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }

    @Override // M4.AbstractC0263d0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
