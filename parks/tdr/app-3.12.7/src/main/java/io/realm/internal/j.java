package io.realm.internal;

import io.realm.internal.j.b;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: ObserverPairList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class j<T extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<T> f34838a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34839b = false;

    /* JADX INFO: compiled from: ObserverPairList.java */
    public interface a<T extends b> {
        void a(T t10, Object obj);
    }

    /* JADX INFO: compiled from: ObserverPairList.java */
    public static abstract class b<T, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<T> f34840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final S f34841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f34842c = false;

        public b(T t10, S s10) {
            this.f34841b = s10;
            this.f34840a = new WeakReference<>(t10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f34841b.equals(bVar.f34841b) && this.f34840a.get() == bVar.f34840a.get()) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            T t10 = this.f34840a.get();
            int iHashCode = (527 + (t10 != null ? t10.hashCode() : 0)) * 31;
            S s10 = this.f34841b;
            return iHashCode + (s10 != null ? s10.hashCode() : 0);
        }
    }

    public void a(T t10) {
        if (!this.f34838a.contains(t10)) {
            this.f34838a.add(t10);
            t10.f34842c = false;
        }
        if (this.f34839b) {
            this.f34839b = false;
        }
    }

    public void b() {
        this.f34839b = true;
        this.f34838a.clear();
    }

    public void c(a<T> aVar) {
        for (T t10 : this.f34838a) {
            if (this.f34839b) {
                return;
            }
            Object obj = t10.f34840a.get();
            if (obj == null) {
                this.f34838a.remove(t10);
            } else if (!t10.f34842c) {
                aVar.a(t10, obj);
            }
        }
    }

    public boolean d() {
        return this.f34838a.isEmpty();
    }

    public <S, U> void e(S s10, U u10) {
        for (T t10 : this.f34838a) {
            if (s10 == t10.f34840a.get() && u10.equals(t10.f34841b)) {
                t10.f34842c = true;
                this.f34838a.remove(t10);
                return;
            }
        }
    }

    void f(Object obj) {
        for (T t10 : this.f34838a) {
            Object obj2 = t10.f34840a.get();
            if (obj2 == null || obj2 == obj) {
                t10.f34842c = true;
                this.f34838a.remove(t10);
            }
        }
    }

    public int g() {
        return this.f34838a.size();
    }
}
