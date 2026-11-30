package dl0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class l<T> implements e<Set<T>> {
    private static final e<Set<Object>> c = f.a(Collections.EMPTY_SET);
    private final List<j<T>> a;
    private final List<j<Collection<T>>> b;

    public static final class b<T> {
        private final List<j<T>> a;
        private final List<j<Collection<T>>> b;

        public b<T> a(j<? extends Collection<? extends T>> jVar) {
            this.b.add(jVar);
            return this;
        }

        public b<T> b(j<? extends T> jVar) {
            this.a.add(jVar);
            return this;
        }

        public l<T> c() {
            return new l<>(this.a, this.b);
        }

        private b(int i, int i2) {
            this.a = dl0.b.d(i);
            this.b = dl0.b.d(i2);
        }
    }

    public static <T> b<T> a(int i, int i2) {
        return new b<>(i, i2);
    }

    public static <T> e<Set<T>> b() {
        return (e<Set<T>>) c;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(this.b.size());
        int size2 = this.b.size();
        for (int i = 0; i < size2; i++) {
            Collection<T> collection = this.b.get(i).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetB = dl0.b.b(size);
        int size3 = this.a.size();
        for (int i2 = 0; i2 < size3; i2++) {
            hashSetB.add(i.b(this.a.get(i2).get()));
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            Iterator it = ((Collection) arrayList.get(i3)).iterator();
            while (it.hasNext()) {
                hashSetB.add(i.b(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetB);
    }

    private l(List<j<T>> list, List<j<Collection<T>>> list2) {
        this.a = list;
        this.b = list2;
    }
}
