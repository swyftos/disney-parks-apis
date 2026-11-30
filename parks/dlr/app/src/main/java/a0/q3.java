package a0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\b\" \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\" \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\f\" \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f\" \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\f\" \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\f\" \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\f\" \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\f\" \u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\f\" \u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\f\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0006*\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0006*\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u0006*\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u0006*\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0006*\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u0006*\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u0006*\u00020;8F¢\u0006\u0006\u001a\u0004\b<\u0010=\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u0006*\u00020>8F¢\u0006\u0006\u001a\u0004\b?\u0010@\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150\u0006*\u00020A8F¢\u0006\u0006\u001a\u0004\b\u0000\u0010B¨\u0006C"}, d2 = {"T", "La0/s;", "V", "Lkotlin/Function1;", "convertToVector", "convertFromVector", "La0/w2;", "K", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)La0/w2;", "", "La0/o;", "a", "La0/w2;", "FloatToVector", "", "b", "IntToVector", "Lx3/h;", "c", "DpToVector", "Lx3/j;", "La0/p;", "d", "DpOffsetToVector", "Lh2/k;", "e", "SizeToVector", "Lh2/e;", "f", "OffsetToVector", "Lx3/n;", "g", "IntOffsetToVector", "Lx3/r;", "h", "IntSizeToVector", "Lh2/g;", "La0/r;", "i", "RectToVector", "Lkotlin/Float$Companion;", "O", "(Lkotlin/jvm/internal/FloatCompanionObject;)La0/w2;", "VectorConverter", "Lkotlin/Int$Companion;", "P", "(Lkotlin/jvm/internal/IntCompanionObject;)La0/w2;", "Lh2/g$a;", "M", "(Lh2/g$a;)La0/w2;", "Lx3/h$a;", "Q", "(Lx3/h$a;)La0/w2;", "Lx3/j$a;", "R", "(Lx3/j$a;)La0/w2;", "Lh2/k$a;", "N", "(Lh2/k$a;)La0/w2;", "Lh2/e$a;", "L", "(Lh2/e$a;)La0/w2;", "Lx3/n$a;", "S", "(Lx3/n$a;)La0/w2;", "Lx3/r$a;", "(Lx3/r$a;)La0/w2;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,175:1\n123#2:176\n188#2:177\n53#3,3:178\n60#3:182\n70#3:185\n53#3,3:187\n60#3:191\n70#3:194\n53#3,3:196\n80#3:201\n85#3:203\n90#3:205\n80#3:211\n57#4:181\n61#4:184\n22#5:183\n22#5:192\n26#5:199\n26#5:206\n26#5:208\n33#6:186\n65#7:190\n69#7:193\n30#8:195\n32#9:200\n54#10:202\n59#10:204\n105#11:207\n105#11:209\n30#12:210\n*S KotlinDebug\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n129#1:176\n129#1:177\n129#1:178,3\n135#1:182\n135#1:185\n136#1:187,3\n142#1:191\n142#1:194\n143#1:196,3\n150#1:201\n160#1:203\n160#1:205\n162#1:211\n135#1:181\n135#1:184\n135#1:183\n142#1:192\n150#1:199\n163#1:206\n164#1:208\n136#1:186\n142#1:190\n142#1:193\n143#1:195\n150#1:200\n160#1:202\n160#1:204\n163#1:207\n164#1:209\n162#1:210\n*E\n"})
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<Float, o> f342a = K(new Function1() { // from class: a0.y2
        public final Object invoke(Object obj) {
            return q3.w(((Float) obj).floatValue());
        }
    }, new Function1() { // from class: a0.p3
        public final Object invoke(Object obj) {
            return Float.valueOf(q3.x((o) obj));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final w2<Integer, o> f343b = K(new Function1() { // from class: a0.z2
        public final Object invoke(Object obj) {
            return q3.C(((Integer) obj).intValue());
        }
    }, new Function1() { // from class: a0.a3
        public final Object invoke(Object obj) {
            return Integer.valueOf(q3.D((o) obj));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final w2<x3.h, o> f344c = K(new Function1() { // from class: a0.b3
        public final Object invoke(Object obj) {
            return q3.u((x3.h) obj);
        }
    }, new Function1() { // from class: a0.c3
        public final Object invoke(Object obj) {
            return q3.v((o) obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final w2<x3.j, p> f345d = K(new Function1() { // from class: a0.d3
        public final Object invoke(Object obj) {
            return q3.s((x3.j) obj);
        }
    }, new Function1() { // from class: a0.e3
        public final Object invoke(Object obj) {
            return q3.t((p) obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final w2<h2.k, p> f346e = K(new Function1() { // from class: a0.f3
        public final Object invoke(Object obj) {
            return q3.I((h2.k) obj);
        }
    }, new Function1() { // from class: a0.g3
        public final Object invoke(Object obj) {
            return q3.J((p) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final w2<h2.e, p> f347f = K(new Function1() { // from class: a0.h3
        public final Object invoke(Object obj) {
            return q3.E((h2.e) obj);
        }
    }, new Function1() { // from class: a0.i3
        public final Object invoke(Object obj) {
            return q3.F((p) obj);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final w2<x3.n, p> f348g = K(new Function1() { // from class: a0.j3
        public final Object invoke(Object obj) {
            return q3.y((x3.n) obj);
        }
    }, new Function1() { // from class: a0.k3
        public final Object invoke(Object obj) {
            return q3.z((p) obj);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final w2<x3.r, p> f349h = K(new Function1() { // from class: a0.l3
        public final Object invoke(Object obj) {
            return q3.A((x3.r) obj);
        }
    }, new Function1() { // from class: a0.m3
        public final Object invoke(Object obj) {
            return q3.B((p) obj);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final w2<h2.g, r> f350i = K(new Function1() { // from class: a0.n3
        public final Object invoke(Object obj) {
            return q3.G((h2.g) obj);
        }
    }, new Function1() { // from class: a0.o3
        public final Object invoke(Object obj) {
            return q3.H((r) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final p A(x3.r rVar) {
        return new p((int) (rVar.getPackedValue() >> 32), (int) (rVar.getPackedValue() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.r B(p pVar) {
        int iRound = Math.round(pVar.getV1());
        if (iRound < 0) {
            iRound = 0;
        }
        int iRound2 = Math.round(pVar.getV2());
        return x3.r.b(x3.r.c((((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L) | (((long) iRound) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o C(int i6) {
        return new o(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(o oVar) {
        return (int) oVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p E(h2.e eVar) {
        return new p(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.e F(p pVar) {
        float v5 = pVar.getV1();
        float v6 = pVar.getV2();
        return h2.e.d(h2.e.e((((long) Float.floatToRawIntBits(v5)) << 32) | (((long) Float.floatToRawIntBits(v6)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r G(h2.g gVar) {
        return new r(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.g H(r rVar) {
        return new h2.g(rVar.getV1(), rVar.getV2(), rVar.getV3(), rVar.getV4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p I(h2.k kVar) {
        return new p(Float.intBitsToFloat((int) (kVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (kVar.getPackedValue() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.k J(p pVar) {
        float v5 = pVar.getV1();
        float v6 = pVar.getV2();
        return h2.k.c(h2.k.d((((long) Float.floatToRawIntBits(v5)) << 32) | (((long) Float.floatToRawIntBits(v6)) & 4294967295L)));
    }

    @NotNull
    public static final <T, V extends s> w2<T, V> K(@NotNull Function1<? super T, ? extends V> function1, @NotNull Function1<? super V, ? extends T> function2) {
        return new x2(function1, function2);
    }

    @NotNull
    public static final w2<h2.e, p> L(@NotNull h2.e.Companion companion) {
        return f347f;
    }

    @NotNull
    public static final w2<h2.g, r> M(@NotNull h2.g.Companion companion) {
        return f350i;
    }

    @NotNull
    public static final w2<h2.k, p> N(@NotNull h2.k.Companion companion) {
        return f346e;
    }

    @NotNull
    public static final w2<Float, o> O(@NotNull FloatCompanionObject floatCompanionObject) {
        return f342a;
    }

    @NotNull
    public static final w2<Integer, o> P(@NotNull IntCompanionObject intCompanionObject) {
        return f343b;
    }

    @NotNull
    public static final w2<x3.h, o> Q(@NotNull x3.h.Companion companion) {
        return f344c;
    }

    @NotNull
    public static final w2<x3.j, p> R(@NotNull x3.j.Companion companion) {
        return f345d;
    }

    @NotNull
    public static final w2<x3.n, p> S(@NotNull x3.n.Companion companion) {
        return f348g;
    }

    @NotNull
    public static final w2<x3.r, p> T(@NotNull x3.r.Companion companion) {
        return f349h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p s(x3.j jVar) {
        return new p(x3.j.e(jVar.getPackedValue()), x3.j.f(jVar.getPackedValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.j t(p pVar) {
        float fH = x3.h.h(pVar.getV1());
        float fH2 = x3.h.h(pVar.getV2());
        return x3.j.a(x3.j.b((((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(fH2)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o u(x3.h hVar) {
        return new o(hVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.h v(o oVar) {
        return x3.h.e(x3.h.h(oVar.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o w(float f6) {
        return new o(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float x(o oVar) {
        return oVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p y(x3.n nVar) {
        return new p(x3.n.i(nVar.getPackedValue()), x3.n.j(nVar.getPackedValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.n z(p pVar) {
        return x3.n.c(x3.n.d((((long) Math.round(pVar.getV1())) << 32) | (((long) Math.round(pVar.getV2())) & 4294967295L)));
    }
}
