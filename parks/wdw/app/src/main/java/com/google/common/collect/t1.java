package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes34.dex */
public final class t1 {

    /* JADX INFO: Add missing generic type declarations: [V1, V2] */
    class a<V1, V2> implements com.google.common.base.k<V1, V2> {
        final /* synthetic */ n a;
        final /* synthetic */ Object b;

        a(n nVar, Object obj) {
            this.a = nVar;
            this.b = obj;
        }

        @Override // com.google.common.base.k
        public V2 apply(V1 v1) {
            return (V2) this.a.a(this.b, v1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class b<K, V1, V2> implements com.google.common.base.k<Map.Entry<K, V1>, V2> {
        final /* synthetic */ n a;

        b(n nVar) {
            this.a = nVar;
        }

        @Override // com.google.common.base.k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public V2 apply(Map.Entry<K, V1> entry) {
            return (V2) this.a.a(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V2] */
    class c<K, V2> extends com.google.common.collect.f<K, V2> {
        final /* synthetic */ Map.Entry a;
        final /* synthetic */ n b;

        c(Map.Entry entry, n nVar) {
            this.a = entry;
            this.b = nVar;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return (K) this.a.getKey();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V2 getValue() {
            return (V2) this.b.a(this.a.getKey(), this.a.getValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class d<K, V1, V2> implements com.google.common.base.k<Map.Entry<K, V1>, Map.Entry<K, V2>> {
        final /* synthetic */ n a;

        d(n nVar) {
            this.a = nVar;
        }

        @Override // com.google.common.base.k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V2> apply(Map.Entry<K, V1> entry) {
            return t1.I(this.a, entry);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class e<K, V> extends f3<Map.Entry<K, V>, K> {
        e(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.f3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K a(Map.Entry<K, V> entry) {
            return entry.getKey();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class f<K, V> extends f3<Map.Entry<K, V>, V> {
        f(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.f3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class g<K, V> extends f3<K, Map.Entry<K, V>> {
        final /* synthetic */ com.google.common.base.k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Iterator it, com.google.common.base.k kVar) {
            super(it);
            this.b = kVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.f3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K k) {
            return t1.m(k, this.b.apply(k));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class h<K, V> extends com.google.common.collect.f<K, V> {
        final /* synthetic */ Map.Entry a;

        h(Map.Entry entry) {
            this.a = entry;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return (K) this.a.getKey();
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getValue() {
            return (V) this.a.getValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class i<K, V> extends i3<Map.Entry<K, V>> {
        final /* synthetic */ Iterator a;

        i(Iterator it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return t1.N((Map.Entry) this.a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class j<K, V1, V2> implements n<K, V1, V2> {
        final /* synthetic */ com.google.common.base.k a;

        j(com.google.common.base.k kVar) {
            this.a = kVar;
        }

        @Override // com.google.common.collect.t1.n
        public V2 a(K k, V1 v1) {
            return (V2) this.a.apply(v1);
        }
    }

    private static abstract class k<K, V> extends u<K, V> {
        final Map<K, V> d;
        final com.google.common.base.t<? super Map.Entry<K, V>> e;

        k(Map<K, V> map, com.google.common.base.t<? super Map.Entry<K, V>> tVar) {
            this.d = map;
            this.e = tVar;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.d.containsKey(obj) && e(obj, this.d.get(obj));
        }

        @Override // com.google.common.collect.t1.u
        Collection<V> d() {
            return new p(this, this.d, this.e);
        }

        boolean e(Object obj, V v) {
            return this.e.apply(t1.m(obj, v));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            V v = this.d.get(obj);
            if (v == null || !e(obj, v)) {
                return null;
            }
            return v;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return entrySet().isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            com.google.common.base.s.d(e(k, v));
            return this.d.put(k, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                com.google.common.base.s.d(e(entry.getKey(), entry.getValue()));
            }
            this.d.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            if (containsKey(obj)) {
                return this.d.remove(obj);
            }
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static abstract class l implements com.google.common.base.k<Map.Entry<?, ?>, Object> {
        public static final l KEY = new a("KEY", 0);
        public static final l VALUE = new b("VALUE", 1);
        private static final /* synthetic */ l[] $VALUES = $values();

        final enum a extends l {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.t1.l, com.google.common.base.k
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        final enum b extends l {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.t1.l, com.google.common.base.k
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        private static /* synthetic */ l[] $values() {
            return new l[]{KEY, VALUE};
        }

        private l(String str, int i) {
            super(str, i);
        }

        public static l valueOf(String str) {
            return (l) Enum.valueOf(l.class, str);
        }

        public static l[] values() {
            return (l[]) $VALUES.clone();
        }

        @Override // com.google.common.base.k
        public abstract /* synthetic */ Object apply(Map.Entry<?, ?> entry);

        /* synthetic */ l(String str, int i, e eVar) {
            this(str, i);
        }
    }

    static abstract class m<K, V> extends w2.d<Map.Entry<K, V>> {
        m() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objE = t1.E(h(), key);
                if (com.google.common.base.o.a(objE, entry.getValue()) && (objE != null || h().containsKey(key))) {
                    return true;
                }
            }
            return false;
        }

        abstract Map<K, V> h();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return h().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return h().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.w2.d, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) com.google.common.base.s.s(collection));
            } catch (UnsupportedOperationException unused) {
                return w2.r(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.w2.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) com.google.common.base.s.s(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetK = w2.k(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetK.add(((Map.Entry) obj).getKey());
                    }
                }
                return h().keySet().retainAll(hashSetK);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h().size();
        }
    }

    public interface n<K, V1, V2> {
        V2 a(K k, V1 v1);
    }

    static class o<K, V> extends k<K, V> {
        final Set<Map.Entry<K, V>> f;

        private class a extends n0<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: com.google.common.collect.t1$o$a$a, reason: collision with other inner class name */
            class C0017a extends f3<Map.Entry<K, V>, Map.Entry<K, V>> {

                /* JADX INFO: renamed from: com.google.common.collect.t1$o$a$a$a, reason: collision with other inner class name */
                class C0018a extends l0<K, V> {
                    final /* synthetic */ Map.Entry a;
                    final /* synthetic */ C0017a b;

                    C0018a(C0017a c0017a, Map.Entry entry) {
                        this.a = entry;
                        this.b = c0017a;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.m0
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public Map.Entry<K, V> delegate() {
                        return this.a;
                    }

                    @Override // com.google.common.collect.l0, java.util.Map.Entry
                    public V setValue(V v) {
                        com.google.common.base.s.d(o.this.e(getKey(), v));
                        return (V) super.setValue(v);
                    }
                }

                C0017a(Iterator it) {
                    super(it);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.f3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> a(Map.Entry<K, V> entry) {
                    return new C0018a(this, entry);
                }
            }

            private a() {
            }

            @Override // com.google.common.collect.i0, java.util.Collection, java.lang.Iterable
            public Iterator<Map.Entry<K, V>> iterator() {
                return new C0017a(o.this.f.iterator());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.i0
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Set<Map.Entry<K, V>> delegate() {
                return o.this.f;
            }

            /* synthetic */ a(o oVar, e eVar) {
                this();
            }
        }

        class b extends r<K, V> {
            b() {
                super(o.this);
            }

            @Override // com.google.common.collect.t1.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!o.this.containsKey(obj)) {
                    return false;
                }
                o.this.d.remove(obj);
                return true;
            }

            @Override // com.google.common.collect.w2.d, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                o oVar = o.this;
                return o.h(oVar.d, oVar.e, collection);
            }

            @Override // com.google.common.collect.w2.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                o oVar = o.this;
                return o.i(oVar.d, oVar.e, collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return q1.k(iterator()).toArray();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) q1.k(iterator()).toArray(tArr);
            }
        }

        o(Map<K, V> map, com.google.common.base.t<? super Map.Entry<K, V>> tVar) {
            super(map, tVar);
            this.f = w2.b(map.entrySet(), this.e);
        }

        static <K, V> boolean h(Map<K, V> map, com.google.common.base.t<? super Map.Entry<K, V>> tVar, Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (tVar.apply(next) && collection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        static <K, V> boolean i(Map<K, V> map, com.google.common.base.t<? super Map.Entry<K, V>> tVar, Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (tVar.apply(next) && !collection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // com.google.common.collect.t1.u
        protected Set<Map.Entry<K, V>> b() {
            return new a(this, null);
        }

        @Override // com.google.common.collect.t1.u
        /* JADX INFO: renamed from: c */
        Set<K> j() {
            return new b();
        }
    }

    private static final class p<K, V> extends t<K, V> {
        final Map<K, V> b;
        final com.google.common.base.t<? super Map.Entry<K, V>> c;

        p(Map<K, V> map, Map<K, V> map2, com.google.common.base.t<? super Map.Entry<K, V>> tVar) {
            super(map);
            this.b = map2;
            this.c = tVar;
        }

        @Override // com.google.common.collect.t1.t, java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.c.apply(next) && com.google.common.base.o.a(next.getValue(), obj)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.t1.t, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.c.apply(next) && collection.contains(next.getValue())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // com.google.common.collect.t1.t, java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.c.apply(next) && !collection.contains(next.getValue())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return q1.k(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) q1.k(iterator()).toArray(tArr);
        }
    }

    static abstract class q<K, V> extends AbstractMap<K, V> {

        class a extends m<K, V> {
            a() {
            }

            @Override // com.google.common.collect.t1.m
            Map<K, V> h() {
                return q.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return q.this.b();
            }
        }

        q() {
        }

        abstract Iterator<Map.Entry<K, V>> b();

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new a();
        }
    }

    static class r<K, V> extends w2.d<K> {
        final Map<K, V> a;

        r(Map<K, V> map) {
            this.a = (Map) com.google.common.base.s.s(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h().containsKey(obj);
        }

        Map<K, V> h() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return h().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return t1.q(h().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            h().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h().size();
        }
    }

    static class s<K, V1, V2> extends q<K, V2> {
        final Map<K, V1> a;
        final n<? super K, ? super V1, V2> b;

        s(Map<K, V1> map, n<? super K, ? super V1, V2> nVar) {
            this.a = (Map) com.google.common.base.s.s(map);
            this.b = (n) com.google.common.base.s.s(nVar);
        }

        @Override // com.google.common.collect.t1.q
        Iterator<Map.Entry<K, V2>> b() {
            return l1.A(this.a.entrySet().iterator(), t1.a(this.b));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V2 get(Object obj) {
            V1 v1 = this.a.get(obj);
            if (v1 != null || this.a.containsKey(obj)) {
                return this.b.a(obj, (Object) b2.a(v1));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V2 remove(Object obj) {
            if (this.a.containsKey(obj)) {
                return this.b.a(obj, (Object) b2.a(this.a.remove(obj)));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V2> values() {
            return new t(this);
        }
    }

    static class t<K, V> extends AbstractCollection<V> {
        final Map<K, V> a;

        t(Map<K, V> map) {
            this.a = (Map) com.google.common.base.s.s(map);
        }

        final Map<K, V> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return a().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return t1.Q(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (com.google.common.base.o.a(obj, entry.getValue())) {
                        a().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) com.google.common.base.s.s(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetG = w2.g();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetG.add(entry.getKey());
                    }
                }
                return a().keySet().removeAll(hashSetG);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) com.google.common.base.s.s(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetG = w2.g();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetG.add(entry.getKey());
                    }
                }
                return a().keySet().retainAll(hashSetG);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static abstract class u<K, V> extends AbstractMap<K, V> {
        private transient Set<Map.Entry<K, V>> a;
        private transient Set<K> b;
        private transient Collection<V> c;

        u() {
        }

        abstract Set<Map.Entry<K, V>> b();

        /* JADX INFO: renamed from: c */
        Set<K> j() {
            return new r(this);
        }

        Collection<V> d() {
            return new t(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.a;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setB = b();
            this.a = setB;
            return setB;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set<K> k() {
            Set<K> set = this.b;
            if (set != null) {
                return set;
            }
            Set<K> setC = j();
            this.b = setC;
            return setC;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.c;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionD = d();
            this.c = collectionD;
            return collectionD;
        }
    }

    public static <C, K extends C, V> TreeMap<K, V> A(Comparator<C> comparator) {
        return new TreeMap<>(comparator);
    }

    public static <K, V> TreeMap<K, V> B(SortedMap<K, ? extends V> sortedMap) {
        return new TreeMap<>((SortedMap) sortedMap);
    }

    static <K, V> void C(Map<K, V> map, Map<? extends K, ? extends V> map2) {
        for (Map.Entry<? extends K, ? extends V> entry : map2.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
    }

    static boolean D(Map<?, ?> map, Object obj) {
        com.google.common.base.s.s(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static <V> V E(Map<?, V> map, Object obj) {
        com.google.common.base.s.s(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static <V> V F(Map<?, V> map, Object obj) {
        com.google.common.base.s.s(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static String G(Map<?, ?> map) {
        StringBuilder sbC = com.google.common.collect.u.c(map.size());
        sbC.append('{');
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                sbC.append(", ");
            }
            sbC.append(entry.getKey());
            sbC.append('=');
            sbC.append(entry.getValue());
            z = false;
        }
        sbC.append('}');
        return sbC.toString();
    }

    public static <K, V1, V2> Map<K, V2> H(Map<K, V1> map, n<? super K, ? super V1, V2> nVar) {
        return new s(map, nVar);
    }

    static <V2, K, V1> Map.Entry<K, V2> I(n<? super K, ? super V1, V2> nVar, Map.Entry<K, V1> entry) {
        com.google.common.base.s.s(nVar);
        com.google.common.base.s.s(entry);
        return new c(entry, nVar);
    }

    public static <K, V1, V2> Map<K, V2> J(Map<K, V1> map, com.google.common.base.k<? super V1, V2> kVar) {
        return H(map, c(kVar));
    }

    public static <K, V> a1<K, V> K(Iterable<V> iterable, com.google.common.base.k<? super V, K> kVar) {
        return iterable instanceof Collection ? M(iterable.iterator(), kVar, a1.c(((Collection) iterable).size())) : L(iterable.iterator(), kVar);
    }

    public static <K, V> a1<K, V> L(Iterator<V> it, com.google.common.base.k<? super V, K> kVar) {
        return M(it, kVar, a1.b());
    }

    private static <K, V> a1<K, V> M(Iterator<V> it, com.google.common.base.k<? super V, K> kVar, a1.b<K, V> bVar) {
        com.google.common.base.s.s(kVar);
        while (it.hasNext()) {
            V next = it.next();
            bVar.g(kVar.apply(next), next);
        }
        try {
            return bVar.d();
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException(e2.getMessage() + ". To index multiple values under a key, use Multimaps.index.");
        }
    }

    static <K, V> Map.Entry<K, V> N(Map.Entry<? extends K, ? extends V> entry) {
        com.google.common.base.s.s(entry);
        return new h(entry);
    }

    static <K, V> i3<Map.Entry<K, V>> O(Iterator<Map.Entry<K, V>> it) {
        return new i(it);
    }

    static <V> com.google.common.base.k<Map.Entry<?, V>, V> P() {
        return l.VALUE;
    }

    static <K, V> Iterator<V> Q(Iterator<Map.Entry<K, V>> it) {
        return new f(it);
    }

    static <V> com.google.common.base.t<Map.Entry<?, V>> R(com.google.common.base.t<? super V> tVar) {
        return com.google.common.base.u.e(tVar, P());
    }

    static <K, V1, V2> com.google.common.base.k<Map.Entry<K, V1>, Map.Entry<K, V2>> a(n<? super K, ? super V1, V2> nVar) {
        com.google.common.base.s.s(nVar);
        return new d(nVar);
    }

    static <K, V1, V2> com.google.common.base.k<Map.Entry<K, V1>, V2> b(n<? super K, ? super V1, V2> nVar) {
        com.google.common.base.s.s(nVar);
        return new b(nVar);
    }

    static <K, V1, V2> n<K, V1, V2> c(com.google.common.base.k<? super V1, V2> kVar) {
        com.google.common.base.s.s(kVar);
        return new j(kVar);
    }

    static <K, V> Iterator<Map.Entry<K, V>> d(Set<K> set, com.google.common.base.k<? super K, V> kVar) {
        return new g(set.iterator(), kVar);
    }

    static <K, V1, V2> com.google.common.base.k<V1, V2> e(n<? super K, V1, V2> nVar, K k2) {
        com.google.common.base.s.s(nVar);
        return new a(nVar, k2);
    }

    static int f(int i2) {
        if (i2 < 3) {
            com.google.common.collect.t.b(i2, "expectedSize");
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) Math.ceil(((double) i2) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    static boolean g(Map<?, ?> map, Object obj) {
        return l1.h(q(map.entrySet().iterator()), obj);
    }

    static boolean h(Map<?, ?> map, Object obj) {
        return l1.h(Q(map.entrySet().iterator()), obj);
    }

    static boolean i(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static <K, V> Map<K, V> j(Map<K, V> map, com.google.common.base.t<? super Map.Entry<K, V>> tVar) {
        com.google.common.base.s.s(tVar);
        return map instanceof k ? k((k) map, tVar) : new o((Map) com.google.common.base.s.s(map), tVar);
    }

    private static <K, V> Map<K, V> k(k<K, V> kVar, com.google.common.base.t<? super Map.Entry<K, V>> tVar) {
        return new o(kVar.d, com.google.common.base.u.c(kVar.e, tVar));
    }

    public static <K, V> Map<K, V> l(Map<K, V> map, com.google.common.base.t<? super V> tVar) {
        return j(map, R(tVar));
    }

    public static <K, V> Map.Entry<K, V> m(K k2, V v) {
        return new w0(k2, v);
    }

    public static <K extends Enum<K>, V> a1<K, V> n(Map<K, ? extends V> map) {
        if (map instanceof x0) {
            return (x0) map;
        }
        Iterator<Map.Entry<K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return a1.p();
        }
        Map.Entry<K, ? extends V> next = it.next();
        K key = next.getKey();
        V value = next.getValue();
        com.google.common.collect.t.a(key, value);
        EnumMap enumMap = new EnumMap(Collections.singletonMap(key, value));
        while (it.hasNext()) {
            Map.Entry<K, ? extends V> next2 = it.next();
            K key2 = next2.getKey();
            V value2 = next2.getValue();
            com.google.common.collect.t.a(key2, value2);
            enumMap.put((Enum) key2, (Object) value2);
        }
        return x0.x(enumMap);
    }

    static <E> a1<E, Integer> o(Collection<E> collection) {
        a1.b bVar = new a1.b(collection.size());
        Iterator<E> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            bVar.g(it.next(), Integer.valueOf(i2));
            i2++;
        }
        return bVar.d();
    }

    static <K> com.google.common.base.k<Map.Entry<K, ?>, K> p() {
        return l.KEY;
    }

    static <K, V> Iterator<K> q(Iterator<Map.Entry<K, V>> it) {
        return new e(it);
    }

    public static <K, V> ConcurrentMap<K, V> r() {
        return new ConcurrentHashMap();
    }

    public static <K extends Enum<K>, V> EnumMap<K, V> s(Class<K> cls) {
        return new EnumMap<>((Class) com.google.common.base.s.s(cls));
    }

    public static <K, V> HashMap<K, V> t() {
        return new HashMap<>();
    }

    public static <K, V> HashMap<K, V> u(Map<? extends K, ? extends V> map) {
        return new HashMap<>(map);
    }

    public static <K, V> HashMap<K, V> v(int i2) {
        return new HashMap<>(f(i2));
    }

    public static <K, V> IdentityHashMap<K, V> w() {
        return new IdentityHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> x() {
        return new LinkedHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> y(int i2) {
        return new LinkedHashMap<>(f(i2));
    }

    public static <K extends Comparable, V> TreeMap<K, V> z() {
        return new TreeMap<>();
    }
}
