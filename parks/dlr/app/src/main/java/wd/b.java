package wd;

import a0.e0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Lwd/b;", "", "<init>", "()V", "Lvd/g$c;", "animation", "Landroidx/compose/animation/h;", "a", "(Lvd/g$c;)Landroidx/compose/animation/h;", "Landroidx/compose/animation/j;", "b", "(Lvd/g$c;)Landroidx/compose/animation/j;", "Lvd/g$d;", "gesture", "c", "(Lvd/g$d;)Landroidx/compose/animation/j;", "", "Ljava/util/Map;", "enterAnimationMap", "exitAnimationMap", "d", "gestureAnimationMap", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Map<vd.g.c, androidx.compose.animation.h> enterAnimationMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Map<vd.g.c, androidx.compose.animation.j> exitAnimationMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Map<vd.g.d, androidx.compose.animation.j> gestureAnimationMap;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function1<Integer, Integer> {
        public static final a l = new a();

        a() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: wd.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class C0104b extends Lambda implements Function1<Integer, Integer> {
        public static final C0104b l = new C0104b();

        C0104b() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class c extends Lambda implements Function1<Integer, Integer> {
        public static final c l = new c();

        c() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class d extends Lambda implements Function1<Integer, Integer> {
        public static final d l = new d();

        d() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class e extends Lambda implements Function1<Integer, Integer> {
        public static final e l = new e();

        e() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class f extends Lambda implements Function1<Integer, Integer> {
        public static final f l = new f();

        f() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class g extends Lambda implements Function1<Integer, Integer> {
        public static final g l = new g();

        g() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class h extends Lambda implements Function1<Integer, Integer> {
        public static final h l = new h();

        h() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class i extends Lambda implements Function1<Integer, Integer> {
        public static final i l = new i();

        i() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class j extends Lambda implements Function1<Integer, Integer> {
        public static final j l = new j();

        j() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class k extends Lambda implements Function1<Integer, Integer> {
        public static final k l = new k();

        k() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(-i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 5, 1})
    static final class l extends Lambda implements Function1<Integer, Integer> {
        public static final l l = new l();

        l() {
            super(1);
        }

        @NotNull
        public final Integer a(int i) {
            return Integer.valueOf(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static {
        vd.g.c cVar = vd.g.c.LEFT;
        Pair pair = TuplesKt.to(cVar, androidx.compose.animation.f.A(a0.l.l(300, 0, (e0) null, 6, (Object) null), a.l));
        vd.g.c cVar2 = vd.g.c.RIGHT;
        Pair pair2 = TuplesKt.to(cVar2, androidx.compose.animation.f.A(a0.l.l(300, 0, (e0) null, 6, (Object) null), C0104b.l));
        vd.g.c cVar3 = vd.g.c.TOP;
        Pair pair3 = TuplesKt.to(cVar3, androidx.compose.animation.f.C(a0.l.l(300, 0, (e0) null, 6, (Object) null), c.l));
        vd.g.c cVar4 = vd.g.c.BOTTOM;
        Pair pair4 = TuplesKt.to(cVar4, androidx.compose.animation.f.C(a0.l.l(300, 0, (e0) null, 6, (Object) null), d.l));
        vd.g.c cVar5 = vd.g.c.FADE;
        enterAnimationMap = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(cVar5, androidx.compose.animation.f.o(a0.l.l(300, 0, (e0) null, 6, (Object) null), 0.0f, 2, (Object) null))});
        exitAnimationMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(cVar, androidx.compose.animation.f.F(a0.l.l(300, 0, (e0) null, 6, (Object) null), e.l)), TuplesKt.to(cVar2, androidx.compose.animation.f.F(a0.l.l(300, 0, (e0) null, 6, (Object) null), f.l)), TuplesKt.to(cVar3, androidx.compose.animation.f.H(a0.l.l(300, 0, (e0) null, 6, (Object) null), g.l)), TuplesKt.to(cVar4, androidx.compose.animation.f.H(a0.l.l(300, 0, (e0) null, 6, (Object) null), h.l)), TuplesKt.to(cVar5, androidx.compose.animation.f.q(a0.l.l(300, 0, (e0) null, 6, (Object) null), 0.0f, 2, (Object) null))});
        gestureAnimationMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(vd.g.d.SWIPE_UP, androidx.compose.animation.f.H(a0.l.l(300, 0, (e0) null, 6, (Object) null), i.l)), TuplesKt.to(vd.g.d.SWIPE_DOWN, androidx.compose.animation.f.H(a0.l.l(300, 0, (e0) null, 6, (Object) null), j.l)), TuplesKt.to(vd.g.d.SWIPE_LEFT, androidx.compose.animation.f.F(a0.l.l(300, 0, (e0) null, 6, (Object) null), k.l)), TuplesKt.to(vd.g.d.SWIPE_RIGHT, androidx.compose.animation.f.F(a0.l.l(300, 0, (e0) null, 6, (Object) null), l.l)), TuplesKt.to(vd.g.d.TAP_BACKGROUND, androidx.compose.animation.f.q(a0.l.l(300, 0, (e0) null, 6, (Object) null), 0.0f, 2, (Object) null))});
    }

    private b() {
    }

    @NotNull
    public final androidx.compose.animation.h a(@NotNull vd.g.c animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        androidx.compose.animation.h hVar = enterAnimationMap.get(animation);
        return hVar == null ? androidx.compose.animation.h.a.a() : hVar;
    }

    @NotNull
    public final androidx.compose.animation.j b(@NotNull vd.g.c animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        androidx.compose.animation.j jVar = exitAnimationMap.get(animation);
        return jVar == null ? androidx.compose.animation.j.a.a() : jVar;
    }

    @NotNull
    public final androidx.compose.animation.j c(@NotNull vd.g.d gesture) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        androidx.compose.animation.j jVar = gestureAnimationMap.get(gesture);
        return jVar == null ? androidx.compose.animation.j.a.a() : jVar;
    }
}
