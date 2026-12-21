package p267u5;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p254t5.m;
import p254t5.r;

/* JADX INFO: compiled from: Multimaps.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G {

    /* JADX INFO: compiled from: Multimaps.java */
    private static class a<K, V> extends AbstractC5157c<K, V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        transient r<? extends List<V>> f55104g;

        a(Map<K, Collection<V>> map, r<? extends List<V>> rVar) {
            super(map);
            this.f55104g = (r) m.j(rVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p267u5.AbstractC5158d
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public List<V> s() {
            return this.f55104g.get();
        }

        @Override // p267u5.AbstractC5160f
        Map<K, Collection<V>> e() {
            return u();
        }

        @Override // p267u5.AbstractC5160f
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

    static boolean a(E<?, ?> e10, Object obj) {
        if (obj == e10) {
            return true;
        }
        if (obj instanceof E) {
            return e10.b().equals(((E) obj).b());
        }
        return false;
    }

    public static <K, V> InterfaceC5178y<K, V> b(Map<K, Collection<V>> map, r<? extends List<V>> rVar) {
        return new a(map, rVar);
    }
}
