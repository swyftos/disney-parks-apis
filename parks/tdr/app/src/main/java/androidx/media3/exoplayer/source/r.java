package androidx.media3.exoplayer.source;

import S0.u1;
import android.os.Handler;
import java.io.IOException;

/* JADX INFO: compiled from: MediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface r {

    /* JADX INFO: compiled from: MediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f11312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f11315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11316e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b a(Object obj) {
            return this.f11312a.equals(obj) ? this : new b(obj, this.f11313b, this.f11314c, this.f11315d, this.f11316e);
        }

        public boolean b() {
            return this.f11313b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f11312a.equals(bVar.f11312a) && this.f11313b == bVar.f11313b && this.f11314c == bVar.f11314c && this.f11315d == bVar.f11315d && this.f11316e == bVar.f11316e;
        }

        public int hashCode() {
            return ((((((((527 + this.f11312a.hashCode()) * 31) + this.f11313b) * 31) + this.f11314c) * 31) + ((int) this.f11315d)) * 31) + this.f11316e;
        }

        public b(Object obj, long j5) {
            this(obj, -1, -1, j5, -1);
        }

        public b(Object obj, long j5, int i5) {
            this(obj, -1, -1, j5, i5);
        }

        public b(Object obj, int i5, int i6, long j5) {
            this(obj, i5, i6, j5, -1);
        }

        private b(Object obj, int i5, int i6, long j5, int i7) {
            this.f11312a = obj;
            this.f11313b = i5;
            this.f11314c = i6;
            this.f11315d = j5;
            this.f11316e = i7;
        }
    }

    /* JADX INFO: compiled from: MediaSource.java */
    public interface c {
        void a(r rVar, K0.E e5);
    }

    void a(Handler handler, s sVar);

    void b(s sVar);

    q d(b bVar, p008b1.b bVar2, long j5);

    K0.u e();

    void f(Handler handler, androidx.media3.exoplayer.drm.h hVar);

    void g(androidx.media3.exoplayer.drm.h hVar);

    void h(q qVar);

    void i(c cVar, P0.o oVar, u1 u1Var);

    void j(c cVar);

    void k(c cVar);

    void l(c cVar);

    void n() throws IOException;

    default boolean o() {
        return true;
    }

    default K0.E p() {
        return null;
    }

    /* JADX INFO: compiled from: MediaSource.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11311a = t.f11322b;

        a c(U0.k kVar);

        r d(K0.u uVar);

        a e(androidx.media3.exoplayer.upstream.b bVar);

        default a a(B1.r.a aVar) {
            return this;
        }

        default a b(p008b1.e eVar) {
            return this;
        }

        @Deprecated
        default a f(boolean z4) {
            return this;
        }
    }

    default void c(K0.u uVar) {
    }
}
