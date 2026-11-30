package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class x {

    static class a<T> implements w<T>, Serializable {
        private static final long serialVersionUID = 0;
        private transient Object a = new Object();
        final w<T> b;
        final long c;
        volatile transient T d;
        volatile transient long e;

        a(w<T> wVar, long j) {
            this.b = wVar;
            this.c = j;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.a = new Object();
        }

        @Override // com.google.common.base.w
        public T get() {
            long j = this.e;
            long jNanoTime = System.nanoTime();
            if (j == 0 || jNanoTime - j >= 0) {
                synchronized (this.a) {
                    try {
                        if (j == this.e) {
                            T t = this.b.get();
                            this.d = t;
                            long j2 = jNanoTime + this.c;
                            if (j2 == 0) {
                                j2 = 1;
                            }
                            this.e = j2;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) k.a(this.d);
        }

        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.b + ", " + this.c + ", NANOS)";
        }
    }

    static class b<T> implements w<T>, Serializable {
        private static final long serialVersionUID = 0;
        private transient Object a = new Object();
        final w<T> b;
        volatile transient boolean c;
        transient T d;

        b(w<T> wVar) {
            this.b = (w) p.s(wVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.a = new Object();
        }

        @Override // com.google.common.base.w
        public T get() {
            if (!this.c) {
                synchronized (this.a) {
                    try {
                        if (!this.c) {
                            T t = this.b.get();
                            this.d = t;
                            this.c = true;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) k.a(this.d);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.c) {
                obj = "<supplier that returned " + this.d + ">";
            } else {
                obj = this.b;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    static class c<T> implements w<T> {
        private static final w<Void> d = new w() { // from class: com.google.common.base.y
            @Override // com.google.common.base.w
            public final Object get() {
                return x.c.a();
            }
        };
        private final Object a = new Object();
        private volatile w<T> b;
        private T c;

        c(w<T> wVar) {
            this.b = (w) p.s(wVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.base.w
        public T get() {
            w<T> wVar = this.b;
            w<T> wVar2 = (w<T>) d;
            if (wVar != wVar2) {
                synchronized (this.a) {
                    try {
                        if (this.b != wVar2) {
                            T t = this.b.get();
                            this.c = t;
                            this.b = wVar2;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) k.a(this.c);
        }

        public String toString() {
            Object obj = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == d) {
                obj = "<supplier that returned " + this.c + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    private static class d<T> implements w<T>, Serializable {
        private static final long serialVersionUID = 0;
        final T a;

        d(T t) {
            this.a = t;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return l.a(this.a, ((d) obj).a);
            }
            return false;
        }

        @Override // com.google.common.base.w
        public T get() {
            return this.a;
        }

        public int hashCode() {
            return l.b(this.a);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.a + ")";
        }
    }

    public static <T> w<T> a(w<T> wVar) {
        if ((wVar instanceof c) || (wVar instanceof b)) {
            return wVar;
        }
        return wVar instanceof Serializable ? new b(wVar) : new c(wVar);
    }

    public static <T> w<T> b(w<T> wVar, long j, TimeUnit timeUnit) {
        p.s(wVar);
        p.k(j > 0, "duration (%s %s) must be > 0", j, timeUnit);
        return new a(wVar, timeUnit.toNanos(j));
    }

    public static <T> w<T> c(T t) {
        return new d(t);
    }
}
