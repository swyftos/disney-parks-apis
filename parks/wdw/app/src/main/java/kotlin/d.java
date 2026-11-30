package kotlin;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.u;
import androidx.compose.foundation.z;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import apptentive.com.android.feedback.utils.StreamSearcher;
import g3.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import o0.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "content", "Landroidx/compose/ui/graphics/i0;", "borderColor", "onClick", "a", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;JLkotlin/jvm/functions/Function0;Ln1/m;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nDialPadButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialPadButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadButtonKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,61:1\n36#2:62\n460#2,13:85\n473#2,3:99\n1114#3,6:63\n154#4:69\n78#5,2:70\n80#5:98\n84#5:103\n75#6:72\n76#6,11:74\n89#6:102\n76#7:73\n*S KotlinDebug\n*F\n+ 1 DialPadButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadButtonKt\n*L\n46#1:62\n43#1:85,13\n43#1:99,3\n46#1:63,6\n50#1:69\n43#1:70,2\n43#1:98\n43#1:103\n43#1:72\n43#1:74,11\n43#1:102\n43#1:73\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0) {
            super(0);
            this.l = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m228invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m228invoke() {
            this.l.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ e l;
        final /* synthetic */ Function2<m, Integer, Unit> p;
        final /* synthetic */ long q;
        final /* synthetic */ Function0<Unit> r;
        final /* synthetic */ int s;
        final /* synthetic */ int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e eVar, Function2<? super m, ? super Integer, Unit> function2, long j, Function0<Unit> function0, int i, int i2) {
            super(2);
            this.l = eVar;
            this.p = function2;
            this.q = j;
            this.r = function0;
            this.s = i;
            this.t = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            d.a(this.l, this.p, this.q, this.r, mVar, b3.a(this.s | 1), this.t);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    public static final void a(@Nullable e eVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, long j, @NotNull Function0<Unit> function0, @Nullable m mVar, int i, int i2) {
        e eVar2;
        int i3;
        long j2;
        int i4;
        e eVar3;
        long jK;
        boolean zChanged;
        Object objN;
        Function0 function0A;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(function2, "content");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        m mVarA = mVar.A(-986650378);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 14) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= mVarA.P(function2) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 896) == 0) {
                j2 = j;
                i3 |= mVarA.x(j2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 7168) == 0) {
                if (mVarA.P(function0)) {
                    i4 = 2048;
                } else {
                    i4 = StreamSearcher.MAX_PATTERN_LENGTH;
                }
                i3 |= i4;
            }
            if ((i3 & 5851) == 1170 || !mVarA.b()) {
                if (i5 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i6 != 0) {
                    jK = i0.b.k();
                } else {
                    jK = j2;
                }
                if (w.P()) {
                    w.Y(-986650378, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadButton (DialPadButton.kt:36)");
                }
                e eVarA = f2.e.a(e.a, h.g());
                mVarA.L(1157296644);
                zChanged = mVarA.changed(function0);
                objN = mVarA.N();
                if (zChanged || objN == m.a.a()) {
                    objN = new a(function0);
                    mVarA.G(objN);
                }
                mVarA.X();
                e eVarThen = x2.a(androidx.compose.foundation.m.g(z.h(eVarA, false, (String) null, (j) null, (Function0) objN, 7, (Object) null), u.a(x3.h.h(3), jK), h.g()), "dialPadButton").then(eVar3);
                androidx.compose.foundation.layout.j.f fVarE = androidx.compose.foundation.layout.j.a.e();
                b2.e.b bVarG = b2.e.a.g();
                mVarA.L(-483455358);
                d0 d0VarA = c0.a(fVarE, bVarG, mVarA, 54);
                mVarA.L(-1323940314);
                x3.d dVar = (x3.d) mVarA.l(g1.f());
                t tVar = (t) mVarA.l(g1.l());
                j3 j3Var = (j3) mVarA.l(g1.s());
                g.a aVar = g.k0;
                function0A = aVar.a();
                Function3 function3B = x2.w.b(eVarThen);
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                mVarA.S();
                m mVarA2 = z4.a(mVarA);
                z4.b(mVarA2, d0VarA, aVar.e());
                z4.b(mVarA2, dVar, aVar.c());
                z4.b(mVarA2, tVar, aVar.d());
                z4.b(mVarA2, j3Var, aVar.h());
                mVarA.v();
                function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
                mVarA.L(2058660585);
                g0 g0Var = g0.a;
                function2.invoke(mVarA, Integer.valueOf((i3 >> 3) & 14));
                mVarA.X();
                mVarA.i();
                mVarA.X();
                mVarA.X();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                jK = j2;
            }
            w3VarC = mVarA.C();
            if (w3VarC == null) {
                return;
            }
            w3VarC.a(new b(eVar3, function2, jK, function0, i, i2));
        }
        i3 |= 384;
        j2 = j;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (mVarA.P(function0)) {
                i4 = 2048;
            } else {
                i4 = StreamSearcher.MAX_PATTERN_LENGTH;
            }
            i3 |= i4;
        }
        if ((i3 & 5851) == 1170) {
            if (i5 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i6 != 0) {
                jK = i0.b.k();
            } else {
                jK = j2;
            }
            if (w.P()) {
                w.Y(-986650378, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadButton (DialPadButton.kt:36)");
            }
            e eVarA2 = f2.e.a(e.a, h.g());
            mVarA.L(1157296644);
            zChanged = mVarA.changed(function0);
            objN = mVarA.N();
            if (zChanged) {
                objN = new a(function0);
                mVarA.G(objN);
            } else {
                objN = new a(function0);
                mVarA.G(objN);
            }
            mVarA.X();
            e eVarThen2 = x2.a(androidx.compose.foundation.m.g(z.h(eVarA2, false, (String) null, (j) null, (Function0) objN, 7, (Object) null), u.a(x3.h.h(3), jK), h.g()), "dialPadButton").then(eVar3);
            androidx.compose.foundation.layout.j.f fVarE2 = androidx.compose.foundation.layout.j.a.e();
            b2.e.b bVarG2 = b2.e.a.g();
            mVarA.L(-483455358);
            d0 d0VarA2 = c0.a(fVarE2, bVarG2, mVarA, 54);
            mVarA.L(-1323940314);
            x3.d dVar2 = (x3.d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            j3 j3Var2 = (j3) mVarA.l(g1.s());
            g.a aVar2 = g.k0;
            function0A = aVar2.a();
            Function3 function3B2 = x2.w.b(eVarThen2);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, dVar2, aVar2.c());
            z4.b(mVarA3, tVar2, aVar2.d());
            z4.b(mVarA3, j3Var2, aVar2.h());
            mVarA.v();
            function3B2.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g0 g0Var2 = g0.a;
            function2.invoke(mVarA, Integer.valueOf((i3 >> 3) & 14));
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
        } else {
            if (i5 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i6 != 0) {
                jK = i0.b.k();
            } else {
                jK = j2;
            }
            if (w.P()) {
                w.Y(-986650378, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadButton (DialPadButton.kt:36)");
            }
            e eVarA3 = f2.e.a(e.a, h.g());
            mVarA.L(1157296644);
            zChanged = mVarA.changed(function0);
            objN = mVarA.N();
            if (zChanged) {
                objN = new a(function0);
                mVarA.G(objN);
            } else {
                objN = new a(function0);
                mVarA.G(objN);
            }
            mVarA.X();
            e eVarThen3 = x2.a(androidx.compose.foundation.m.g(z.h(eVarA3, false, (String) null, (j) null, (Function0) objN, 7, (Object) null), u.a(x3.h.h(3), jK), h.g()), "dialPadButton").then(eVar3);
            androidx.compose.foundation.layout.j.f fVarE3 = androidx.compose.foundation.layout.j.a.e();
            b2.e.b bVarG3 = b2.e.a.g();
            mVarA.L(-483455358);
            d0 d0VarA3 = c0.a(fVarE3, bVarG3, mVarA, 54);
            mVarA.L(-1323940314);
            x3.d dVar3 = (x3.d) mVarA.l(g1.f());
            t tVar3 = (t) mVarA.l(g1.l());
            j3 j3Var3 = (j3) mVarA.l(g1.s());
            g.a aVar3 = g.k0;
            function0A = aVar3.a();
            Function3 function3B3 = x2.w.b(eVarThen3);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA3, aVar3.e());
            z4.b(mVarA4, dVar3, aVar3.c());
            z4.b(mVarA4, tVar3, aVar3.d());
            z4.b(mVarA4, j3Var3, aVar3.h());
            mVarA.v();
            function3B3.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g0 g0Var3 = g0.a;
            function2.invoke(mVarA, Integer.valueOf((i3 >> 3) & 14));
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
        }
        w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(eVar3, function2, jK, function0, i, i2));
    }
}
