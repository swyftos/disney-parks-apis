package p063v5;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p059u5.m;
import p059u5.r;

/* JADX INFO: compiled from: Multimaps.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G {

    /* JADX INFO: compiled from: Multimaps.java */
    private static class a<K, V> extends AbstractC1909c<K, V> {
        transient r<? extends List<V>> g;

        a(Map<K, Collection<V>> map, r<? extends List<V>> rVar) {
            super(map);
            this.g = (r) m.j(rVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063v5.AbstractC1910d
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public List<V> s() {
            return this.g.get();
        }

        @Override // p063v5.AbstractC1912f
        Map<K, Collection<V>> e() {
            return u();
        }

        @Override // p063v5.AbstractC1912f
        Set<K> g() {
            return v();
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        b() {
        }

        abstract E<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().c(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static boolean a(E<?, ?> e, Object obj) {
        if (obj == e) {
            return true;
        }
        if (obj instanceof E) {
            return e.b().equals(((E) obj).b());
        }
        return false;
    }

    public static <K, V> InterfaceC1930y<K, V> b(Map<K, Collection<V>> map, r<? extends List<V>> rVar) {
        return new a(map, rVar);
    }
}
