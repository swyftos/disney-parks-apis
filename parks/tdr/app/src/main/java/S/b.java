package S;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ArraySet.jvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0013\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\fB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0017J\u0015\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0001\u0010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b\u001e\u0010\"J\u001a\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b1\u00100J\u001d\u00102\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b2\u00100J\u001d\u00103\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b3\u00100R\"\u0010:\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u0010?R\"\u0010D\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010&\"\u0004\bC\u0010\u0007R\u0014\u0010F\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010&¨\u0006G"}, d2 = {"LS/b;", "E", "", "", "", "capacity", "<init>", "(I)V", "Lza/G;", "clear", "()V", "minimumCapacity", "a", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "key", "indexOf", "(Ljava/lang/Object;)I", "index", "t", "(I)Ljava/lang/Object;", "isEmpty", "()Z", "add", "remove", "k", "", "toArray", "()[Ljava/lang/Object;", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "iterator", "()Ljava/util/Iterator;", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "addAll", "removeAll", "retainAll", "", "[I", "g", "()[I", "r", "([I)V", "hashes", "b", "[Ljava/lang/Object;", "d", "n", "([Ljava/lang/Object;)V", "c", "I", "i", "s", "_size", "h", "size", "collection"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class b<E> implements Collection<E>, Set<E>, La.b, La.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int[] hashes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object[] array;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int _size;

    /* JADX INFO: compiled from: ArraySet.jvm.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LS/b$a;", "LS/g;", "<init>", "(LS/b;)V", "", "index", "a", "(I)Ljava/lang/Object;", "Lza/G;", "b", "(I)V", "collection"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private final class a extends g<E> {
        public a() {
            super(b.this.i());
        }

        @Override // S.g
        protected E a(int index) {
            return b.this.t(index);
        }

        @Override // S.g
        protected void b(int index) {
            b.this.k(index);
        }
    }

    public b() {
        this(0, 1, null);
    }

    public final void a(int minimumCapacity) {
        int i5 = i();
        if (getHashes().length < minimumCapacity) {
            int[] hashes = getHashes();
            Object[] array = getArray();
            d.a(this, minimumCapacity);
            if (i() > 0) {
                kotlin.collections.j.j(hashes, getHashes(), 0, 0, i(), 6, (Object) null);
                kotlin.collections.j.k(array, getArray(), 0, 0, i(), 6, (Object) null);
            }
        }
        if (i() != i5) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E element) {
        int i5;
        int iC;
        int i6 = i();
        if (element == null) {
            iC = d.d(this);
            i5 = 0;
        } else {
            int iHashCode = element.hashCode();
            i5 = iHashCode;
            iC = d.c(this, element, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i7 = ~iC;
        if (i6 >= getHashes().length) {
            int i8 = 8;
            if (i6 >= 8) {
                i8 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i8 = 4;
            }
            int[] hashes = getHashes();
            Object[] array = getArray();
            d.a(this, i8);
            if (i6 != i()) {
                throw new ConcurrentModificationException();
            }
            if (!(getHashes().length == 0)) {
                kotlin.collections.j.j(hashes, getHashes(), 0, 0, hashes.length, 6, (Object) null);
                kotlin.collections.j.k(array, getArray(), 0, 0, array.length, 6, (Object) null);
            }
        }
        if (i7 < i6) {
            int i9 = i7 + 1;
            kotlin.collections.j.f(getHashes(), getHashes(), i9, i7, i6);
            kotlin.collections.j.h(getArray(), getArray(), i9, i7, i6);
        }
        if (i6 != i() || i7 >= getHashes().length) {
            throw new ConcurrentModificationException();
        }
        getHashes()[i7] = i5;
        getArray()[i7] = element;
        s(i() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> elements) {
        t.f(elements, "elements");
        a(i() + elements.size());
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (i() != 0) {
            r(T.a.f4224a);
            n(T.a.f4226c);
            s(0);
        }
        if (i() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object element) {
        return indexOf(element) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<? extends Object> elements) {
        t.f(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object[] getArray() {
        return this.array;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Set) || size() != ((Set) other).size()) {
            return false;
        }
        try {
            int i5 = i();
            for (int i6 = 0; i6 < i5; i6++) {
                if (!((Set) other).contains(t(i6))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int[] getHashes() {
        return this.hashes;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public int get_size() {
        return this._size;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] hashes = getHashes();
        int i5 = i();
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += hashes[i7];
        }
        return i6;
    }

    public final int i() {
        return this._size;
    }

    public final int indexOf(Object key) {
        return key == null ? d.d(this) : d.c(this, key, key.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return i() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new a();
    }

    public final E k(int index) {
        int i5;
        Object[] objArr;
        int i6 = i();
        E e5 = (E) getArray()[index];
        if (i6 <= 1) {
            clear();
            return e5;
        }
        int i7 = i6 - 1;
        if (getHashes().length <= 8 || i() >= getHashes().length / 3) {
            if (index < i7) {
                int i8 = index + 1;
                kotlin.collections.j.f(getHashes(), getHashes(), index, i8, i6);
                kotlin.collections.j.h(getArray(), getArray(), index, i8, i6);
            }
            getArray()[i7] = null;
        } else {
            int i9 = i() > 8 ? i() + (i() >> 1) : 8;
            int[] hashes = getHashes();
            Object[] array = getArray();
            d.a(this, i9);
            if (index > 0) {
                kotlin.collections.j.j(hashes, getHashes(), 0, 0, index, 6, (Object) null);
                objArr = array;
                kotlin.collections.j.k(objArr, getArray(), 0, 0, index, 6, (Object) null);
                i5 = index;
            } else {
                i5 = index;
                objArr = array;
            }
            if (i5 < i7) {
                int i10 = i5 + 1;
                kotlin.collections.j.f(hashes, getHashes(), i5, i10, i6);
                kotlin.collections.j.h(objArr, getArray(), i5, i10, i6);
            }
        }
        if (i6 != i()) {
            throw new ConcurrentModificationException();
        }
        s(i7);
        return e5;
    }

    public final void n(Object[] objArr) {
        t.f(objArr, "<set-?>");
        this.array = objArr;
    }

    public final void r(int[] iArr) {
        t.f(iArr, "<set-?>");
        this.hashes = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf < 0) {
            return false;
        }
        k(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<? extends Object> elements) {
        t.f(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<? extends Object> elements) {
        t.f(elements, "elements");
        boolean z4 = false;
        for (int i5 = i() - 1; -1 < i5; i5--) {
            if (!q.Z(elements, getArray()[i5])) {
                k(i5);
                z4 = true;
            }
        }
        return z4;
    }

    public final void s(int i5) {
        this._size = i5;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return get_size();
    }

    public final E t(int index) {
        return (E) getArray()[index];
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return kotlin.collections.j.m(this.array, 0, this._size);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i() * 14);
        sb.append('{');
        int i5 = i();
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            E eT = t(i6);
            if (eT != this) {
                sb.append(eT);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        t.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public b(int i5) {
        this.hashes = T.a.f4224a;
        this.array = T.a.f4226c;
        if (i5 > 0) {
            d.a(this, i5);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] array) {
        t.f(array, "array");
        T[] tArr = (T[]) c.a(array, this._size);
        kotlin.collections.j.h(this.array, tArr, 0, 0, this._size);
        t.e(tArr, "result");
        return tArr;
    }

    public /* synthetic */ b(int i5, int i6, kotlin.jvm.internal.k kVar) {
        this((i6 & 1) != 0 ? 0 : i5);
    }
}
