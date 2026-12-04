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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class i0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<i0<K, V>.d> f8801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<K, V> f8802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile i0<K, V>.f f8804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<K, V> f8805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile i0<K, V>.c f8806f;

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
                for (int i5 = 0; i5 < l(); i5++) {
                    Map.Entry<FieldDescriptorType, Object> entryK = k(i5);
                    if (((C0821s.b) entryK.getKey()).isRepeated()) {
                        entryK.setValue(Collections.unmodifiableList((List) entryK.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : n()) {
                    if (((C0821s.b) entry.getKey()).isRepeated()) {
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
        private final K f8811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f8812b;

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
            return b(this.f8811a, entry.getKey()) && b(this.f8812b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f8811a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f8812b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k5 = this.f8811a;
            int iHashCode = k5 == null ? 0 : k5.hashCode();
            V v4 = this.f8812b;
            return iHashCode ^ (v4 != null ? v4.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v4) {
            i0.this.g();
            V v5 = this.f8812b;
            this.f8812b = v4;
            return v5;
        }

        public String toString() {
            return this.f8811a + "=" + this.f8812b;
        }

        d(K k5, V v4) {
            this.f8811a = k5;
            this.f8812b = v4;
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
    private int f(K k5) {
        int i5;
        int i6;
        int i7;
        int iCompareTo;
        int size = this.f8801a.size();
        int i8 = size - 1;
        if (i8 < 0) {
            i5 = 0;
            while (i5 <= i8) {
                i7 = (i5 + i8) / 2;
                iCompareTo = k5.compareTo(this.f8801a.get(i7).getKey());
                if (iCompareTo < 0) {
                    i8 = i7 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i7;
                    }
                    i5 = i7 + 1;
                }
            }
            i6 = i5 + 1;
        } else {
            int iCompareTo2 = k5.compareTo(this.f8801a.get(i8).getKey());
            if (iCompareTo2 > 0) {
                i6 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i8;
                }
                i5 = 0;
                while (i5 <= i8) {
                    i7 = (i5 + i8) / 2;
                    iCompareTo = k5.compareTo(this.f8801a.get(i7).getKey());
                    if (iCompareTo < 0) {
                        i8 = i7 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i7;
                        }
                        i5 = i7 + 1;
                    }
                }
                i6 = i5 + 1;
            }
        }
        return -i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f8803c) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f8801a.isEmpty() || (this.f8801a instanceof ArrayList)) {
            return;
        }
        this.f8801a = new ArrayList(16);
    }

    private SortedMap<K, V> o() {
        g();
        if (this.f8802b.isEmpty() && !(this.f8802b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f8802b = treeMap;
            this.f8805e = treeMap.descendingMap();
        }
        return (SortedMap) this.f8802b;
    }

    static <FieldDescriptorType extends C0821s.b<FieldDescriptorType>> i0<FieldDescriptorType, Object> r() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V t(int i5) {
        g();
        V value = this.f8801a.remove(i5).getValue();
        if (!this.f8802b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = o().entrySet().iterator();
            this.f8801a.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f8801a.isEmpty()) {
            this.f8801a.clear();
        }
        if (this.f8802b.isEmpty()) {
            return;
        }
        this.f8802b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f8802b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f8804d == null) {
            this.f8804d = new f(this, null);
        }
        return this.f8804d;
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
        int iL = l();
        if (iL != i0Var.l()) {
            return entrySet().equals(i0Var.entrySet());
        }
        for (int i5 = 0; i5 < iL; i5++) {
            if (!k(i5).equals(i0Var.k(i5))) {
                return false;
            }
        }
        if (iL != size) {
            return this.f8802b.equals(i0Var.f8802b);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? this.f8801a.get(iF).getValue() : this.f8802b.get(comparable);
    }

    Set<Map.Entry<K, V>> h() {
        if (this.f8806f == null) {
            this.f8806f = new c(this, null);
        }
        return this.f8806f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iL = l();
        int iHashCode = 0;
        for (int i5 = 0; i5 < iL; i5++) {
            iHashCode += this.f8801a.get(i5).hashCode();
        }
        return m() > 0 ? iHashCode + this.f8802b.hashCode() : iHashCode;
    }

    public Map.Entry<K, V> k(int i5) {
        return this.f8801a.get(i5);
    }

    public int l() {
        return this.f8801a.size();
    }

    public int m() {
        return this.f8802b.size();
    }

    public Iterable<Map.Entry<K, V>> n() {
        return this.f8802b.isEmpty() ? Collections.EMPTY_SET : this.f8802b.entrySet();
    }

    public boolean p() {
        return this.f8803c;
    }

    public void q() {
        if (this.f8803c) {
            return;
        }
        this.f8802b = this.f8802b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f8802b);
        this.f8805e = this.f8805e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f8805e);
        this.f8803c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return t(iF);
        }
        if (this.f8802b.isEmpty()) {
            return null;
        }
        return this.f8802b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public V put(K k5, V v4) {
        g();
        int iF = f(k5);
        if (iF >= 0) {
            return this.f8801a.get(iF).setValue(v4);
        }
        i();
        int i5 = -(iF + 1);
        if (i5 >= 16) {
            return o().put(k5, v4);
        }
        if (this.f8801a.size() == 16) {
            i0<K, V>.d dVarRemove = this.f8801a.remove(15);
            o().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f8801a.add(i5, new d(k5, v4));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f8801a.size() + this.f8802b.size();
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f8808b;

        private b() {
            this.f8807a = i0.this.f8801a.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f8808b == null) {
                this.f8808b = i0.this.f8805e.entrySet().iterator();
            }
            return this.f8808b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = i0.this.f8801a;
            int i5 = this.f8807a - 1;
            this.f8807a = i5;
            return (Map.Entry) list.get(i5);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i5 = this.f8807a;
            return (i5 > 0 && i5 <= i0.this.f8801a.size()) || a().hasNext();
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
        private int f8814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f8816c;

        private e() {
            this.f8814a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f8816c == null) {
                this.f8816c = i0.this.f8802b.entrySet().iterator();
            }
            return this.f8816c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f8815b = true;
            int i5 = this.f8814a + 1;
            this.f8814a = i5;
            return i5 < i0.this.f8801a.size() ? (Map.Entry) i0.this.f8801a.get(this.f8814a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8814a + 1 < i0.this.f8801a.size() || (!i0.this.f8802b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f8815b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f8815b = false;
            i0.this.g();
            if (this.f8814a >= i0.this.f8801a.size()) {
                a().remove();
                return;
            }
            i0 i0Var = i0.this;
            int i5 = this.f8814a;
            this.f8814a = i5 - 1;
            i0Var.t(i5);
        }

        /* synthetic */ e(i0 i0Var, a aVar) {
            this();
        }
    }

    private i0() {
        this.f8801a = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f8802b = map;
        this.f8805e = map;
    }
}
