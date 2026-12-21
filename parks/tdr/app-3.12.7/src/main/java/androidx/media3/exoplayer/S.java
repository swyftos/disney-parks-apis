package androidx.media3.exoplayer;

import R0.u1;

/* JADX INFO: compiled from: LoadControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final androidx.media3.exoplayer.source.r.b f19558a = new androidx.media3.exoplayer.source.r.b(new Object());

    /* JADX INFO: compiled from: LoadControl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u1 f19559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J0.E f19560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.b f19561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f19562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f19563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f19564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f19565g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f19566h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f19567i;

        public a(u1 u1Var, J0.E e10, androidx.media3.exoplayer.source.r.b bVar, long j10, long j11, float f10, boolean z10, boolean z11, long j12) {
            this.f19559a = u1Var;
            this.f19560b = e10;
            this.f19561c = bVar;
            this.f19562d = j10;
            this.f19563e = j11;
            this.f19564f = f10;
            this.f19565g = z10;
            this.f19566h = z11;
            this.f19567i = j12;
        }
    }

    default boolean a(a aVar) {
        return i(aVar.f19560b, aVar.f19561c, aVar.f19563e, aVar.f19564f, aVar.f19566h, aVar.f19567i);
    }

    @Deprecated
    default boolean b() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    default void c(u1 u1Var) {
        r();
    }

    default void d(u1 u1Var) {
        l();
    }

    default void e(u1 u1Var, J0.E e10, androidx.media3.exoplayer.source.r.b bVar, p0[] p0VarArr, X0.v vVar, Z0.x[] xVarArr) {
        p(e10, bVar, p0VarArr, vVar, xVarArr);
    }

    @Deprecated
    default long f() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    @Deprecated
    default void g() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    default void h(u1 u1Var) {
        g();
    }

    @Deprecated
    default boolean i(J0.E e10, androidx.media3.exoplayer.source.r.b bVar, long j10, float f10, boolean z10, long j11) {
        return j(j10, f10, z10, j11);
    }

    @Deprecated
    default boolean j(long j10, float f10, boolean z10, long j11) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    p002a1.b k();

    @Deprecated
    default void l() {
        throw new IllegalStateException("onStopped not implemented");
    }

    default boolean m(a aVar) {
        return s(aVar.f19562d, aVar.f19563e, aVar.f19564f);
    }

    default long n(u1 u1Var) {
        return f();
    }

    @Deprecated
    default void o(p0[] p0VarArr, X0.v vVar, Z0.x[] xVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    @Deprecated
    default void p(J0.E e10, androidx.media3.exoplayer.source.r.b bVar, p0[] p0VarArr, X0.v vVar, Z0.x[] xVarArr) {
        o(p0VarArr, vVar, xVarArr);
    }

    default boolean q(u1 u1Var) {
        return b();
    }

    @Deprecated
    default void r() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    default boolean s(long j10, long j11, float f10) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }
}
