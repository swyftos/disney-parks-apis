package vp;

import a0.k;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.platform.g1;
import c1.b8;
import c1.c6;
import c1.h8;
import c1.o3;
import d0.j1;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.n;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a9\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00000\u0005j\u0002`\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\n\u001a\u00020\t*\f\u0012\u0004\u0012\u00020\u00000\u0005j\u0002`\u0006H\u0087@¢\u0006\u0004\b\n\u0010\u000b\u001aY\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u00000\u0005j\u0002`\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u001b\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0010\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u00000\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001c*\u0016\u0010\u001d\"\b\u0012\u0004\u0012\u00020\u00000\u00052\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u001e"}, d2 = {"Lvp/j;", "initialValue", "Lkotlin/Function1;", StringUtils.EMPTY, "confirmStateChange", "Lc1/h8;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/swipe/SwipeState;", "j", "(Lvp/j;Lkotlin/jvm/functions/Function1;Ln1/m;II)Lc1/h8;", StringUtils.EMPTY, "i", "(Lc1/h8;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx3/h;", "swipeThresholdDp", StringUtils.EMPTY, "Lvp/i;", "swipeDirections", "swipeState", "Lkotlin/Function0;", "backgroundItem", "frontItem", "f", "(FLjava/util/Set;Lc1/h8;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/e;", StringUtils.EMPTY, "revealThresholdDpPx", "state", "l", "(Landroidx/compose/ui/e;FLjava/util/Set;Lc1/h8;)Landroidx/compose/ui/e;", "SwipeState", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnBSwipeToReveal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnBSwipeToReveal.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/swipe/FnBSwipeToRevealKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,137:1\n1282#2,6:138\n1282#2,6:261\n1282#2,6:314\n70#3:144\n66#3,10:145\n70#3:183\n67#3,9:184\n77#3:260\n70#3:267\n67#3,9:268\n77#3:307\n77#3:311\n80#4,6:155\n87#4,3:170\n90#4,2:179\n80#4,6:193\n87#4,3:208\n90#4,2:217\n80#4,6:226\n87#4,3:241\n90#4,2:250\n94#4:255\n94#4:259\n80#4,6:277\n87#4,3:292\n90#4,2:301\n94#4:306\n94#4:310\n391#5,9:161\n400#5:181\n391#5,9:199\n400#5:219\n391#5,9:232\n400#5,3:252\n401#5,2:257\n391#5,9:283\n400#5,3:303\n401#5,2:308\n4360#6,6:173\n4360#6,6:211\n4360#6,6:244\n4360#6,6:295\n75#7:182\n75#7:320\n99#8,6:220\n106#8:256\n32#9:312\n80#10:313\n*S KotlinDebug\n*F\n+ 1 FnBSwipeToReveal.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/swipe/FnBSwipeToRevealKt\n*L\n44#1:138,6\n97#1:261,6\n118#1:314,6\n79#1:144\n79#1:145,10\n83#1:183\n83#1:184,9\n83#1:260\n94#1:267\n94#1:268,9\n94#1:307\n79#1:311\n79#1:155,6\n79#1:170,3\n79#1:179,2\n83#1:193,6\n83#1:208,3\n83#1:217,2\n86#1:226,6\n86#1:241,3\n86#1:250,2\n86#1:255\n83#1:259\n94#1:277,6\n94#1:292,3\n94#1:301,2\n94#1:306\n79#1:310\n79#1:161,9\n79#1:181\n83#1:199,9\n83#1:219\n86#1:232,9\n86#1:252,3\n83#1:257,2\n94#1:283,9\n94#1:303,3\n79#1:308,2\n79#1:173,6\n83#1:211,6\n86#1:244,6\n94#1:295,6\n80#1:182\n133#1:320\n86#1:220,6\n86#1:256\n98#1:312\n98#1:313\n*E\n"})
public final class h {
    /* JADX WARN: Code duplicated, block: B:102:0x021a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0226  */
    /* JADX WARN: Code duplicated, block: B:106:0x022a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0249  */
    /* JADX WARN: Code duplicated, block: B:111:0x0257  */
    /* JADX WARN: Code duplicated, block: B:114:0x0287  */
    /* JADX WARN: Code duplicated, block: B:116:0x028d  */
    /* JADX WARN: Code duplicated, block: B:122:0x029a  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02db  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:134:0x030a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0318  */
    /* JADX WARN: Code duplicated, block: B:139:0x0344  */
    /* JADX WARN: Code duplicated, block: B:141:0x0349  */
    /* JADX WARN: Code duplicated, block: B:144:0x0354  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x010d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0119  */
    /* JADX WARN: Code duplicated, block: B:82:0x011d  */
    /* JADX WARN: Code duplicated, block: B:85:0x013c  */
    /* JADX WARN: Code duplicated, block: B:87:0x014a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0196  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d3  */
    public static final void f(final float f, @Nullable Set<? extends i> set, @Nullable h8<j> h8Var, @Nullable Function2<? super m, ? super Integer, Unit> function2, @NotNull final Function2<? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Set<? extends i> set2;
        final h8<j> h8VarJ;
        int i4;
        Function2<? super m, ? super Integer, Unit> function2B;
        int i5;
        boolean z;
        Set<? extends i> of;
        final h8<j> h8Var2;
        w3 w3VarC;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B2;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B3;
        int iHashCode3;
        Function0 function0A3;
        m mVarA3;
        Function2 function2B4;
        boolean z2;
        Object objN;
        int iHashCode4;
        Function0 function0A4;
        m mVarA4;
        Function2 function2B5;
        int i6;
        Intrinsics.checkNotNullParameter(function3, "frontItem");
        m mVarA5 = mVar.A(-326216436);
        if ((i & 6) == 0) {
            i3 = (mVarA5.u(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                set2 = set;
                i3 |= mVarA5.P(set2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    h8VarJ = h8Var;
                    int i8 = mVarA5.changed(h8VarJ) ? 256 : 128;
                    i3 |= i8;
                } else {
                    h8VarJ = h8Var;
                }
                i3 |= i8;
            } else {
                h8VarJ = h8Var;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function2B = function2;
                    if (mVarA5.P(function2B)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (mVarA5.P(function3)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA5.e(z, i3 & 1)) {
                    mVarA5.Q();
                    if ((i & 1) != 0 || mVarA5.p()) {
                        if (i7 != 0) {
                            of = SetsKt.setOf(new i[]{i.StartToEnd, i.EndToStart});
                        } else {
                            of = set2;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                            h8VarJ = j(null, null, mVarA5, 0, 3);
                        }
                        if (i4 != 0) {
                            function2B = b.INSTANCE.b();
                        }
                    } else {
                        mVarA5.n();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        of = set2;
                    }
                    mVarA5.H();
                    if (w.P()) {
                        w.Y(-326216436, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.swipe.FnBSwipeToReveal (FnBSwipeToReveal.kt:77)");
                    }
                    androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                    b2.e.a aVar2 = b2.e.a;
                    d0 d0VarI = q.i(aVar2.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
                    i0 i0VarF = mVarA5.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA5, aVar);
                    z2.g.a aVar3 = z2.g.k0;
                    function0A = aVar3.a();
                    if (mVarA5.B() == null) {
                        n1.h.d();
                    }
                    mVarA5.k();
                    if (mVarA5.z()) {
                        mVarA5.T(function0A);
                    } else {
                        mVarA5.g();
                    }
                    mVarA = z4.a(mVarA5);
                    z4.b(mVarA, d0VarI, aVar3.e());
                    z4.b(mVarA, i0VarF, aVar3.g());
                    function2B2 = aVar3.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B2);
                    }
                    z4.b(mVarA, eVarE, aVar3.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    float fT1 = ((x3.d) mVarA5.l(g1.f())).T1(f);
                    androidx.compose.ui.e eVarI = wVar.i(aVar);
                    d0 d0VarI2 = q.i(aVar2.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA5, 0));
                    i0 i0VarF2 = mVarA5.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA5, eVarI);
                    function0A2 = aVar3.a();
                    if (mVarA5.B() == null) {
                        n1.h.d();
                    }
                    mVarA5.k();
                    if (mVarA5.z()) {
                        mVarA5.T(function0A2);
                    } else {
                        mVarA5.g();
                    }
                    mVarA2 = z4.a(mVarA5);
                    z4.b(mVarA2, d0VarI2, aVar3.e());
                    z4.b(mVarA2, i0VarF2, aVar3.g());
                    function2B3 = aVar3.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B3);
                    }
                    z4.b(mVarA2, eVarE2, aVar3.f());
                    androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
                    d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.f(), aVar2.i(), mVarA5, 54);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA5, 0));
                    i0 i0VarF3 = mVarA5.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA5, eVarF);
                    function0A3 = aVar3.a();
                    if (mVarA5.B() == null) {
                        n1.h.d();
                    }
                    mVarA5.k();
                    if (mVarA5.z()) {
                        mVarA5.T(function0A3);
                    } else {
                        mVarA5.g();
                    }
                    mVarA3 = z4.a(mVarA5);
                    z4.b(mVarA3, d0VarB, aVar3.e());
                    z4.b(mVarA3, i0VarF3, aVar3.g());
                    function2B4 = aVar3.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B4);
                    }
                    z4.b(mVarA3, eVarE3, aVar3.f());
                    g3 g3Var = g3.a;
                    function2B.invoke(mVarA5, Integer.valueOf((i3 >> 9) & 14));
                    mVarA5.i();
                    mVarA5.i();
                    z2 = (((i3 & 896) ^ 384) <= 256 && mVarA5.changed(h8VarJ)) || (i3 & 384) == 256;
                    objN = mVarA5.N();
                    if (z2 || objN == m.a.a()) {
                        objN = new Function1() { // from class: vp.d
                            public final Object invoke(Object obj) {
                                return h.g(h8VarJ, (x3.d) obj);
                            }
                        };
                        mVarA5.G(objN);
                    }
                    androidx.compose.ui.e eVarThen = aVar.then(l(f2.c(aVar, (Function1) objN), fT1, of, h8VarJ));
                    d0 d0VarI3 = q.i(aVar2.o(), false);
                    iHashCode4 = Long.hashCode(n1.h.b(mVarA5, 0));
                    i0 i0VarF4 = mVarA5.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA5, eVarThen);
                    function0A4 = aVar3.a();
                    if (mVarA5.B() == null) {
                        n1.h.d();
                    }
                    mVarA5.k();
                    if (mVarA5.z()) {
                        mVarA5.T(function0A4);
                    } else {
                        mVarA5.g();
                    }
                    mVarA4 = z4.a(mVarA5);
                    z4.b(mVarA4, d0VarI3, aVar3.e());
                    z4.b(mVarA4, i0VarF4, aVar3.g());
                    function2B5 = aVar3.b();
                    if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                        mVarA4.G(Integer.valueOf(iHashCode4));
                        mVarA4.c(Integer.valueOf(iHashCode4), function2B5);
                    }
                    z4.b(mVarA4, eVarE4, aVar3.f());
                    function3.invoke(mVarA5, Integer.valueOf((i3 >> 12) & 14));
                    mVarA5.i();
                    mVarA5.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA5.n();
                    of = set2;
                }
                h8Var2 = h8VarJ;
                w3VarC = mVarA5.C();
                if (w3VarC != null) {
                    final Set<? extends i> set3 = of;
                    final Function2<? super m, ? super Integer, Unit> function4 = function2B;
                    w3VarC.a(new Function2() { // from class: vp.e
                        public final Object invoke(Object obj, Object obj2) {
                            return h.h(f, set3, h8Var2, function4, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function2B = function2;
            if ((i & 24576) == 0) {
                if (mVarA5.P(function3)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA5.e(z, i3 & 1)) {
                mVarA5.Q();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        of = SetsKt.setOf(new i[]{i.StartToEnd, i.EndToStart});
                    } else {
                        of = set2;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        h8VarJ = j(null, null, mVarA5, 0, 3);
                    }
                    if (i4 != 0) {
                        function2B = b.INSTANCE.b();
                    }
                } else {
                    if (i7 != 0) {
                        of = SetsKt.setOf(new i[]{i.StartToEnd, i.EndToStart});
                    } else {
                        of = set2;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        h8VarJ = j(null, null, mVarA5, 0, 3);
                    }
                    if (i4 != 0) {
                        function2B = b.INSTANCE.b();
                    }
                }
                mVarA5.H();
                if (w.P()) {
                    w.Y(-326216436, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.swipe.FnBSwipeToReveal (FnBSwipeToReveal.kt:77)");
                }
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                b2.e.a aVar5 = b2.e.a;
                d0 d0VarI4 = q.i(aVar5.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF5 = mVarA5.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA5, aVar4);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A);
                } else {
                    mVarA5.g();
                }
                mVarA = z4.a(mVarA5);
                z4.b(mVarA, d0VarI4, aVar6.e());
                z4.b(mVarA, i0VarF5, aVar6.g());
                function2B2 = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                }
                z4.b(mVarA, eVarE5, aVar6.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                float fT2 = ((x3.d) mVarA5.l(g1.f())).T1(f);
                androidx.compose.ui.e eVarI2 = wVar2.i(aVar4);
                d0 d0VarI5 = q.i(aVar5.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF6 = mVarA5.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA5, eVarI2);
                function0A2 = aVar6.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A2);
                } else {
                    mVarA5.g();
                }
                mVarA2 = z4.a(mVarA5);
                z4.b(mVarA2, d0VarI5, aVar6.e());
                z4.b(mVarA2, i0VarF6, aVar6.g());
                function2B3 = aVar6.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B3);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B3);
                }
                z4.b(mVarA2, eVarE6, aVar6.f());
                androidx.compose.ui.e eVarF2 = i3.f(aVar4, 0.0f, 1, (Object) null);
                d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.f(), aVar5.i(), mVarA5, 54);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF7 = mVarA5.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA5, eVarF2);
                function0A3 = aVar6.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A3);
                } else {
                    mVarA5.g();
                }
                mVarA3 = z4.a(mVarA5);
                z4.b(mVarA3, d0VarB2, aVar6.e());
                z4.b(mVarA3, i0VarF7, aVar6.g());
                function2B4 = aVar6.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B4);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B4);
                }
                z4.b(mVarA3, eVarE7, aVar6.f());
                g3 g3Var2 = g3.a;
                function2B.invoke(mVarA5, Integer.valueOf((i3 >> 9) & 14));
                mVarA5.i();
                mVarA5.i();
                if (((i3 & 896) ^ 384) <= 256) {
                }
                objN = mVarA5.N();
                if (z2) {
                    objN = new Function1() { // from class: vp.d
                        public final Object invoke(Object obj) {
                            return h.g(h8VarJ, (x3.d) obj);
                        }
                    };
                    mVarA5.G(objN);
                } else {
                    objN = new Function1() { // from class: vp.d
                        public final Object invoke(Object obj) {
                            return h.g(h8VarJ, (x3.d) obj);
                        }
                    };
                    mVarA5.G(objN);
                }
                androidx.compose.ui.e eVarThen2 = aVar4.then(l(f2.c(aVar4, (Function1) objN), fT2, of, h8VarJ));
                d0 d0VarI6 = q.i(aVar5.o(), false);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF8 = mVarA5.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA5, eVarThen2);
                function0A4 = aVar6.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A4);
                } else {
                    mVarA5.g();
                }
                mVarA4 = z4.a(mVarA5);
                z4.b(mVarA4, d0VarI6, aVar6.e());
                z4.b(mVarA4, i0VarF8, aVar6.g());
                function2B5 = aVar6.b();
                if (mVarA4.z()) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B5);
                } else {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B5);
                }
                z4.b(mVarA4, eVarE8, aVar6.f());
                function3.invoke(mVarA5, Integer.valueOf((i3 >> 12) & 14));
                mVarA5.i();
                mVarA5.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA5.n();
                of = set2;
            }
            h8Var2 = h8VarJ;
            w3VarC = mVarA5.C();
            if (w3VarC != null) {
                final Set set4 = of;
                final Function2 function5 = function2B;
                w3VarC.a(new Function2() { // from class: vp.e
                    public final Object invoke(Object obj, Object obj2) {
                        return h.h(f, set4, h8Var2, function5, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        set2 = set;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                h8VarJ = h8Var;
                if (mVarA5.changed(h8VarJ)) {
                }
                i3 |= i8;
            } else {
                h8VarJ = h8Var;
            }
            i3 |= i8;
        } else {
            h8VarJ = h8Var;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function2B = function2;
                if (mVarA5.P(function2B)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (mVarA5.P(function3)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA5.e(z, i3 & 1)) {
                mVarA5.Q();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        of = SetsKt.setOf(new i[]{i.StartToEnd, i.EndToStart});
                    } else {
                        of = set2;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        h8VarJ = j(null, null, mVarA5, 0, 3);
                    }
                    if (i4 != 0) {
                        function2B = b.INSTANCE.b();
                    }
                } else {
                    if (i7 != 0) {
                        of = SetsKt.setOf(new i[]{i.StartToEnd, i.EndToStart});
                    } else {
                        of = set2;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        h8VarJ = j(null, null, mVarA5, 0, 3);
                    }
                    if (i4 != 0) {
                        function2B = b.INSTANCE.b();
                    }
                }
                mVarA5.H();
                if (w.P()) {
                    w.Y(-326216436, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.swipe.FnBSwipeToReveal (FnBSwipeToReveal.kt:77)");
                }
                androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                b2.e.a aVar8 = b2.e.a;
                d0 d0VarI7 = q.i(aVar8.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF9 = mVarA5.f();
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA5, aVar7);
                z2.g.a aVar9 = z2.g.k0;
                function0A = aVar9.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A);
                } else {
                    mVarA5.g();
                }
                mVarA = z4.a(mVarA5);
                z4.b(mVarA, d0VarI7, aVar9.e());
                z4.b(mVarA, i0VarF9, aVar9.g());
                function2B2 = aVar9.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                }
                z4.b(mVarA, eVarE9, aVar9.f());
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                float fT3 = ((x3.d) mVarA5.l(g1.f())).T1(f);
                androidx.compose.ui.e eVarI3 = wVar3.i(aVar7);
                d0 d0VarI8 = q.i(aVar8.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF10 = mVarA5.f();
                androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA5, eVarI3);
                function0A2 = aVar9.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A2);
                } else {
                    mVarA5.g();
                }
                mVarA2 = z4.a(mVarA5);
                z4.b(mVarA2, d0VarI8, aVar9.e());
                z4.b(mVarA2, i0VarF10, aVar9.g());
                function2B3 = aVar9.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B3);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B3);
                }
                z4.b(mVarA2, eVarE10, aVar9.f());
                androidx.compose.ui.e eVarF3 = i3.f(aVar7, 0.0f, 1, (Object) null);
                d0 d0VarB3 = c3.b(androidx.compose.foundation.layout.j.a.f(), aVar8.i(), mVarA5, 54);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF11 = mVarA5.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA5, eVarF3);
                function0A3 = aVar9.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A3);
                } else {
                    mVarA5.g();
                }
                mVarA3 = z4.a(mVarA5);
                z4.b(mVarA3, d0VarB3, aVar9.e());
                z4.b(mVarA3, i0VarF11, aVar9.g());
                function2B4 = aVar9.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B4);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B4);
                }
                z4.b(mVarA3, eVarE11, aVar9.f());
                g3 g3Var3 = g3.a;
                function2B.invoke(mVarA5, Integer.valueOf((i3 >> 9) & 14));
                mVarA5.i();
                mVarA5.i();
                if (((i3 & 896) ^ 384) <= 256) {
                }
                objN = mVarA5.N();
                if (z2) {
                    objN = new Function1() { // from class: vp.d
                        public final Object invoke(Object obj) {
                            return h.g(h8VarJ, (x3.d) obj);
                        }
                    };
                    mVarA5.G(objN);
                } else {
                    objN = new Function1() { // from class: vp.d
                        public final Object invoke(Object obj) {
                            return h.g(h8VarJ, (x3.d) obj);
                        }
                    };
                    mVarA5.G(objN);
                }
                androidx.compose.ui.e eVarThen3 = aVar7.then(l(f2.c(aVar7, (Function1) objN), fT3, of, h8VarJ));
                d0 d0VarI9 = q.i(aVar8.o(), false);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA5, 0));
                i0 i0VarF12 = mVarA5.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA5, eVarThen3);
                function0A4 = aVar9.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A4);
                } else {
                    mVarA5.g();
                }
                mVarA4 = z4.a(mVarA5);
                z4.b(mVarA4, d0VarI9, aVar9.e());
                z4.b(mVarA4, i0VarF12, aVar9.g());
                function2B5 = aVar9.b();
                if (mVarA4.z()) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B5);
                } else {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B5);
                }
                z4.b(mVarA4, eVarE12, aVar9.f());
                function3.invoke(mVarA5, Integer.valueOf((i3 >> 12) & 14));
                mVarA5.i();
                mVarA5.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA5.n();
                of = set2;
            }
            h8Var2 = h8VarJ;
            w3VarC = mVarA5.C();
            if (w3VarC != null) {
                final Set set5 = of;
                final Function2 function6 = function2B;
                w3VarC.a(new Function2() { // from class: vp.e
                    public final Object invoke(Object obj, Object obj2) {
                        return h.h(f, set5, h8Var2, function6, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function2B = function2;
        if ((i & 24576) == 0) {
            if (mVarA5.P(function3)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA5.e(z, i3 & 1)) {
            mVarA5.Q();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    of = SetsKt.setOf(new i[]{i.StartToEnd, i.EndToStart});
                } else {
                    of = set2;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    h8VarJ = j(null, null, mVarA5, 0, 3);
                }
                if (i4 != 0) {
                    function2B = b.INSTANCE.b();
                }
            } else {
                if (i7 != 0) {
                    of = SetsKt.setOf(new i[]{i.StartToEnd, i.EndToStart});
                } else {
                    of = set2;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    h8VarJ = j(null, null, mVarA5, 0, 3);
                }
                if (i4 != 0) {
                    function2B = b.INSTANCE.b();
                }
            }
            mVarA5.H();
            if (w.P()) {
                w.Y(-326216436, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.swipe.FnBSwipeToReveal (FnBSwipeToReveal.kt:77)");
            }
            androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
            b2.e.a aVar11 = b2.e.a;
            d0 d0VarI10 = q.i(aVar11.o(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF13 = mVarA5.f();
            androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA5, aVar10);
            z2.g.a aVar12 = z2.g.k0;
            function0A = aVar12.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A);
            } else {
                mVarA5.g();
            }
            mVarA = z4.a(mVarA5);
            z4.b(mVarA, d0VarI10, aVar12.e());
            z4.b(mVarA, i0VarF13, aVar12.g());
            function2B2 = aVar12.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B2);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B2);
            }
            z4.b(mVarA, eVarE13, aVar12.f());
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
            float fT4 = ((x3.d) mVarA5.l(g1.f())).T1(f);
            androidx.compose.ui.e eVarI4 = wVar4.i(aVar10);
            d0 d0VarI11 = q.i(aVar11.o(), false);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF14 = mVarA5.f();
            androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA5, eVarI4);
            function0A2 = aVar12.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A2);
            } else {
                mVarA5.g();
            }
            mVarA2 = z4.a(mVarA5);
            z4.b(mVarA2, d0VarI11, aVar12.e());
            z4.b(mVarA2, i0VarF14, aVar12.g());
            function2B3 = aVar12.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B3);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B3);
            }
            z4.b(mVarA2, eVarE14, aVar12.f());
            androidx.compose.ui.e eVarF4 = i3.f(aVar10, 0.0f, 1, (Object) null);
            d0 d0VarB4 = c3.b(androidx.compose.foundation.layout.j.a.f(), aVar11.i(), mVarA5, 54);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF15 = mVarA5.f();
            androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA5, eVarF4);
            function0A3 = aVar12.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A3);
            } else {
                mVarA5.g();
            }
            mVarA3 = z4.a(mVarA5);
            z4.b(mVarA3, d0VarB4, aVar12.e());
            z4.b(mVarA3, i0VarF15, aVar12.g());
            function2B4 = aVar12.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B4);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B4);
            }
            z4.b(mVarA3, eVarE15, aVar12.f());
            g3 g3Var4 = g3.a;
            function2B.invoke(mVarA5, Integer.valueOf((i3 >> 9) & 14));
            mVarA5.i();
            mVarA5.i();
            if (((i3 & 896) ^ 384) <= 256) {
            }
            objN = mVarA5.N();
            if (z2) {
                objN = new Function1() { // from class: vp.d
                    public final Object invoke(Object obj) {
                        return h.g(h8VarJ, (x3.d) obj);
                    }
                };
                mVarA5.G(objN);
            } else {
                objN = new Function1() { // from class: vp.d
                    public final Object invoke(Object obj) {
                        return h.g(h8VarJ, (x3.d) obj);
                    }
                };
                mVarA5.G(objN);
            }
            androidx.compose.ui.e eVarThen4 = aVar10.then(l(f2.c(aVar10, (Function1) objN), fT4, of, h8VarJ));
            d0 d0VarI12 = q.i(aVar11.o(), false);
            iHashCode4 = Long.hashCode(n1.h.b(mVarA5, 0));
            i0 i0VarF16 = mVarA5.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA5, eVarThen4);
            function0A4 = aVar12.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A4);
            } else {
                mVarA5.g();
            }
            mVarA4 = z4.a(mVarA5);
            z4.b(mVarA4, d0VarI12, aVar12.e());
            z4.b(mVarA4, i0VarF16, aVar12.g());
            function2B5 = aVar12.b();
            if (mVarA4.z()) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B5);
            } else {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B5);
            }
            z4.b(mVarA4, eVarE16, aVar12.f());
            function3.invoke(mVarA5, Integer.valueOf((i3 >> 12) & 14));
            mVarA5.i();
            mVarA5.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA5.n();
            of = set2;
        }
        h8Var2 = h8VarJ;
        w3VarC = mVarA5.C();
        if (w3VarC != null) {
            final Set set6 = of;
            final Function2 function7 = function2B;
            w3VarC.a(new Function2() { // from class: vp.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.h(f, set6, h8Var2, function7, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n g(h8 h8Var, x3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$offset");
        return n.c(n.d((((long) MathKt.roundToInt(((Number) h8Var.s().getValue()).floatValue())) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(float f, Set set, h8 h8Var, Function2 function2, Function2 function3, int i, int i2, m mVar, int i3) {
        f(f, set, h8Var, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Object i(@NotNull h8<j> h8Var, @NotNull Continuation<? super Unit> continuation) {
        Object objK = h8.k(h8Var, j.Default, (k) null, continuation, 2, (Object) null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    @NotNull
    public static final h8<j> j(@Nullable j jVar, @Nullable Function1<? super j, Boolean> function1, @Nullable m mVar, int i, int i2) {
        if ((i2 & 1) != 0) {
            jVar = j.Default;
        }
        j jVar2 = jVar;
        if ((i2 & 2) != 0) {
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: vp.c
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(h.k((j) obj));
                    }
                };
                mVar.G(objN);
            }
            function1 = (Function1) objN;
        }
        Function1<? super j, Boolean> function2 = function1;
        if (w.P()) {
            w.Y(-1175307490, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.swipe.rememberSwipeState (FnBSwipeToReveal.kt:44)");
        }
        h8<j> h8VarI = b8.i(jVar2, (k) null, function2, mVar, (i & 14) | ((i << 3) & 896), 2);
        if (w.P()) {
            w.X();
        }
        return h8VarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return true;
    }

    private static final androidx.compose.ui.e l(androidx.compose.ui.e eVar, final float f, final Set<? extends i> set, final h8<j> h8Var) {
        return androidx.compose.ui.c.c(eVar, (Function1) null, new Function3() { // from class: vp.f
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return h.m(set, f, h8Var, (androidx.compose.ui.e) obj, (m) obj2, ((Integer) obj3).intValue());
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e m(Set set, float f, h8 h8Var, androidx.compose.ui.e eVar, m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$composed");
        mVar.s(-1604597765);
        if (w.P()) {
            w.Y(-1604597765, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.swipe.showOrHideBackgroundContent.<anonymous> (FnBSwipeToReveal.kt:117)");
        }
        Object objN = mVar.N();
        if (objN == m.a.a()) {
            objN = new Function2() { // from class: vp.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.n((j) obj, (j) obj2);
                }
            };
            mVar.G(objN);
        }
        Function2 function2 = (Function2) objN;
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Float.valueOf(0.0f), j.Default)});
        if (set.contains(i.StartToEnd)) {
            Pair pair = TuplesKt.to(Float.valueOf(f), j.SwipedEnd);
            mapMutableMapOf.put(pair.getFirst(), pair.getSecond());
        }
        if (set.contains(i.EndToStart)) {
            Pair pair2 = TuplesKt.to(Float.valueOf(-f), j.SwipedStart);
            mapMutableMapOf.put(pair2.getFirst(), pair2.getSecond());
        }
        androidx.compose.ui.e eVarM = b8.m(androidx.compose.ui.e.a, h8Var, mapMutableMapOf, j1.Horizontal, true, mVar.l(g1.l()) == t.Rtl, (f0.m) null, function2, (c6) null, 0.0f, 416, (Object) null);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return eVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o3 n(j jVar, j jVar2) {
        Intrinsics.checkNotNullParameter(jVar, "<unused var>");
        Intrinsics.checkNotNullParameter(jVar2, "<unused var>");
        return new o3(0.5f);
    }
}
