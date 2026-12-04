package io.realm.internal;

import io.realm.internal.j.b;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: ObserverPairList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class j<T extends b> {
    private List<T> a = new CopyOnWriteArrayList();
    private boolean b = false;

    /* JADX INFO: compiled from: ObserverPairList.java */
    public interface a<T extends b> {
        void a(T t, Object obj);
    }

    /* JADX INFO: compiled from: ObserverPairList.java */
    public static abstract class b<T, S> {
        final WeakReference<T> a;
        protected final S b;
        boolean c = false;

        public b(T t, S s) {
            this.b = s;
            this.a = new WeakReference<>(t);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.b.equals(bVar.b) && this.a.get() == bVar.a.get()) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            T t = this.a.get();
            int iHashCode = (527 + (t != null ? t.hashCode() : 0)) * 31;
            S s = this.b;
            return iHashCode + (s != null ? s.hashCode() : 0);
        }
    }

    public void a(T t) {
        if (!this.a.contains(t)) {
            this.a.add(t);
            t.c = false;
        }
        if (this.b) {
            this.b = false;
        }
    }

    public void b() {
        this.b = true;
        this.a.clear();
    }

    public void c(a<T> aVar) {
        for (T t : this.a) {
            if (this.b) {
                return;
            }
            Object obj = t.a.get();
            if (obj == null) {
                this.a.remove(t);
            } else if (!t.c) {
                aVar.a(t, obj);
            }
        }
    }

    public boolean d() {
        return this.a.isEmpty();
    }

    public <S, U> void e(S s, U u) {
        for (T t : this.a) {
            if (s == t.a.get() && u.equals(t.b)) {
                t.c = true;
                this.a.remove(t);
                return;
            }
        }
    }

    void f(Object obj) {
        for (T t : this.a) {
            Object obj2 = t.a.get();
            if (obj2 == null || obj2 == obj) {
                t.c = true;
                this.a.remove(t);
            }
        }
    }

    public int g() {
        return this.a.size();
    }
}
