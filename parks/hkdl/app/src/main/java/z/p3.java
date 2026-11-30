package z;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\b\" \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\" \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\f\" \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f\" \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\f\" \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\f\" \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\f\" \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\f\" \u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\f\" \u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\f\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0006*\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0006*\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u0006*\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u0006*\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0006*\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u0006*\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u0006*\u00020;8F¢\u0006\u0006\u001a\u0004\b<\u0010=\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u0006*\u00020>8F¢\u0006\u0006\u001a\u0004\b?\u0010@\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150\u0006*\u00020A8F¢\u0006\u0006\u001a\u0004\b\u0000\u0010B¨\u0006C"}, d2 = {"T", "Lz/s;", "V", "Lkotlin/Function1;", "convertToVector", "convertFromVector", "Lz/v2;", "K", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lz/v2;", "", "Lz/o;", "a", "Lz/v2;", "FloatToVector", "", "b", "IntToVector", "Lu3/h;", "c", "DpToVector", "Lu3/j;", "Lz/p;", "d", "DpOffsetToVector", "Le2/k;", "e", "SizeToVector", "Le2/e;", "f", "OffsetToVector", "Lu3/n;", "g", "IntOffsetToVector", "Lu3/r;", "h", "IntSizeToVector", "Le2/g;", "Lz/r;", "i", "RectToVector", "Lkotlin/Float$Companion;", "O", "(Lkotlin/jvm/internal/FloatCompanionObject;)Lz/v2;", "VectorConverter", "Lkotlin/Int$Companion;", "P", "(Lkotlin/jvm/internal/IntCompanionObject;)Lz/v2;", "Le2/g$a;", "M", "(Le2/g$a;)Lz/v2;", "Lu3/h$a;", "Q", "(Lu3/h$a;)Lz/v2;", "Lu3/j$a;", "R", "(Lu3/j$a;)Lz/v2;", "Le2/k$a;", "N", "(Le2/k$a;)Lz/v2;", "Le2/e$a;", "L", "(Le2/e$a;)Lz/v2;", "Lu3/n$a;", "S", "(Lu3/n$a;)Lz/v2;", "Lu3/r$a;", "(Lu3/r$a;)Lz/v2;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,175:1\n123#2:176\n188#2:177\n53#3,3:178\n60#3:182\n70#3:185\n53#3,3:187\n60#3:191\n70#3:194\n53#3,3:196\n80#3:201\n85#3:203\n90#3:205\n80#3:211\n57#4:181\n61#4:184\n22#5:183\n22#5:192\n26#5:199\n26#5:206\n26#5:208\n33#6:186\n65#7:190\n69#7:193\n30#8:195\n32#9:200\n54#10:202\n59#10:204\n105#11:207\n105#11:209\n30#12:210\n*S KotlinDebug\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n129#1:176\n129#1:177\n129#1:178,3\n135#1:182\n135#1:185\n136#1:187,3\n142#1:191\n142#1:194\n143#1:196,3\n150#1:201\n160#1:203\n160#1:205\n162#1:211\n135#1:181\n135#1:184\n135#1:183\n142#1:192\n150#1:199\n163#1:206\n164#1:208\n136#1:186\n142#1:190\n142#1:193\n143#1:195\n150#1:200\n160#1:202\n160#1:204\n163#1:207\n164#1:209\n162#1:210\n*E\n"})
public final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v2<Float, o> f24331a = K(new Function1() { // from class: z.x2
        public final Object invoke(Object obj) {
            return p3.w(((Float) obj).floatValue());
        }
    }, new Function1() { // from class: z.o3
        public final Object invoke(Object obj) {
            return Float.valueOf(p3.x((o) obj));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v2<Integer, o> f24332b = K(new Function1() { // from class: z.y2
        public final Object invoke(Object obj) {
            return p3.C(((Integer) obj).intValue());
        }
    }, new Function1() { // from class: z.z2
        public final Object invoke(Object obj) {
            return Integer.valueOf(p3.D((o) obj));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final v2<u3.h, o> f24333c = K(new Function1() { // from class: z.a3
        public final Object invoke(Object obj) {
            return p3.u((u3.h) obj);
        }
    }, new Function1() { // from class: z.b3
        public final Object invoke(Object obj) {
            return p3.v((o) obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v2<u3.j, p> f24334d = K(new Function1() { // from class: z.c3
        public final Object invoke(Object obj) {
            return p3.s((u3.j) obj);
        }
    }, new Function1() { // from class: z.d3
        public final Object invoke(Object obj) {
            return p3.t((p) obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final v2<e2.k, p> f24335e = K(new Function1() { // from class: z.e3
        public final Object invoke(Object obj) {
            return p3.I((e2.k) obj);
        }
    }, new Function1() { // from class: z.f3
        public final Object invoke(Object obj) {
            return p3.J((p) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final v2<e2.e, p> f24336f = K(new Function1() { // from class: z.g3
        public final Object invoke(Object obj) {
            return p3.E((e2.e) obj);
        }
    }, new Function1() { // from class: z.h3
        public final Object invoke(Object obj) {
            return p3.F((p) obj);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final v2<u3.n, p> f24337g = K(new Function1() { // from class: z.i3
        public final Object invoke(Object obj) {
            return p3.y((u3.n) obj);
        }
    }, new Function1() { // from class: z.j3
        public final Object invoke(Object obj) {
            return p3.z((p) obj);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final v2<u3.r, p> f24338h = K(new Function1() { // from class: z.k3
        public final Object invoke(Object obj) {
            return p3.A((u3.r) obj);
        }
    }, new Function1() { // from class: z.l3
        public final Object invoke(Object obj) {
            return p3.B((p) obj);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final v2<e2.g, r> f24339i = K(new Function1() { // from class: z.m3
        public final Object invoke(Object obj) {
            return p3.G((e2.g) obj);
        }
    }, new Function1() { // from class: z.n3
        public final Object invoke(Object obj) {
            return p3.H((r) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final p A(u3.r rVar) {
        return new p((int) (rVar.getPackedValue() >> 32), (int) (rVar.getPackedValue() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.r B(p pVar) {
        int iRound = Math.round(pVar.getV1());
        if (iRound < 0) {
            iRound = 0;
        }
        int iRound2 = Math.round(pVar.getV2());
        return u3.r.b(u3.r.c((((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L) | (((long) iRound) << 32)));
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
    public static final p E(e2.e eVar) {
        return new p(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e2.e F(p pVar) {
        float v6 = pVar.getV1();
        float v7 = pVar.getV2();
        return e2.e.d(e2.e.e((((long) Float.floatToRawIntBits(v6)) << 32) | (((long) Float.floatToRawIntBits(v7)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r G(e2.g gVar) {
        return new r(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e2.g H(r rVar) {
        return new e2.g(rVar.getV1(), rVar.getV2(), rVar.getV3(), rVar.getV4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p I(e2.k kVar) {
        return new p(Float.intBitsToFloat((int) (kVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (kVar.getPackedValue() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e2.k J(p pVar) {
        float v6 = pVar.getV1();
        float v7 = pVar.getV2();
        return e2.k.c(e2.k.d((((long) Float.floatToRawIntBits(v6)) << 32) | (((long) Float.floatToRawIntBits(v7)) & 4294967295L)));
    }

    public static final <T, V extends s> v2<T, V> K(Function1<? super T, ? extends V> function1, Function1<? super V, ? extends T> function2) {
        return new w2(function1, function2);
    }

    public static final v2<e2.e, p> L(e2.e.Companion companion) {
        return f24336f;
    }

    public static final v2<e2.g, r> M(e2.g.Companion companion) {
        return f24339i;
    }

    public static final v2<e2.k, p> N(e2.k.Companion companion) {
        return f24335e;
    }

    public static final v2<Float, o> O(FloatCompanionObject floatCompanionObject) {
        return f24331a;
    }

    public static final v2<Integer, o> P(IntCompanionObject intCompanionObject) {
        return f24332b;
    }

    public static final v2<u3.h, o> Q(u3.h.Companion companion) {
        return f24333c;
    }

    public static final v2<u3.j, p> R(u3.j.Companion companion) {
        return f24334d;
    }

    public static final v2<u3.n, p> S(u3.n.Companion companion) {
        return f24337g;
    }

    public static final v2<u3.r, p> T(u3.r.Companion companion) {
        return f24338h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p s(u3.j jVar) {
        return new p(u3.j.e(jVar.getPackedValue()), u3.j.f(jVar.getPackedValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.j t(p pVar) {
        float fH = u3.h.h(pVar.getV1());
        float fH2 = u3.h.h(pVar.getV2());
        return u3.j.a(u3.j.b((((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(fH2)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o u(u3.h hVar) {
        return new o(hVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.h v(o oVar) {
        return u3.h.e(u3.h.h(oVar.getValue()));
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
    public static final p y(u3.n nVar) {
        return new p(u3.n.i(nVar.getPackedValue()), u3.n.j(nVar.getPackedValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.n z(p pVar) {
        return u3.n.c(u3.n.d((((long) Math.round(pVar.getV1())) << 32) | (((long) Math.round(pVar.getV2())) & 4294967295L)));
    }
}
