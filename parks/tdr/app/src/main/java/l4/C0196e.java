package L4;

import java.util.List;

/* JADX INFO: renamed from: L4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0196e extends AbstractC0197f {
    final transient int d;
    final transient int e;
    final /* synthetic */ AbstractC0197f f;

    C0196e(AbstractC0197f abstractC0197f, int i, int i2) {
        this.f = abstractC0197f;
        this.d = i;
        this.e = i2;
    }

    @Override // L4.AbstractC0194c
    final int d() {
        return this.f.g() + this.d + this.e;
    }

    @Override // L4.AbstractC0194c
    final int g() {
        return this.f.g() + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Y.a(i, this.e, "index");
        return this.f.get(i + this.d);
    }

    @Override // L4.AbstractC0194c
    final Object[] h() {
        return this.f.h();
    }

    @Override // L4.AbstractC0197f
    /* JADX INFO: renamed from: i */
    public final AbstractC0197f subList(int i, int i2) {
        Y.c(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }

    @Override // L4.AbstractC0197f, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
