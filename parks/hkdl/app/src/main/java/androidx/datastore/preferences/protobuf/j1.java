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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class j1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<j1<K, V>.d> f7775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<K, V> f7776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile j1<K, V>.f f7778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<K, V> f7779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile j1<K, V>.c f7780f;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    class a<FieldDescriptorType> extends j1<FieldDescriptorType, Object> {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.u((Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.j1
        public void s() {
            if (!r()) {
                for (int i6 = 0; i6 < n(); i6++) {
                    Map.Entry<FieldDescriptorType, Object> entryM = m(i6);
                    if (((t.b) entryM.getKey()).isRepeated()) {
                        entryM.setValue(Collections.unmodifiableList((List) entryM.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : p()) {
                    if (((t.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.s();
        }
    }

    private class c extends j1<K, V>.f {
        private c() {
            super(j1.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(j1.this, null);
        }

        /* synthetic */ c(j1 j1Var, a aVar) {
            this();
        }
    }

    private class d implements Map.Entry<K, V>, Comparable<j1<K, V>.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f7785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f7786b;

        d(j1 j1Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean c(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(j1<K, V>.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f7785a;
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
            return c(this.f7785a, entry.getKey()) && c(this.f7786b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f7786b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k6 = this.f7785a;
            int iHashCode = k6 == null ? 0 : k6.hashCode();
            V v6 = this.f7786b;
            return iHashCode ^ (v6 != null ? v6.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v6) {
            j1.this.j();
            V v7 = this.f7786b;
            this.f7786b = v6;
            return v7;
        }

        public String toString() {
            return this.f7785a + "=" + this.f7786b;
        }

        d(K k6, V v6) {
            this.f7785a = k6;
            this.f7786b = v6;
        }
    }

    private class f extends AbstractSet<Map.Entry<K, V>> {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            j1.this.u(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            j1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = j1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(j1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            j1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return j1.this.size();
        }

        /* synthetic */ f(j1 j1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ j1(a aVar) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int i(K k6) {
        int i6;
        int i7;
        int i8;
        int iCompareTo;
        int size = this.f7775a.size();
        int i9 = size - 1;
        if (i9 < 0) {
            i6 = 0;
            while (i6 <= i9) {
                i8 = (i6 + i9) / 2;
                iCompareTo = k6.compareTo(this.f7775a.get(i8).getKey());
                if (iCompareTo < 0) {
                    i9 = i8 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i8;
                    }
                    i6 = i8 + 1;
                }
            }
            i7 = i6 + 1;
        } else {
            int iCompareTo2 = k6.compareTo(this.f7775a.get(i9).getKey());
            if (iCompareTo2 > 0) {
                i7 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i9;
                }
                i6 = 0;
                while (i6 <= i9) {
                    i8 = (i6 + i9) / 2;
                    iCompareTo = k6.compareTo(this.f7775a.get(i8).getKey());
                    if (iCompareTo < 0) {
                        i9 = i8 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i8;
                        }
                        i6 = i8 + 1;
                    }
                }
                i7 = i6 + 1;
            }
        }
        return -i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f7777c) {
            throw new UnsupportedOperationException();
        }
    }

    private void l() {
        j();
        if (!this.f7775a.isEmpty() || (this.f7775a instanceof ArrayList)) {
            return;
        }
        this.f7775a = new ArrayList(16);
    }

    private SortedMap<K, V> q() {
        j();
        if (this.f7776b.isEmpty() && !(this.f7776b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f7776b = treeMap;
            this.f7779e = treeMap.descendingMap();
        }
        return (SortedMap) this.f7776b;
    }

    static <FieldDescriptorType extends t.b<FieldDescriptorType>> j1<FieldDescriptorType, Object> t() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V v(int i6) {
        j();
        V value = this.f7775a.remove(i6).getValue();
        if (!this.f7776b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = q().entrySet().iterator();
            this.f7775a.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j();
        if (!this.f7775a.isEmpty()) {
            this.f7775a.clear();
        }
        if (this.f7776b.isEmpty()) {
            return;
        }
        this.f7776b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return i(comparable) >= 0 || this.f7776b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f7778d == null) {
            this.f7778d = new f(this, null);
        }
        return this.f7778d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return super.equals(obj);
        }
        j1 j1Var = (j1) obj;
        int size = size();
        if (size != j1Var.size()) {
            return false;
        }
        int iN = n();
        if (iN != j1Var.n()) {
            return entrySet().equals(j1Var.entrySet());
        }
        for (int i6 = 0; i6 < iN; i6++) {
            if (!m(i6).equals(j1Var.m(i6))) {
                return false;
            }
        }
        if (iN != size) {
            return this.f7776b.equals(j1Var.f7776b);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int i6 = i(comparable);
        return i6 >= 0 ? this.f7775a.get(i6).getValue() : this.f7776b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iN = n();
        int iHashCode = 0;
        for (int i6 = 0; i6 < iN; i6++) {
            iHashCode += this.f7775a.get(i6).hashCode();
        }
        return o() > 0 ? iHashCode + this.f7776b.hashCode() : iHashCode;
    }

    Set<Map.Entry<K, V>> k() {
        if (this.f7780f == null) {
            this.f7780f = new c(this, null);
        }
        return this.f7780f;
    }

    public Map.Entry<K, V> m(int i6) {
        return this.f7775a.get(i6);
    }

    public int n() {
        return this.f7775a.size();
    }

    public int o() {
        return this.f7776b.size();
    }

    public Iterable<Map.Entry<K, V>> p() {
        return this.f7776b.isEmpty() ? Collections.EMPTY_SET : this.f7776b.entrySet();
    }

    public boolean r() {
        return this.f7777c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int i6 = i(comparable);
        if (i6 >= 0) {
            return v(i6);
        }
        if (this.f7776b.isEmpty()) {
            return null;
        }
        return this.f7776b.remove(comparable);
    }

    public void s() {
        if (this.f7777c) {
            return;
        }
        this.f7776b = this.f7776b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f7776b);
        this.f7779e = this.f7779e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f7779e);
        this.f7777c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f7775a.size() + this.f7776b.size();
    }

    public V u(K k6, V v6) {
        j();
        int i6 = i(k6);
        if (i6 >= 0) {
            return this.f7775a.get(i6).setValue(v6);
        }
        l();
        int i7 = -(i6 + 1);
        if (i7 >= 16) {
            return q().put(k6, v6);
        }
        if (this.f7775a.size() == 16) {
            j1<K, V>.d dVarRemove = this.f7775a.remove(15);
            q().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f7775a.add(i7, new d(k6, v6));
        return null;
    }

    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f7782b;

        private b() {
            this.f7781a = j1.this.f7775a.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f7782b == null) {
                this.f7782b = j1.this.f7779e.entrySet().iterator();
            }
            return this.f7782b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = j1.this.f7775a;
            int i6 = this.f7781a - 1;
            this.f7781a = i6;
            return (Map.Entry) list.get(i6);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i6 = this.f7781a;
            return (i6 > 0 && i6 <= j1.this.f7775a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(j1 j1Var, a aVar) {
            this();
        }
    }

    private class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f7790c;

        private e() {
            this.f7788a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f7790c == null) {
                this.f7790c = j1.this.f7776b.entrySet().iterator();
            }
            return this.f7790c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f7789b = true;
            int i6 = this.f7788a + 1;
            this.f7788a = i6;
            return i6 < j1.this.f7775a.size() ? (Map.Entry) j1.this.f7775a.get(this.f7788a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7788a + 1 < j1.this.f7775a.size() || (!j1.this.f7776b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f7789b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f7789b = false;
            j1.this.j();
            if (this.f7788a >= j1.this.f7775a.size()) {
                a().remove();
                return;
            }
            j1 j1Var = j1.this;
            int i6 = this.f7788a;
            this.f7788a = i6 - 1;
            j1Var.v(i6);
        }

        /* synthetic */ e(j1 j1Var, a aVar) {
            this();
        }
    }

    private j1() {
        this.f7775a = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f7776b = map;
        this.f7779e = map;
    }
}
