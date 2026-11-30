package pd;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import z.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Lpd/b;", "", "<init>", "()V", "Lod/g$c;", "animation", "Landroidx/compose/animation/h;", "a", "(Lod/g$c;)Landroidx/compose/animation/h;", "Landroidx/compose/animation/j;", "b", "(Lod/g$c;)Landroidx/compose/animation/j;", "Lod/g$d;", "gesture", "c", "(Lod/g$d;)Landroidx/compose/animation/j;", "", "Ljava/util/Map;", "enterAnimationMap", "exitAnimationMap", "d", "gestureAnimationMap", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Map<od.g.c, androidx.compose.animation.h> enterAnimationMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Map<od.g.c, androidx.compose.animation.j> exitAnimationMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Map<od.g.d, androidx.compose.animation.j> gestureAnimationMap;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function1<Integer, Integer> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: pd.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class C0086b extends Lambda implements Function1<Integer, Integer> {
        public static final C0086b a = new C0086b();

        C0086b() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class c extends Lambda implements Function1<Integer, Integer> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class d extends Lambda implements Function1<Integer, Integer> {
        public static final d a = new d();

        d() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class e extends Lambda implements Function1<Integer, Integer> {
        public static final e a = new e();

        e() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class f extends Lambda implements Function1<Integer, Integer> {
        public static final f a = new f();

        f() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class g extends Lambda implements Function1<Integer, Integer> {
        public static final g a = new g();

        g() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class h extends Lambda implements Function1<Integer, Integer> {
        public static final h a = new h();

        h() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class i extends Lambda implements Function1<Integer, Integer> {
        public static final i a = new i();

        i() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class j extends Lambda implements Function1<Integer, Integer> {
        public static final j a = new j();

        j() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class k extends Lambda implements Function1<Integer, Integer> {
        public static final k a = new k();

        k() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class l extends Lambda implements Function1<Integer, Integer> {
        public static final l a = new l();

        l() {
            super(1);
        }

        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static {
        od.g.c cVar = od.g.c.LEFT;
        Pair pair = TuplesKt.to(cVar, androidx.compose.animation.f.A(z.l.l(300, 0, (e0) null, 6, (Object) null), a.a));
        od.g.c cVar2 = od.g.c.RIGHT;
        Pair pair2 = TuplesKt.to(cVar2, androidx.compose.animation.f.A(z.l.l(300, 0, (e0) null, 6, (Object) null), C0086b.a));
        od.g.c cVar3 = od.g.c.TOP;
        Pair pair3 = TuplesKt.to(cVar3, androidx.compose.animation.f.C(z.l.l(300, 0, (e0) null, 6, (Object) null), c.a));
        od.g.c cVar4 = od.g.c.BOTTOM;
        Pair pair4 = TuplesKt.to(cVar4, androidx.compose.animation.f.C(z.l.l(300, 0, (e0) null, 6, (Object) null), d.a));
        od.g.c cVar5 = od.g.c.FADE;
        enterAnimationMap = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(cVar5, androidx.compose.animation.f.o(z.l.l(300, 0, (e0) null, 6, (Object) null), 0.0f, 2, (Object) null))});
        exitAnimationMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(cVar, androidx.compose.animation.f.F(z.l.l(300, 0, (e0) null, 6, (Object) null), e.a)), TuplesKt.to(cVar2, androidx.compose.animation.f.F(z.l.l(300, 0, (e0) null, 6, (Object) null), f.a)), TuplesKt.to(cVar3, androidx.compose.animation.f.H(z.l.l(300, 0, (e0) null, 6, (Object) null), g.a)), TuplesKt.to(cVar4, androidx.compose.animation.f.H(z.l.l(300, 0, (e0) null, 6, (Object) null), h.a)), TuplesKt.to(cVar5, androidx.compose.animation.f.q(z.l.l(300, 0, (e0) null, 6, (Object) null), 0.0f, 2, (Object) null))});
        gestureAnimationMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(od.g.d.SWIPE_UP, androidx.compose.animation.f.H(z.l.l(300, 0, (e0) null, 6, (Object) null), i.a)), TuplesKt.to(od.g.d.SWIPE_DOWN, androidx.compose.animation.f.H(z.l.l(300, 0, (e0) null, 6, (Object) null), j.a)), TuplesKt.to(od.g.d.SWIPE_LEFT, androidx.compose.animation.f.F(z.l.l(300, 0, (e0) null, 6, (Object) null), k.a)), TuplesKt.to(od.g.d.SWIPE_RIGHT, androidx.compose.animation.f.F(z.l.l(300, 0, (e0) null, 6, (Object) null), l.a)), TuplesKt.to(od.g.d.TAP_BACKGROUND, androidx.compose.animation.f.q(z.l.l(300, 0, (e0) null, 6, (Object) null), 0.0f, 2, (Object) null))});
    }

    private b() {
    }

    public final androidx.compose.animation.h a(od.g.c animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        androidx.compose.animation.h hVar = enterAnimationMap.get(animation);
        return hVar == null ? androidx.compose.animation.h.a.a() : hVar;
    }

    public final androidx.compose.animation.j b(od.g.c animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        androidx.compose.animation.j jVar = exitAnimationMap.get(animation);
        return jVar == null ? androidx.compose.animation.j.a.a() : jVar;
    }

    public final androidx.compose.animation.j c(od.g.d gesture) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        androidx.compose.animation.j jVar = gestureAnimationMap.get(gesture);
        return jVar == null ? androidx.compose.animation.j.a.a() : jVar;
    }
}
