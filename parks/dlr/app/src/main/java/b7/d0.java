package b7;

import android.os.Handler;
import java.io.IOException;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
public interface d0 {

    public interface a {
        public static final a a = m0.b;

        default a a(g8.s.a aVar) {
            return this;
        }

        @Deprecated
        default a b(boolean z) {
            return this;
        }

        default a c(int i) {
            return this;
        }

        default a d(f7.e.a aVar) {
            return this;
        }

        a e(q6.w wVar);

        a f(f7.k kVar);

        d0 g(e6.r rVar);

        default a h(com.google.common.base.z<g7.a> zVar) {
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
        void a(d0 d0Var, e6.d0 d0Var2);
    }

    void a(c cVar);

    void b(c cVar);

    default void c(e6.r rVar) {
    }

    void e(Handler handler, l0 l0Var);

    default e6.d0 getInitialTimeline() {
        return null;
    }

    e6.r getMediaItem();

    void h(c0 c0Var);

    void i(c cVar, j6.x xVar, k2 k2Var);

    default boolean isSingleWindow() {
        return true;
    }

    void k(Handler handler, q6.t tVar);

    void m(q6.t tVar);

    void maybeThrowSourceInfoRefreshError() throws IOException;

    c0 o(b bVar, f7.b bVar2, long j);

    void p(c cVar);

    void q(l0 l0Var);
}
