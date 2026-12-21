package L4;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class A0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f5358a;

    A0(Iterator it) {
        it.getClass();
        this.f5358a = it;
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5358a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f5358a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5358a.remove();
    }
}
