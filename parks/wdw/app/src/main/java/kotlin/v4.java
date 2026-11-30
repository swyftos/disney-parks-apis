package kotlin;

import android.content.res.Configuration;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.w2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import d0.w0;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mc.PinScreenState;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.h;
import x3.t;
import z2.g;

/* JADX INFO: renamed from: nc.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ln1/v4;", "Lmc/c;", "pinScreenState", "Lkotlin/Function1;", "Lmc/a;", "Lkotlin/ParameterName;", "name", "action", "", "onAction", "a", "(Ln1/v4;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nDialPadView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialPadView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,97:1\n76#2:98\n76#2:107\n76#2:136\n174#3:99\n67#4,6:100\n73#4:132\n77#4:206\n75#5:106\n76#5,11:108\n75#5:135\n76#5,11:137\n89#5:193\n89#5:205\n460#6,13:119\n460#6,13:148\n36#6:162\n36#6:169\n36#6:176\n36#6:183\n473#6,3:190\n36#6:195\n473#6,3:202\n78#7,2:133\n80#7:161\n84#7:194\n1114#8,6:163\n1114#8,6:170\n1114#8,6:177\n1114#8,6:184\n1114#8,6:196\n*S KotlinDebug\n*F\n+ 1 DialPadView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadViewKt\n*L\n58#1:98\n60#1:107\n72#1:136\n65#1:99\n60#1:100,6\n60#1:132\n60#1:206\n60#1:106\n60#1:108,11\n72#1:135\n72#1:137,11\n72#1:193\n60#1:205\n60#1:119,13\n72#1:148,13\n80#1:162\n81#1:169\n82#1:176\n83#1:183\n72#1:190,3\n93#1:195\n60#1:202,3\n72#1:133,2\n72#1:161\n72#1:194\n80#1:163,6\n81#1:170,6\n82#1:177,6\n83#1:184,6\n93#1:196,6\n*E\n"})
public final class v4 {

    /* JADX INFO: renamed from: nc.e$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<mc.a, Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super mc.a, Unit> function1) {
            super(1);
            this.l = function1;
        }

        public final void a(@NotNull mc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "action");
            this.l.invoke(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mc.a) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: nc.e$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function1<mc.a, Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super mc.a, Unit> function1) {
            super(1);
            this.l = function1;
        }

        public final void a(@NotNull mc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "action");
            this.l.invoke(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mc.a) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: nc.e$c */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function1<mc.a, Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super mc.a, Unit> function1) {
            super(1);
            this.l = function1;
        }

        public final void a(@NotNull mc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "action");
            this.l.invoke(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mc.a) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: nc.e$d */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function1<mc.a, Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super mc.a, Unit> function1) {
            super(1);
            this.l = function1;
        }

        public final void a(@NotNull mc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "action");
            this.l.invoke(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mc.a) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: nc.e$e */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function1<mc.a, Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super mc.a, Unit> function1) {
            super(1);
            this.l = function1;
        }

        public final void a(@NotNull mc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "action");
            this.l.invoke(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((mc.a) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: nc.e$f */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class f extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ n1.v4<PinScreenState> l;
        final /* synthetic */ Function1<mc.a, Unit> p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(n1.v4<PinScreenState> v4Var, Function1<? super mc.a, Unit> function1, int i) {
            super(2);
            this.l = v4Var;
            this.p = function1;
            this.q = i;
        }

        public final void a(@Nullable m mVar, int i) {
            v4.a(this.l, this.p, mVar, b3.a(this.q | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull n1.v4<PinScreenState> v4Var, @NotNull Function1<? super mc.a, Unit> function1, @Nullable m mVar, int i) {
        int i2;
        m mVar2;
        n1.v4<PinScreenState> v4Var2 = v4Var;
        Intrinsics.checkNotNullParameter(v4Var2, "pinScreenState");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        m mVarA = mVar.A(-1031054516);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(v4Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && mVarA.b()) {
            mVarA.n();
            mVar2 = mVarA;
        } else {
            if (w.P()) {
                w.Y(-1031054516, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadView (DialPadView.kt:51)");
            }
            w2 w2VarD = l2.d(0, mVarA, 0, 1);
            int i3 = ((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp;
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarI = l2.i(i3.y(i3.d(aVar, 0.0f, 1, (Object) null), 0.0f, h.h(Math.min(600.0f, i3)), 1, (Object) null), w2VarD, false, (w0) null, false, 14, (Object) null);
            sc.a aVar2 = sc.a.a;
            androidx.compose.ui.e eVarA = x2.a(p2.p(androidx.compose.foundation.h.d(eVarI, aVar2.a(), (x1) null, 2, (Object) null), aVar2.b().b().getXxLarge(), 0.0f, 2, (Object) null), "dialPadView");
            mVarA.L(733328855);
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarK = q.k(aVar3.o(), false, mVarA, 0);
            mVarA.L(-1323940314);
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar4 = g.k0;
            Function0 function0A = aVar4.a();
            Function3 function3B = x2.w.b(eVarA);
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
            z4.b(mVarA2, d0VarK, aVar4.e());
            z4.b(mVarA2, dVar, aVar4.c());
            z4.b(mVarA2, tVar, aVar4.d());
            z4.b(mVarA2, j3Var, aVar4.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            j.f fVarR = j.a.r(aVar2.b().c().getMedium());
            b2.e.b bVarG = aVar3.g();
            mVarA.L(-483455358);
            d0 d0VarA = c0.a(fVarR, bVarG, mVarA, 54);
            mVarA.L(-1323940314);
            x3.d dVar2 = (x3.d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            j3 j3Var2 = (j3) mVarA.l(g1.s());
            Function0 function0A2 = aVar4.a();
            Function3 function3B2 = x2.w.b(eVarF);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar4.e());
            z4.b(mVarA3, dVar2, aVar4.c());
            z4.b(mVarA3, tVar2, aVar4.d());
            z4.b(mVarA3, j3Var2, aVar4.h());
            mVarA.v();
            function3B2.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g0 g0Var = g0.a;
            jc.a.a(mVarA, 0);
            jc.b.a(e3.h.a(hc.b.pin_screen_header, mVarA, 0), mVarA, 0);
            kotlin.f.b(((PinScreenState) v4Var.getValue()).getPin(), mVarA, 0);
            List listListOf = CollectionsKt.listOf(new String[]{"1", "2", "3"});
            mVarA.L(1157296644);
            boolean zChanged = mVarA.changed(function1);
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new a(function1);
                mVarA.G(objN);
            }
            mVarA.X();
            g.a(listListOf, (Function1) objN, mVarA, 6);
            List listListOf2 = CollectionsKt.listOf(new String[]{"4", "5", "6"});
            mVarA.L(1157296644);
            boolean zChanged2 = mVarA.changed(function1);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == m.a.a()) {
                objN2 = new b(function1);
                mVarA.G(objN2);
            }
            mVarA.X();
            g.a(listListOf2, (Function1) objN2, mVarA, 6);
            List listListOf3 = CollectionsKt.listOf(new String[]{"7", "8", "9"});
            mVarA.L(1157296644);
            boolean zChanged3 = mVarA.changed(function1);
            Object objN3 = mVarA.N();
            if (zChanged3 || objN3 == m.a.a()) {
                objN3 = new c(function1);
                mVarA.G(objN3);
            }
            mVarA.X();
            g.a(listListOf3, (Function1) objN3, mVarA, 6);
            mVarA.L(1157296644);
            boolean zChanged4 = mVarA.changed(function1);
            Object objN4 = mVarA.N();
            if (zChanged4 || objN4 == m.a.a()) {
                objN4 = new d(function1);
                mVarA.G(objN4);
            }
            mVarA.X();
            Function1.a((Function1) objN4, mVarA, 0);
            l3.a(i3.i(aVar, aVar2.b().c().getXLarge()), mVarA, 6);
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            androidx.compose.ui.e eVarR = p2.r(wVar.h(i3.h(aVar, 0.0f, 1, (Object) null), aVar3.d()), 0.0f, 0.0f, 0.0f, aVar2.b().b().getMedium(), 7, (Object) null);
            mVarA.L(1157296644);
            boolean zChanged5 = mVarA.changed(function1);
            Object objN5 = mVarA.N();
            if (zChanged5 || objN5 == m.a.a()) {
                objN5 = new e(function1);
                mVarA.G(objN5);
            }
            mVarA.X();
            mVar2 = mVarA;
            v4Var2 = v4Var;
            kotlin.a.a(eVarR, v4Var2, (Function1) objN5, mVar2, (i2 << 3) & 112, 0);
            mVar2.X();
            mVar2.i();
            mVar2.X();
            mVar2.X();
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new f(v4Var2, function1, i));
    }
}
