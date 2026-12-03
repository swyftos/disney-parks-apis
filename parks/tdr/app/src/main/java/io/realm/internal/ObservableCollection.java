package io.realm.internal;

import io.realm.F;
import io.realm.G;
import io.realm.T;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public interface ObservableCollection {

    public static class a implements j.a<b> {
        private final OsCollectionChangeSet a;

        a(OsCollectionChangeSet osCollectionChangeSet) {
            this.a = osCollectionChangeSet;
        }

        @Override // io.realm.internal.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(b bVar, Object obj) {
            bVar.a(obj, this.a);
        }
    }

    public static class b<T> extends j.b<T, Object> {
        b(T t, Object obj) {
            super(t, obj);
        }

        public void a(T t, OsCollectionChangeSet osCollectionChangeSet) {
            S s = this.b;
            if (s instanceof G) {
                ((G) s).a(t, new r(osCollectionChangeSet));
            } else {
                if (s instanceof T) {
                    ((T) s).a(t);
                    return;
                }
                throw new RuntimeException("Unsupported listener type: " + this.b);
            }
        }
    }

    public static class c<T> implements G<T> {
        private final T<T> a;

        public c(T<T> t) {
            this.a = t;
        }

        @Override // io.realm.G
        public void a(T t, F f) {
            this.a.a(t);
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && this.a == ((c) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    void notifyChangeListeners(long j);
}
