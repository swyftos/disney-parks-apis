package L4;

import java.util.Objects;

/* JADX INFO: renamed from: L4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0203l extends AbstractC0197f {
    static final AbstractC0197f f = new C0203l(new Object[0], 0);
    final transient Object[] d;
    private final transient int e;

    C0203l(Object[] objArr, int i) {
        this.d = objArr;
        this.e = i;
    }

    @Override // L4.AbstractC0197f, L4.AbstractC0194c
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.d, 0, objArr, 0, this.e);
        return this.e;
    }

    @Override // L4.AbstractC0194c
    final int d() {
        return this.e;
    }

    @Override // L4.AbstractC0194c
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Y.a(i, this.e, "index");
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // L4.AbstractC0194c
    final Object[] h() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
