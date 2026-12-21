package androidx.media3.exoplayer.source;

import R0.u1;
import android.os.Handler;
import java.io.IOException;

/* JADX INFO: compiled from: MediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface r {

    /* JADX INFO: compiled from: MediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f20664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f20666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f20667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f20668e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b a(Object obj) {
            return this.f20664a.equals(obj) ? this : new b(obj, this.f20665b, this.f20666c, this.f20667d, this.f20668e);
        }

        public boolean b() {
            return this.f20665b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f20664a.equals(bVar.f20664a) && this.f20665b == bVar.f20665b && this.f20666c == bVar.f20666c && this.f20667d == bVar.f20667d && this.f20668e == bVar.f20668e;
        }

        public int hashCode() {
            return ((((((((527 + this.f20664a.hashCode()) * 31) + this.f20665b) * 31) + this.f20666c) * 31) + ((int) this.f20667d)) * 31) + this.f20668e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            this(obj, i10, i11, j10, -1);
        }

        private b(Object obj, int i10, int i11, long j10, int i12) {
            this.f20664a = obj;
            this.f20665b = i10;
            this.f20666c = i11;
            this.f20667d = j10;
            this.f20668e = i12;
        }
    }

    /* JADX INFO: compiled from: MediaSource.java */
    public interface c {
        void a(r rVar, J0.E e10);
    }

    void a(Handler handler, s sVar);

    void b(s sVar);

    J0.u c();

    void d(c cVar, O0.o oVar, u1 u1Var);

    void e(Handler handler, androidx.media3.exoplayer.drm.h hVar);

    void f(androidx.media3.exoplayer.drm.h hVar);

    void g(q qVar);

    q h(b bVar, p002a1.b bVar2, long j10);

    void i(c cVar);

    void k(c cVar);

    void l(c cVar);

    void n() throws IOException;

    default boolean o() {
        return true;
    }

    default J0.E p() {
        return null;
    }

    /* JADX INFO: compiled from: MediaSource.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20663a = t.f20674b;

        a b(T0.k kVar);

        r c(J0.u uVar);

        a e(androidx.media3.exoplayer.upstream.b bVar);

        default a a(A1.r.a aVar) {
            return this;
        }

        default a d(p002a1.e eVar) {
            return this;
        }

        @Deprecated
        default a f(boolean z10) {
            return this;
        }
    }

    default void j(J0.u uVar) {
    }
}
