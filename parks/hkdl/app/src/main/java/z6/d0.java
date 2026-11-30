package z6;

import android.os.Handler;
import g6.k2;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface d0 {

    public interface a {
        public static final a a = m0.b;

        default a a(b8.s.a aVar) {
            return this;
        }

        @Deprecated
        default a b(boolean z) {
            return this;
        }

        default a c(int i) {
            return this;
        }

        a d(l6.w wVar);

        a e(androidx.media3.exoplayer.upstream.k kVar);

        default a f(androidx.media3.exoplayer.upstream.e.a aVar) {
            return this;
        }

        d0 g(x5.r rVar);

        default a h(com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar) {
            return this;
        }
    }

    public static final class b {
        public final Object a;
        public final int b;
        public final int c;
        public final long d;
        public final int e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b a(Object obj) {
            return this.a.equals(obj) ? this : new b(obj, this.b, this.c, this.d, this.e);
        }

        public boolean b() {
            return this.b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e;
        }

        public int hashCode() {
            return ((((((((527 + this.a.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
        }

        public b(Object obj, long j) {
            this(obj, -1, -1, j, -1);
        }

        public b(Object obj, long j, int i) {
            this(obj, -1, -1, j, i);
        }

        public b(Object obj, int i, int i2, long j) {
            this(obj, i, i2, j, -1);
        }

        private b(Object obj, int i, int i2, long j, int i3) {
            this.a = obj;
            this.b = i;
            this.c = i2;
            this.d = j;
            this.e = i3;
        }
    }

    public interface c {
        void c(d0 d0Var, x5.d0 d0Var2);
    }

    x5.r a();

    void b(c0 c0Var);

    c0 c(b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j);

    default void d(x5.r rVar) {
    }

    void f(c cVar);

    void g() throws IOException;

    default x5.d0 h() {
        return null;
    }

    void j(c cVar, c6.d0 d0Var, k2 k2Var);

    void k(l0 l0Var);

    void l(Handler handler, l6.t tVar);

    void m(c cVar);

    void n(c cVar);

    void p(l6.t tVar);

    void q(Handler handler, l0 l0Var);

    default boolean s() {
        return true;
    }
}
