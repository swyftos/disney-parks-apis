package L4;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class B extends C1402z implements List {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C f5368f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    B(C c10, Object obj, List list, C1402z c1402z) {
        super(c10, obj, list, c1402z);
        this.f5368f = c10;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        zzb();
        boolean zIsEmpty = this.f6593b.isEmpty();
        ((List) this.f6593b).add(i10, obj);
        this.f5368f.f5397d++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f6593b).addAll(i10, collection);
        if (zAddAll) {
            int size2 = this.f6593b.size();
            this.f5368f.f5397d += size2 - size;
            if (size == 0) {
                a();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        zzb();
        return ((List) this.f6593b).get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.f6593b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.f6593b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new A(this);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        zzb();
        Object objRemove = ((List) this.f6593b).remove(i10);
        this.f5368f.f5397d--;
        d();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        zzb();
        return ((List) this.f6593b).set(i10, obj);
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        zzb();
        List listSubList = ((List) this.f6593b).subList(i10, i11);
        C1402z c1402z = this.f6594c;
        if (c1402z == null) {
            c1402z = this;
        }
        return this.f5368f.h(this.f6592a, listSubList, c1402z);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        zzb();
        return new A(this, i10);
    }
}
