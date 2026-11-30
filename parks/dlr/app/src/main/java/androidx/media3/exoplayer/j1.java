package androidx.media3.exoplayer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface j1 {

    @Deprecated
    public static final b7.d0.b a = new b7.d0.b(new Object());

    public static final class a {
        public final m6.k2 a;
        public final e6.d0 b;
        public final b7.d0.b c;
        public final long d;
        public final long e;
        public final float f;
        public final boolean g;
        public final boolean h;
        public final long i;
        public final long j;

        public a(m6.k2 k2Var, e6.d0 d0Var, b7.d0.b bVar, long j, long j2, float f, boolean z, boolean z2, long j3, long j4) {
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

    default void a(m6.k2 k2Var) {
        onStopped();
    }

    f7.b b(m6.k2 k2Var);

    default boolean c(a aVar) {
        return shouldContinueLoading(aVar.d, aVar.e, aVar.f);
    }

    default long d(m6.k2 k2Var) {
        return getBackBufferDurationUs();
    }

    default void e(m6.k2 k2Var) {
        onPrepared();
    }

    default boolean f(a aVar) {
        return i(aVar.b, aVar.c, aVar.e, aVar.f, aVar.h, aVar.i);
    }

    default void g(a aVar, b7.l1 l1Var, e7.r[] rVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    @Deprecated
    default long getBackBufferDurationUs() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    default void h(m6.k2 k2Var) {
        onReleased();
    }

    @Deprecated
    default boolean i(e6.d0 d0Var, b7.d0.b bVar, long j, float f, boolean z, long j2) {
        return shouldStartPlayback(j, f, z, j2);
    }

    default boolean j(m6.k2 k2Var, e6.d0 d0Var, b7.d0.b bVar, long j) {
        h6.t.h("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    default boolean k(m6.k2 k2Var) {
        return retainBackBufferFromKeyframe();
    }

    @Deprecated
    default void onPrepared() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    @Deprecated
    default void onReleased() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    default void onStopped() {
        throw new IllegalStateException("onStopped not implemented");
    }

    @Deprecated
    default boolean retainBackBufferFromKeyframe() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    @Deprecated
    default boolean shouldContinueLoading(long j, long j2, float f) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    @Deprecated
    default boolean shouldStartPlayback(long j, float f, boolean z, long j2) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }
}
