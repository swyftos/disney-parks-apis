package androidx.media3.exoplayer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface j1 {

    @Deprecated
    public static final z6.d0.b a = new z6.d0.b(new Object());

    public static final class a {
        public final g6.k2 a;
        public final x5.d0 b;
        public final z6.d0.b c;
        public final long d;
        public final long e;
        public final float f;
        public final boolean g;
        public final boolean h;
        public final long i;
        public final long j;

        public a(g6.k2 k2Var, x5.d0 d0Var, z6.d0.b bVar, long j, long j2, float f, boolean z, boolean z2, long j3, long j4) {
            this.a = k2Var;
            this.b = d0Var;
            this.c = bVar;
            this.d = j;
            this.e = j2;
            this.f = f;
            this.g = z;
            this.h = z2;
            this.i = j3;
            this.j = j4;
        }
    }

    @Deprecated
    default void a() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    @Deprecated
    default void b() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    default boolean c() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    androidx.media3.exoplayer.upstream.b d(g6.k2 k2Var);

    default boolean e(g6.k2 k2Var) {
        return c();
    }

    default boolean f(a aVar) {
        return i(aVar.d, aVar.e, aVar.f);
    }

    default void g(a aVar, z6.l1 l1Var, androidx.media3.exoplayer.trackselection.r[] rVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default void h(g6.k2 k2Var) {
        o();
    }

    @Deprecated
    default boolean i(long j, long j2, float f) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    default boolean j(a aVar) {
        return p(aVar.b, aVar.c, aVar.e, aVar.f, aVar.h, aVar.i);
    }

    default boolean k(g6.k2 k2Var, x5.d0 d0Var, z6.d0.b bVar, long j) {
        z5.v.h("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    @Deprecated
    default long l() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    default long m(g6.k2 k2Var) {
        return l();
    }

    @Deprecated
    default boolean n(long j, float f, boolean z, long j2) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    @Deprecated
    default void o() {
        throw new IllegalStateException("onStopped not implemented");
    }

    @Deprecated
    default boolean p(x5.d0 d0Var, z6.d0.b bVar, long j, float f, boolean z, long j2) {
        return n(j, f, z, j2);
    }

    default void q(g6.k2 k2Var) {
        b();
    }

    default void r(g6.k2 k2Var) {
        a();
    }
}
