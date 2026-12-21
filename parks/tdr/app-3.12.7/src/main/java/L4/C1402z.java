package L4;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: L4.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C1402z extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f6592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f6593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final C1402z f6594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Collection f6595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C f6596e;

    C1402z(C c10, Object obj, Collection collection, C1402z c1402z) {
        this.f6596e = c10;
        this.f6592a = obj;
        this.f6593b = collection;
        this.f6594c = c1402z;
        this.f6595d = c1402z == null ? null : c1402z.f6593b;
    }

    final void a() {
        C1402z c1402z = this.f6594c;
        if (c1402z != null) {
            c1402z.a();
            return;
        }
        C c10 = this.f6596e;
        c10.f5396c.put(this.f6592a, this.f6593b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzb();
        boolean zIsEmpty = this.f6593b.isEmpty();
        boolean zAdd = this.f6593b.add(obj);
        if (zAdd) {
            this.f6596e.f5397d++;
            if (zIsEmpty) {
                a();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f6593b.addAll(collection);
        if (zAddAll) {
            int size2 = this.f6593b.size();
            this.f6596e.f5397d += size2 - size;
            if (size == 0) {
                a();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f6593b.clear();
        this.f6596e.f5397d -= size;
        d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zzb();
        return this.f6593b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.f6593b.containsAll(collection);
    }

    final void d() {
        C1402z c1402z = this.f6594c;
        if (c1402z != null) {
            c1402z.d();
        } else if (this.f6593b.isEmpty()) {
            C c10 = this.f6596e;
            c10.f5396c.remove(this.f6592a);
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.f6593b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.f6593b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new C1391y(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        zzb();
        boolean zRemove = this.f6593b.remove(obj);
        if (zRemove) {
            this.f6596e.f5397d--;
            d();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f6593b.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.f6593b.size();
            this.f6596e.f5397d += size2 - size;
            d();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f6593b.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.f6593b.size();
            this.f6596e.f5397d += size2 - size;
            d();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.f6593b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.f6593b.toString();
    }

    final void zzb() {
        C1402z c1402z = this.f6594c;
        if (c1402z != null) {
            c1402z.zzb();
            C1402z c1402z2 = this.f6594c;
            if (c1402z2.f6593b != this.f6595d) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f6593b.isEmpty()) {
            C c10 = this.f6596e;
            Collection collection = (Collection) c10.f5396c.get(this.f6592a);
            if (collection != null) {
                this.f6593b = collection;
            }
        }
    }
}
