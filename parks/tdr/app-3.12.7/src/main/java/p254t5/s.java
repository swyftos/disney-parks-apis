package p254t5;

import java.io.Serializable;

/* JADX INFO: compiled from: Suppliers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class s {

    /* JADX INFO: compiled from: Suppliers.java */
    static class a<T> implements r<T>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r<T> f51874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile transient boolean f51875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient T f51876c;

        a(r<T> rVar) {
            this.f51874a = (r) m.j(rVar);
        }

        @Override // p254t5.r
        public T get() {
            if (!this.f51875b) {
                synchronized (this) {
                    try {
                        if (!this.f51875b) {
                            T t10 = this.f51874a.get();
                            this.f51876c = t10;
                            this.f51875b = true;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) j.a(this.f51876c);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (this.f51875b) {
                obj = "<supplier that returned " + this.f51876c + ">";
            } else {
                obj = this.f51874a;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    static class b<T> implements r<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final r<Void> f51877c = new r() { // from class: t5.t
            @Override // p254t5.r
            public final Object get() {
                return s.b.a();
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile r<T> f51878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private T f51879b;

        b(r<T> rVar) {
            this.f51878a = (r) m.j(rVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // p254t5.r
        public T get() {
            r<T> rVar = this.f51878a;
            r<T> rVar2 = (r<T>) f51877c;
            if (rVar != rVar2) {
                synchronized (this) {
                    try {
                        if (this.f51878a != rVar2) {
                            T t10 = this.f51878a.get();
                            this.f51879b = t10;
                            this.f51878a = rVar2;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) j.a(this.f51879b);
        }

        public String toString() {
            Object obj = this.f51878a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (obj == f51877c) {
                obj = "<supplier that returned " + this.f51879b + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static <T> r<T> a(r<T> rVar) {
        if ((rVar instanceof b) || (rVar instanceof a)) {
            return rVar;
        }
        return rVar instanceof Serializable ? new a(rVar) : new b(rVar);
    }
}
