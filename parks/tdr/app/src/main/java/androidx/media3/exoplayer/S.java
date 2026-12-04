package androidx.media3.exoplayer;

import S0.u1;

/* JADX INFO: compiled from: LoadControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final androidx.media3.exoplayer.source.r.b f10206a = new androidx.media3.exoplayer.source.r.b(new Object());

    /* JADX INFO: compiled from: LoadControl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u1 f10207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K0.E f10208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.b f10209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f10210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f10211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f10212f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f10213g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f10214h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f10215i;

        public a(u1 u1Var, K0.E e5, androidx.media3.exoplayer.source.r.b bVar, long j5, long j6, float f5, boolean z4, boolean z5, long j7) {
            this.f10207a = u1Var;
            this.f10208b = e5;
            this.f10209c = bVar;
            this.f10210d = j5;
            this.f10211e = j6;
            this.f10212f = f5;
            this.f10213g = z4;
            this.f10214h = z5;
            this.f10215i = j7;
        }
    }

    default boolean a(a aVar) {
        return o(aVar.f10208b, aVar.f10209c, aVar.f10211e, aVar.f10212f, aVar.f10214h, aVar.f10215i);
    }

    default long b(u1 u1Var) {
        return f();
    }

    @Deprecated
    default boolean c() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    default void d(u1 u1Var, K0.E e5, androidx.media3.exoplayer.source.r.b bVar, p0[] p0VarArr, Y0.v vVar, p002a1.x[] xVarArr) {
        n(e5, bVar, p0VarArr, vVar, xVarArr);
    }

    default boolean e(u1 u1Var) {
        return c();
    }

    @Deprecated
    default long f() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    @Deprecated
    default void g() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    @Deprecated
    default boolean h(long j5, float f5, boolean z4, long j6) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    p008b1.b i();

    @Deprecated
    default void j() {
        throw new IllegalStateException("onStopped not implemented");
    }

    default void k(u1 u1Var) {
        j();
    }

    default boolean l(a aVar) {
        return r(aVar.f10210d, aVar.f10211e, aVar.f10212f);
    }

    @Deprecated
    default void m(p0[] p0VarArr, Y0.v vVar, p002a1.x[] xVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    @Deprecated
    default void n(K0.E e5, androidx.media3.exoplayer.source.r.b bVar, p0[] p0VarArr, Y0.v vVar, p002a1.x[] xVarArr) {
        m(p0VarArr, vVar, xVarArr);
    }

    @Deprecated
    default boolean o(K0.E e5, androidx.media3.exoplayer.source.r.b bVar, long j5, float f5, boolean z4, long j6) {
        return h(j5, f5, z4, j6);
    }

    @Deprecated
    default void p() {
        throw new IllegalStateException("onReleased not implemented");
    }

    default void q(u1 u1Var) {
        g();
    }

    @Deprecated
    default boolean r(long j5, long j6, float f5) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    default void s(u1 u1Var) {
        p();
    }
}
