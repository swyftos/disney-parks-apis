package p005g1;

import j1.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import z.h0;
import z.l;
import z.n1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\ba\u0018\u0000 \u00062\u00020\u0001:\u0002\u0006\u0007J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\b\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\t\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0002H&¢\u0006\u0004\b\n\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lg1/m9;", "", "T", "Lz/h0;", "e", "()Lz/h0;", "a", "b", "f", "d", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface m9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f14033a;

    /* JADX INFO: renamed from: g1.m9$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lg1/m9$a;", "", "<init>", "()V", "Lg1/m9;", "a", "()Lg1/m9;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f14033a = new Companion();

        private Companion() {
        }

        public final m9 a() {
            return b.f14034b;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0007J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000f¨\u0006\u0018"}, d2 = {"Lg1/m9$b;", "Lg1/m9;", "<init>", "()V", "T", "Lz/h0;", "e", "()Lz/h0;", "a", "b", "f", "d", "c", "Lz/n1;", "", "Lz/n1;", "defaultSpatialSpec", "fastSpatialSpec", "slowSpatialSpec", "defaultEffectsSpec", "g", "fastEffectsSpec", "h", "slowEffectsSpec", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements m9 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f14034b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final n1<Object> defaultSpatialSpec;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private static final n1<Object> fastSpatialSpec;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private static final n1<Object> slowSpatialSpec;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final n1<Object> defaultEffectsSpec;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final n1<Object> fastEffectsSpec;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private static final n1<Object> slowEffectsSpec;

        static {
            s0 s0Var = s0.f18118a;
            defaultSpatialSpec = l.j(s0Var.c(), s0Var.d(), null, 4, null);
            fastSpatialSpec = l.j(s0Var.g(), s0Var.h(), null, 4, null);
            slowSpatialSpec = l.j(s0Var.k(), s0Var.l(), null, 4, null);
            defaultEffectsSpec = l.j(s0Var.a(), s0Var.b(), null, 4, null);
            fastEffectsSpec = l.j(s0Var.e(), s0Var.f(), null, 4, null);
            slowEffectsSpec = l.j(s0Var.i(), s0Var.j(), null, 4, null);
        }

        private b() {
        }

        @Override // p005g1.m9
        public <T> h0<T> a() {
            n1<Object> n1Var = fastSpatialSpec;
            Intrinsics.checkNotNull(n1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastSpatialSpec>");
            return n1Var;
        }

        @Override // p005g1.m9
        public <T> h0<T> b() {
            n1<Object> n1Var = slowSpatialSpec;
            Intrinsics.checkNotNull(n1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowSpatialSpec>");
            return n1Var;
        }

        @Override // p005g1.m9
        public <T> h0<T> c() {
            n1<Object> n1Var = slowEffectsSpec;
            Intrinsics.checkNotNull(n1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowEffectsSpec>");
            return n1Var;
        }

        @Override // p005g1.m9
        public <T> h0<T> d() {
            n1<Object> n1Var = fastEffectsSpec;
            Intrinsics.checkNotNull(n1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastEffectsSpec>");
            return n1Var;
        }

        @Override // p005g1.m9
        public <T> h0<T> e() {
            n1<Object> n1Var = defaultSpatialSpec;
            Intrinsics.checkNotNull(n1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultSpatialSpec>");
            return n1Var;
        }

        @Override // p005g1.m9
        public <T> h0<T> f() {
            n1<Object> n1Var = defaultEffectsSpec;
            Intrinsics.checkNotNull(n1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultEffectsSpec>");
            return n1Var;
        }
    }

    <T> h0<T> a();

    <T> h0<T> b();

    <T> h0<T> c();

    <T> h0<T> d();

    <T> h0<T> e();

    <T> h0<T> f();
}
