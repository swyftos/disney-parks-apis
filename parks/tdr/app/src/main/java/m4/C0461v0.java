package M4;

import java.util.Iterator;

/* JADX INFO: renamed from: M4.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0461v0 extends AbstractC0297g0 {
    private final transient AbstractC0286f0 c;
    private final transient AbstractC0263d0 d;

    C0461v0(AbstractC0286f0 abstractC0286f0, AbstractC0263d0 abstractC0263d0) {
        this.c = abstractC0286f0;
        this.d = abstractC0263d0;
    }

    @Override // M4.Y
    final int a(Object[] objArr, int i) {
        return this.d.a(objArr, i);
    }

    @Override // M4.Y, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.get(obj) != null;
    }

    @Override // M4.Y
    /* JADX INFO: renamed from: h */
    public final B0 iterator() {
        return this.d.listIterator(0);
    }

    @Override // M4.Y, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
