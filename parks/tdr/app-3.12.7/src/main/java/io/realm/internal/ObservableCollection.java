package io.realm.internal;

import io.realm.F;
import io.realm.G;
import io.realm.T;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public interface ObservableCollection {

    public static class a implements j.a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OsCollectionChangeSet f34713a;

        a(OsCollectionChangeSet osCollectionChangeSet) {
            this.f34713a = osCollectionChangeSet;
        }

        @Override // io.realm.internal.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(b bVar, Object obj) {
            bVar.a(obj, this.f34713a);
        }
    }

    public static class b<T> extends j.b<T, Object> {
        b(T t10, Object obj) {
            super(t10, obj);
        }

        public void a(T t10, OsCollectionChangeSet osCollectionChangeSet) {
            S s10 = this.f34841b;
            if (s10 instanceof G) {
                ((G) s10).a(t10, new r(osCollectionChangeSet));
            } else {
                if (s10 instanceof T) {
                    ((T) s10).a(t10);
                    return;
                }
                throw new RuntimeException("Unsupported listener type: " + this.f34841b);
            }
        }
    }

    public static class c<T> implements G<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T<T> f34714a;

        public c(T<T> t10) {
            this.f34714a = t10;
        }

        @Override // io.realm.G
        public void a(T t10, F f10) {
            this.f34714a.a(t10);
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && this.f34714a == ((c) obj).f34714a;
        }

        public int hashCode() {
            return this.f34714a.hashCode();
        }
    }

    void notifyChangeListeners(long j10);
}
