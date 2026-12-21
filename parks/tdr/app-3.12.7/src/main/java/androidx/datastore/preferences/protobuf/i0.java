package androidx.datastore.preferences.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class i0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<i0<K, V>.d> f18153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<K, V> f18154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile i0<K, V>.f f18156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<K, V> f18157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile i0<K, V>.c f18158f;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    class a<FieldDescriptorType> extends i0<FieldDescriptorType, Object> {
        a() {
            super(null);
        }

        @Override // androidx.datastore.preferences.protobuf.i0, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.i0
        public void q() {
            if (!p()) {
                for (int i10 = 0; i10 < k(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryJ = j(i10);
                    if (((C2294s.b) entryJ.getKey()).isRepeated()) {
                        entryJ.setValue(Collections.unmodifiableList((List) entryJ.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m()) {
                    if (((C2294s.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.q();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c extends i0<K, V>.f {
        private c() {
            super(i0.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(i0.this, null);
        }

        /* synthetic */ c(i0 i0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class d implements Map.Entry<K, V>, Comparable<i0<K, V>.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f18163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f18164b;

        d(i0 i0Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(i0<K, V>.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f18163a, entry.getKey()) && b(this.f18164b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f18163a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f18164b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f18163a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f18164b;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            i0.this.g();
            V v11 = this.f18164b;
            this.f18164b = v10;
            return v11;
        }

        public String toString() {
            return this.f18163a + "=" + this.f18164b;
        }

        d(K k10, V v10) {
            this.f18163a = k10;
            this.f18164b = v10;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class f extends AbstractSet<Map.Entry<K, V>> {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            i0.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            i0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = i0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(i0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            i0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return i0.this.size();
        }

        /* synthetic */ f(i0 i0Var, a aVar) {
            this();
        }
    }

    /* synthetic */ i0(a aVar) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int f(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f18153a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f18153a.get(i12).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(this.f18153a.get(i13).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f18153a.get(i12).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f18155c) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f18153a.isEmpty() || (this.f18153a instanceof ArrayList)) {
            return;
        }
        this.f18153a = new ArrayList(16);
    }

    private SortedMap<K, V> o() {
        g();
        if (this.f18154b.isEmpty() && !(this.f18154b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f18154b = treeMap;
            this.f18157e = treeMap.descendingMap();
        }
        return (SortedMap) this.f18154b;
    }

    static <FieldDescriptorType extends C2294s.b<FieldDescriptorType>> i0<FieldDescriptorType, Object> r() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V t(int i10) {
        g();
        V value = this.f18153a.remove(i10).getValue();
        if (!this.f18154b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = o().entrySet().iterator();
            this.f18153a.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f18153a.isEmpty()) {
            this.f18153a.clear();
        }
        if (this.f18154b.isEmpty()) {
            return;
        }
        this.f18154b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f18154b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f18156d == null) {
            this.f18156d = new f(this, null);
        }
        return this.f18156d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return super.equals(obj);
        }
        i0 i0Var = (i0) obj;
        int size = size();
        if (size != i0Var.size()) {
            return false;
        }
        int iK = k();
        if (iK != i0Var.k()) {
            return entrySet().equals(i0Var.entrySet());
        }
        for (int i10 = 0; i10 < iK; i10++) {
            if (!j(i10).equals(i0Var.j(i10))) {
                return false;
            }
        }
        if (iK != size) {
            return this.f18154b.equals(i0Var.f18154b);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? this.f18153a.get(iF).getValue() : this.f18154b.get(comparable);
    }

    Set<Map.Entry<K, V>> h() {
        if (this.f18158f == null) {
            this.f18158f = new c(this, null);
        }
        return this.f18158f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iK = k();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iK; i10++) {
            iHashCode += this.f18153a.get(i10).hashCode();
        }
        return l() > 0 ? iHashCode + this.f18154b.hashCode() : iHashCode;
    }

    public Map.Entry<K, V> j(int i10) {
        return this.f18153a.get(i10);
    }

    public int k() {
        return this.f18153a.size();
    }

    public int l() {
        return this.f18154b.size();
    }

    public Iterable<Map.Entry<K, V>> m() {
        return this.f18154b.isEmpty() ? Collections.EMPTY_SET : this.f18154b.entrySet();
    }

    public boolean p() {
        return this.f18155c;
    }

    public void q() {
        if (this.f18155c) {
            return;
        }
        this.f18154b = this.f18154b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f18154b);
        this.f18157e = this.f18157e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f18157e);
        this.f18155c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return t(iF);
        }
        if (this.f18154b.isEmpty()) {
            return null;
        }
        return this.f18154b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public V put(K k10, V v10) {
        g();
        int iF = f(k10);
        if (iF >= 0) {
            return this.f18153a.get(iF).setValue(v10);
        }
        i();
        int i10 = -(iF + 1);
        if (i10 >= 16) {
            return o().put(k10, v10);
        }
        if (this.f18153a.size() == 16) {
            i0<K, V>.d dVarRemove = this.f18153a.remove(15);
            o().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f18153a.add(i10, new d(k10, v10));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f18153a.size() + this.f18154b.size();
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f18160b;

        private b() {
            this.f18159a = i0.this.f18153a.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f18160b == null) {
                this.f18160b = i0.this.f18157e.entrySet().iterator();
            }
            return this.f18160b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = i0.this.f18153a;
            int i10 = this.f18159a - 1;
            this.f18159a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f18159a;
            return (i10 > 0 && i10 <= i0.this.f18153a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(i0 i0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f18168c;

        private e() {
            this.f18166a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f18168c == null) {
                this.f18168c = i0.this.f18154b.entrySet().iterator();
            }
            return this.f18168c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f18167b = true;
            int i10 = this.f18166a + 1;
            this.f18166a = i10;
            return i10 < i0.this.f18153a.size() ? (Map.Entry) i0.this.f18153a.get(this.f18166a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18166a + 1 < i0.this.f18153a.size() || (!i0.this.f18154b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f18167b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f18167b = false;
            i0.this.g();
            if (this.f18166a >= i0.this.f18153a.size()) {
                a().remove();
                return;
            }
            i0 i0Var = i0.this;
            int i10 = this.f18166a;
            this.f18166a = i10 - 1;
            i0Var.t(i10);
        }

        /* synthetic */ e(i0 i0Var, a aVar) {
            this();
        }
    }

    private i0() {
        this.f18153a = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f18154b = map;
        this.f18157e = map;
    }
}
