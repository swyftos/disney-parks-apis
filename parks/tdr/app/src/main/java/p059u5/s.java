package p059u5;

import java.io.Serializable;

/* JADX INFO: compiled from: Suppliers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class s {

    /* JADX INFO: compiled from: Suppliers.java */
    static class a<T> implements r<T>, Serializable {
        final r<T> a;
        volatile transient boolean b;
        transient T c;

        a(r<T> rVar) {
            this.a = (r) m.j(rVar);
        }

        @Override // p059u5.r
        public T get() {
            if (!this.b) {
                synchronized (this) {
                    try {
                        if (!this.b) {
                            T t = this.a.get();
                            this.c = t;
                            this.b = true;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) j.a(this.c);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.b) {
                obj = "<supplier that returned " + this.c + ">";
            } else {
                obj = this.a;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    static class b<T> implements r<T> {
        private static final r<Void> c = new r() { // from class: u5.t
            @Override // p059u5.r
            public final Object get() {
                return s.b.a();
            }
        };
        private volatile r<T> a;
        private T b;

        b(r<T> rVar) {
            this.a = (r) m.j(rVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // p059u5.r
        public T get() {
            r<T> rVar = this.a;
            r<T> rVar2 = (r<T>) c;
            if (rVar != rVar2) {
                synchronized (this) {
                    try {
                        if (this.a != rVar2) {
                            T t = this.a.get();
                            this.b = t;
                            this.a = rVar2;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) j.a(this.b);
        }

        public String toString() {
            Object obj = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == c) {
                obj = "<supplier that returned " + this.b + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    public static <T> r<T> a(r<T> rVar) {
        if ((rVar instanceof b) || (rVar instanceof a)) {
            return rVar;
        }
        return rVar instanceof Serializable ? new a(rVar) : new b(rVar);
    }
}
