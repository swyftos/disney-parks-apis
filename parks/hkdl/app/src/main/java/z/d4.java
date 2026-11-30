package z;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"4\u0010\r\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\"\u0015\u0010\u0012\u001a\u00020\u000f*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0015\u0010\u0012\u001a\u00020\u0014*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u0012\u001a\u00020\u0018*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0019\"\u0015\u0010\u0012\u001a\u00020\u001b*\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u001c\"\u0015\u0010\u0012\u001a\u00020\u001e*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0015\u0010\u0012\u001a\u00020\"*\u00020!8F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0015\u0010\u0012\u001a\u00020\u0000*\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Le2/g;", "a", "Le2/g;", "RectVisibilityThreshold", "", "Lz/v2;", "", "b", "Ljava/util/Map;", "h", "()Ljava/util/Map;", "getVisibilityThresholdMap$annotations", "()V", "VisibilityThresholdMap", "Lu3/n$a;", "Lu3/n;", "e", "(Lu3/n$a;)J", "VisibilityThreshold", "Le2/e$a;", "Le2/e;", "c", "(Le2/e$a;)J", "Lkotlin/Int$Companion;", "", "(Lkotlin/jvm/internal/IntCompanionObject;)I", "Lu3/h$a;", "Lu3/h;", "(Lu3/h$a;)F", "Le2/k$a;", "Le2/k;", "d", "(Le2/k$a;)J", "Lu3/r$a;", "Lu3/r;", "f", "(Lu3/r$a;)J", "Le2/g$a;", "g", "(Le2/g$a;)Le2/g;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisibilityThresholds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisibilityThresholds.kt\nandroidx/compose/animation/core/VisibilityThresholdsKt\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,115:1\n32#2:116\n80#3:117\n53#3,3:119\n53#3,3:124\n53#3,3:128\n80#3:132\n30#4:118\n123#5:122\n188#5:123\n33#6:127\n30#7:131\n*S KotlinDebug\n*F\n+ 1 VisibilityThresholds.kt\nandroidx/compose/animation/core/VisibilityThresholdsKt\n*L\n40#1:116\n40#1:117\n48#1:119,3\n72#1:124,3\n80#1:128,3\n88#1:132\n48#1:118\n64#1:122\n72#1:123\n80#1:127\n88#1:131\n*E\n"})
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e2.g f24122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<v2<?, ?>, Float> f24123b;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        f24122a = new e2.g(0.5f, 0.5f, 0.5f, 0.5f);
        v2<Integer, o> v2VarP = p3.P(IntCompanionObject.INSTANCE);
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pair = TuplesKt.to(v2VarP, fValueOf2);
        Pair pair2 = TuplesKt.to(p3.T(u3.r.INSTANCE), fValueOf2);
        Pair pair3 = TuplesKt.to(p3.S(u3.n.INSTANCE), fValueOf2);
        Pair pair4 = TuplesKt.to(p3.O(FloatCompanionObject.INSTANCE), Float.valueOf(0.01f));
        Pair pair5 = TuplesKt.to(p3.M(e2.g.INSTANCE), fValueOf);
        Pair pair6 = TuplesKt.to(p3.N(e2.k.INSTANCE), fValueOf);
        Pair pair7 = TuplesKt.to(p3.L(e2.e.INSTANCE), fValueOf);
        v2<u3.h, o> v2VarQ = p3.Q(u3.h.INSTANCE);
        Float fValueOf3 = Float.valueOf(0.1f);
        f24123b = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(v2VarQ, fValueOf3), TuplesKt.to(p3.R(u3.j.INSTANCE), fValueOf3)});
    }

    public static final float a(u3.h.Companion companion) {
        return u3.h.h(0.1f);
    }

    public static final int b(IntCompanionObject intCompanionObject) {
        return 1;
    }

    public static final long c(e2.e.Companion companion) {
        return e2.e.e((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
    }

    public static final long d(e2.k.Companion companion) {
        return e2.k.d((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
    }

    public static final long e(u3.n.Companion companion) {
        long j6 = 1;
        return u3.n.d((j6 & 4294967295L) | (j6 << 32));
    }

    public static final long f(u3.r.Companion companion) {
        long j6 = 1;
        return u3.r.c((j6 & 4294967295L) | (j6 << 32));
    }

    public static final e2.g g(e2.g.Companion companion) {
        return f24122a;
    }

    public static final Map<v2<?, ?>, Float> h() {
        return f24123b;
    }
}
