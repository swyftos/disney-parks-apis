package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class a0 {

    static class a<T> implements z<T>, Serializable {
        private static final long serialVersionUID = 0;
        private transient Object a = new Object();
        final z<T> b;
        final long c;
        volatile transient T d;
        volatile transient long e;

        a(z<T> zVar, long j) {
            this.b = zVar;
            this.c = j;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.a = new Object();
        }

        @Override // com.google.common.base.z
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
            return (T) n.a(this.d);
        }

        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.b + ", " + this.c + ", NANOS)";
        }
    }

    static class b<T> implements z<T>, Serializable {
        private static final long serialVersionUID = 0;
        private transient Object a = new Object();
        final z<T> b;
        volatile transient boolean c;
        transient T d;

        b(z<T> zVar) {
            this.b = (z) s.s(zVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.a = new Object();
        }

        @Override // com.google.common.base.z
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
            return (T) n.a(this.d);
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

    static class c<T> implements z<T> {
        private static final z<Void> d = new z() { // from class: com.google.common.base.b0
            @Override // com.google.common.base.z
            public final Object get() {
                return a0.c.a();
            }
        };
        private final Object a = new Object();
        private volatile z<T> b;
        private T c;

        c(z<T> zVar) {
            this.b = (z) s.s(zVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.base.z
        public T get() {
            z<T> zVar = this.b;
            z<T> zVar2 = (z<T>) d;
            if (zVar != zVar2) {
                synchronized (this.a) {
                    try {
                        if (this.b != zVar2) {
                            T t = this.b.get();
                            this.c = t;
                            this.b = zVar2;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) n.a(this.c);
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

    private static class d<T> implements z<T>, Serializable {
        private static final long serialVersionUID = 0;
        final T a;

        d(T t) {
            this.a = t;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return o.a(this.a, ((d) obj).a);
            }
            return false;
        }

        @Override // com.google.common.base.z
        public T get() {
            return this.a;
        }

        public int hashCode() {
            return o.b(this.a);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.a + ")";
        }
    }

    public static <T> z<T> a(z<T> zVar) {
        if ((zVar instanceof c) || (zVar instanceof b)) {
            return zVar;
        }
        return zVar instanceof Serializable ? new b(zVar) : new c(zVar);
    }

    public static <T> z<T> b(z<T> zVar, long j, TimeUnit timeUnit) {
        s.s(zVar);
        s.k(j > 0, "duration (%s %s) must be > 0", j, timeUnit);
        return new a(zVar, timeUnit.toNanos(j));
    }

    public static <T> z<T> c(T t) {
        return new d(t);
    }
}
