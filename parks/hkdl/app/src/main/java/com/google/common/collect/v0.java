package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class v0 {

    /* JADX INFO: Add missing generic type declarations: [V1, V2] */
    class a<V1, V2> implements com.google.common.base.h<V1, V2> {
        final /* synthetic */ l a;
        final /* synthetic */ Object b;

        a(l lVar, Object obj) {
            this.a = lVar;
            this.b = obj;
        }

        @Override // com.google.common.base.h
        public V2 apply(V1 v1) {
            return (V2) this.a.a(this.b, v1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class b<K, V1, V2> implements com.google.common.base.h<Map.Entry<K, V1>, V2> {
        final /* synthetic */ l a;

        b(l lVar) {
            this.a = lVar;
        }

        @Override // com.google.common.base.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public V2 apply(Map.Entry<K, V1> entry) {
            return (V2) this.a.a(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V2] */
    class c<K, V2> extends com.google.common.collect.f<K, V2> {
        final /* synthetic */ Map.Entry a;
        final /* synthetic */ l b;

        c(Map.Entry entry, l lVar) {
            this.a = entry;
            this.b = lVar;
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
    class d<K, V1, V2> implements com.google.common.base.h<Map.Entry<K, V1>, Map.Entry<K, V2>> {
        final /* synthetic */ l a;

        d(l lVar) {
            this.a = lVar;
        }

        @Override // com.google.common.base.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V2> apply(Map.Entry<K, V1> entry) {
            return v0.y(this.a, entry);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class e<K, V> extends z1<Map.Entry<K, V>, K> {
        e(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.z1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K a(Map.Entry<K, V> entry) {
            return entry.getKey();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class f<K, V> extends z1<Map.Entry<K, V>, V> {
        f(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.z1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class g<K, V> extends z1<K, Map.Entry<K, V>> {
        final /* synthetic */ com.google.common.base.h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Iterator it, com.google.common.base.h hVar) {
            super(it);
            this.b = hVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.z1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K k) {
            return v0.k(k, this.b.apply(k));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class h<K, V1, V2> implements l<K, V1, V2> {
        final /* synthetic */ com.google.common.base.h a;

        h(com.google.common.base.h hVar) {
            this.a = hVar;
        }

        @Override // com.google.common.collect.v0.l
        public V2 a(K k, V1 v1) {
            return (V2) this.a.apply(v1);
        }
    }

    private static abstract class i<K, V> extends s<K, V> {
        final Map<K, V> d;
        final com.google.common.base.q<? super Map.Entry<K, V>> e;

        i(Map<K, V> map, com.google.common.base.q<? super Map.Entry<K, V>> qVar) {
            this.d = map;
            this.e = qVar;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.d.containsKey(obj) && f(obj, this.d.get(obj));
        }

        @Override // com.google.common.collect.v0.s
        Collection<V> d() {
            return new n(this, this.d, this.e);
        }

        boolean f(Object obj, V v) {
            return this.e.apply(v0.k(obj, v));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            V v = this.d.get(obj);
            if (v == null || !f(obj, v)) {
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
            com.google.common.base.p.d(f(k, v));
            return this.d.put(k, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                com.google.common.base.p.d(f(entry.getKey(), entry.getValue()));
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
    private static abstract class j implements com.google.common.base.h<Map.Entry<?, ?>, Object> {
        public static final j KEY = new a("KEY", 0);
        public static final j VALUE = new b("VALUE", 1);
        private static final /* synthetic */ j[] $VALUES = $values();

        final enum a extends j {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.v0.j, com.google.common.base.h
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        final enum b extends j {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.v0.j, com.google.common.base.h
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        private static /* synthetic */ j[] $values() {
            return new j[]{KEY, VALUE};
        }

        private j(String str, int i) {
            super(str, i);
        }

        public static j valueOf(String str) {
            return (j) Enum.valueOf(j.class, str);
        }

        public static j[] values() {
            return (j[]) $VALUES.clone();
        }

        @Override // com.google.common.base.h
        public abstract /* synthetic */ Object apply(Map.Entry<?, ?> entry);

        /* synthetic */ j(String str, int i, e eVar) {
            this(str, i);
        }
    }

    static abstract class k<K, V> extends u1.d<Map.Entry<K, V>> {
        k() {
        }

        abstract Map<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objU = v0.u(a(), key);
                if (com.google.common.base.l.a(objU, entry.getValue()) && (objU != null || a().containsKey(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return a().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.u1.d, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) com.google.common.base.p.s(collection));
            } catch (UnsupportedOperationException unused) {
                return u1.m(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.u1.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) com.google.common.base.p.s(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetH = u1.h(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetH.add(((Map.Entry) obj).getKey());
                    }
                }
                return a().keySet().retainAll(hashSetH);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    public interface l<K, V1, V2> {
        V2 a(K k, V1 v1);
    }

    static class m<K, V> extends i<K, V> {
        final Set<Map.Entry<K, V>> f;

        private class a extends c0<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: com.google.common.collect.v0$m$a$a, reason: collision with other inner class name */
            class C0014a extends z1<Map.Entry<K, V>, Map.Entry<K, V>> {

                /* JADX INFO: renamed from: com.google.common.collect.v0$m$a$a$a, reason: collision with other inner class name */
                class C0015a extends a0<K, V> {
                    final /* synthetic */ Map.Entry a;
                    final /* synthetic */ C0014a b;

                    C0015a(C0014a c0014a, Map.Entry entry) {
                        this.a = entry;
                        this.b = c0014a;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.b0
                    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
                    public Map.Entry<K, V> i() {
                        return this.a;
                    }

                    @Override // com.google.common.collect.a0, java.util.Map.Entry
                    public V setValue(V v) {
                        com.google.common.base.p.d(m.this.f(getKey(), v));
                        return (V) super.setValue(v);
                    }
                }

                C0014a(Iterator it) {
                    super(it);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.z1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> a(Map.Entry<K, V> entry) {
                    return new C0015a(this, entry);
                }
            }

            private a() {
            }

            @Override // com.google.common.collect.y, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new C0014a(m.this.f.iterator());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.y
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Set<Map.Entry<K, V>> i() {
                return m.this.f;
            }

            /* synthetic */ a(m mVar, e eVar) {
                this();
            }
        }

        class b extends p<K, V> {
            b() {
                super(m.this);
            }

            @Override // com.google.common.collect.v0.p, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!m.this.containsKey(obj)) {
                    return false;
                }
                m.this.d.remove(obj);
                return true;
            }

            @Override // com.google.common.collect.u1.d, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                m mVar = m.this;
                return m.h(mVar.d, mVar.e, collection);
            }

            @Override // com.google.common.collect.u1.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                m mVar = m.this;
                return m.i(mVar.d, mVar.e, collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return u0.j(iterator()).toArray();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) u0.j(iterator()).toArray(tArr);
            }
        }

        m(Map<K, V> map, com.google.common.base.q<? super Map.Entry<K, V>> qVar) {
            super(map, qVar);
            this.f = u1.b(map.entrySet(), this.e);
        }

        static <K, V> boolean h(Map<K, V> map, com.google.common.base.q<? super Map.Entry<K, V>> qVar, Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (qVar.apply(next) && collection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        static <K, V> boolean i(Map<K, V> map, com.google.common.base.q<? super Map.Entry<K, V>> qVar, Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (qVar.apply(next) && !collection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // com.google.common.collect.v0.s
        protected Set<Map.Entry<K, V>> b() {
            return new a(this, null);
        }

        @Override // com.google.common.collect.v0.s
        /* JADX INFO: renamed from: c */
        Set<K> j() {
            return new b();
        }
    }

    private static final class n<K, V> extends r<K, V> {
        final Map<K, V> b;
        final com.google.common.base.q<? super Map.Entry<K, V>> c;

        n(Map<K, V> map, Map<K, V> map2, com.google.common.base.q<? super Map.Entry<K, V>> qVar) {
            super(map);
            this.b = map2;
            this.c = qVar;
        }

        @Override // com.google.common.collect.v0.r, java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.c.apply(next) && com.google.common.base.l.a(next.getValue(), obj)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.v0.r, java.util.AbstractCollection, java.util.Collection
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

        @Override // com.google.common.collect.v0.r, java.util.AbstractCollection, java.util.Collection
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
            return u0.j(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) u0.j(iterator()).toArray(tArr);
        }
    }

    static abstract class o<K, V> extends AbstractMap<K, V> {

        class a extends k<K, V> {
            a() {
            }

            @Override // com.google.common.collect.v0.k
            Map<K, V> a() {
                return o.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return o.this.b();
            }
        }

        o() {
        }

        abstract Iterator<Map.Entry<K, V>> b();

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new a();
        }
    }

    static class p<K, V> extends u1.d<K> {
        final Map<K, V> a;

        p(Map<K, V> map) {
            this.a = (Map) com.google.common.base.p.s(map);
        }

        Map<K, V> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return a().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return v0.m(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            a().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    static class q<K, V1, V2> extends o<K, V2> {
        final Map<K, V1> a;
        final l<? super K, ? super V1, V2> b;

        q(Map<K, V1> map, l<? super K, ? super V1, V2> lVar) {
            this.a = (Map) com.google.common.base.p.s(map);
            this.b = (l) com.google.common.base.p.s(lVar);
        }

        @Override // com.google.common.collect.v0.o
        Iterator<Map.Entry<K, V2>> b() {
            return s0.A(this.a.entrySet().iterator(), v0.a(this.b));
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
                return this.b.a(obj, (Object) d1.a(v1));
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
                return this.b.a(obj, (Object) d1.a(this.a.remove(obj)));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V2> values() {
            return new r(this);
        }
    }

    static class r<K, V> extends AbstractCollection<V> {
        final Map<K, V> a;

        r(Map<K, V> map) {
            this.a = (Map) com.google.common.base.p.s(map);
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
            return v0.E(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (com.google.common.base.l.a(obj, entry.getValue())) {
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
                return super.removeAll((Collection) com.google.common.base.p.s(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetF = u1.f();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetF.add(entry.getKey());
                    }
                }
                return a().keySet().removeAll(hashSetF);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) com.google.common.base.p.s(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetF = u1.f();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetF.add(entry.getKey());
                    }
                }
                return a().keySet().retainAll(hashSetF);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static abstract class s<K, V> extends AbstractMap<K, V> {
        private transient Set<Map.Entry<K, V>> a;
        private transient Set<K> b;
        private transient Collection<V> c;

        s() {
        }

        abstract Set<Map.Entry<K, V>> b();

        /* JADX INFO: renamed from: c */
        Set<K> j() {
            return new p(this);
        }

        Collection<V> d() {
            return new r(this);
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
            Set<K> setJ = j();
            this.b = setJ;
            return setJ;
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

    public static <K, V> l0<K, V> A(Iterable<V> iterable, com.google.common.base.h<? super V, K> hVar) {
        return iterable instanceof Collection ? C(iterable.iterator(), hVar, l0.c(((Collection) iterable).size())) : B(iterable.iterator(), hVar);
    }

    public static <K, V> l0<K, V> B(Iterator<V> it, com.google.common.base.h<? super V, K> hVar) {
        return C(it, hVar, l0.b());
    }

    private static <K, V> l0<K, V> C(Iterator<V> it, com.google.common.base.h<? super V, K> hVar, l0.a<K, V> aVar) {
        com.google.common.base.p.s(hVar);
        while (it.hasNext()) {
            V next = it.next();
            aVar.g(hVar.apply(next), next);
        }
        try {
            return aVar.d();
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException(e2.getMessage() + ". To index multiple values under a key, use Multimaps.index.");
        }
    }

    static <V> com.google.common.base.h<Map.Entry<?, V>, V> D() {
        return j.VALUE;
    }

    static <K, V> Iterator<V> E(Iterator<Map.Entry<K, V>> it) {
        return new f(it);
    }

    static <K, V1, V2> com.google.common.base.h<Map.Entry<K, V1>, Map.Entry<K, V2>> a(l<? super K, ? super V1, V2> lVar) {
        com.google.common.base.p.s(lVar);
        return new d(lVar);
    }

    static <K, V1, V2> com.google.common.base.h<Map.Entry<K, V1>, V2> b(l<? super K, ? super V1, V2> lVar) {
        com.google.common.base.p.s(lVar);
        return new b(lVar);
    }

    static <K, V1, V2> l<K, V1, V2> c(com.google.common.base.h<? super V1, V2> hVar) {
        com.google.common.base.p.s(hVar);
        return new h(hVar);
    }

    static <K, V> Iterator<Map.Entry<K, V>> d(Set<K> set, com.google.common.base.h<? super K, V> hVar) {
        return new g(set.iterator(), hVar);
    }

    static <K, V1, V2> com.google.common.base.h<V1, V2> e(l<? super K, V1, V2> lVar, K k2) {
        com.google.common.base.p.s(lVar);
        return new a(lVar, k2);
    }

    static int f(int i2) {
        if (i2 < 3) {
            com.google.common.collect.p.b(i2, "expectedSize");
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) Math.ceil(((double) i2) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    static boolean g(Map<?, ?> map, Object obj) {
        return s0.h(E(map.entrySet().iterator()), obj);
    }

    static boolean h(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static <K, V> Map<K, V> i(Map<K, V> map, com.google.common.base.q<? super Map.Entry<K, V>> qVar) {
        com.google.common.base.p.s(qVar);
        return map instanceof i ? j((i) map, qVar) : new m((Map) com.google.common.base.p.s(map), qVar);
    }

    private static <K, V> Map<K, V> j(i<K, V> iVar, com.google.common.base.q<? super Map.Entry<K, V>> qVar) {
        return new m(iVar.d, com.google.common.base.r.c(iVar.e, qVar));
    }

    public static <K, V> Map.Entry<K, V> k(K k2, V v) {
        return new i0(k2, v);
    }

    static <K> com.google.common.base.h<Map.Entry<K, ?>, K> l() {
        return j.KEY;
    }

    static <K, V> Iterator<K> m(Iterator<Map.Entry<K, V>> it) {
        return new e(it);
    }

    public static <K, V> HashMap<K, V> n() {
        return new HashMap<>();
    }

    public static <K, V> HashMap<K, V> o(Map<? extends K, ? extends V> map) {
        return new HashMap<>(map);
    }

    public static <K, V> HashMap<K, V> p(int i2) {
        return new HashMap<>(f(i2));
    }

    public static <K, V> IdentityHashMap<K, V> q() {
        return new IdentityHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> r() {
        return new LinkedHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> s(int i2) {
        return new LinkedHashMap<>(f(i2));
    }

    static boolean t(Map<?, ?> map, Object obj) {
        com.google.common.base.p.s(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static <V> V u(Map<?, V> map, Object obj) {
        com.google.common.base.p.s(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static <V> V v(Map<?, V> map, Object obj) {
        com.google.common.base.p.s(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static String w(Map<?, ?> map) {
        StringBuilder sbC = com.google.common.collect.q.c(map.size());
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

    public static <K, V1, V2> Map<K, V2> x(Map<K, V1> map, l<? super K, ? super V1, V2> lVar) {
        return new q(map, lVar);
    }

    static <V2, K, V1> Map.Entry<K, V2> y(l<? super K, ? super V1, V2> lVar, Map.Entry<K, V1> entry) {
        com.google.common.base.p.s(lVar);
        com.google.common.base.p.s(entry);
        return new c(entry, lVar);
    }

    public static <K, V1, V2> Map<K, V2> z(Map<K, V1> map, com.google.common.base.h<? super V1, V2> hVar) {
        return x(map, c(hVar));
    }
}
