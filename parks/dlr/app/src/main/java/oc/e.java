package oc;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import com.adobe.marketing.mobile.assurance.internal.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/f;", "assuranceConnectionError", "Lkotlin/Function1;", "Lmc/a;", "Lkotlin/ParameterName;", "name", "action", "", "onAction", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinErrorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinErrorView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinErrorViewKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,75:1\n67#2,6:76\n73#2:108\n77#2:157\n75#3:82\n76#3,11:84\n75#3:114\n76#3,11:116\n89#3:144\n89#3:156\n76#4:83\n76#4:115\n460#5,13:95\n460#5,13:127\n473#5,3:141\n36#5:146\n473#5,3:153\n75#6,5:109\n80#6:140\n84#6:145\n1114#7,6:147\n*S KotlinDebug\n*F\n+ 1 PinErrorView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinErrorViewKt\n*L\n44#1:76,6\n44#1:108\n44#1:157\n44#1:82\n44#1:84,11\n50#1:114\n50#1:116,11\n50#1:144\n44#1:156\n44#1:83\n50#1:115\n44#1:95,13\n50#1:127,13\n50#1:141,3\n71#1:146\n44#1:153,3\n50#1:109,5\n50#1:140\n50#1:145\n71#1:147,6\n*E\n"})
public final class e {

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

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ f l;
        final /* synthetic */ Function1<mc.a, Unit> p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(f fVar, Function1<? super mc.a, Unit> function1, int i) {
            super(2);
            this.l = fVar;
            this.p = function1;
            this.q = i;
        }

        public final void a(@Nullable m mVar, int i) {
            e.a(this.l, this.p, mVar, b3.a(this.q | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull f fVar, @NotNull Function1<? super mc.a, Unit> function1, @Nullable m mVar, int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(fVar, "assuranceConnectionError");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        m mVarA = mVar.A(-394119839);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(fVar) ? 4 : 2) | i;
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
                w.Y(-394119839, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.PinErrorView (PinErrorView.kt:39)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            sc.a aVar2 = sc.a.a;
            androidx.compose.ui.e eVarA = x2.a(h.d(eVarF, aVar2.a(), (x1) null, 2, (Object) null), "pinErrorView");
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
            androidx.compose.ui.e eVarP = p2.p(i3.f(aVar, 0.0f, 1, (Object) null), aVar2.b().b().getXLarge(), 0.0f, 2, (Object) null);
            j.f fVarR = j.a.r(aVar2.b().c().getMedium());
            mVarA.L(-483455358);
            d0 d0VarA = c0.a(fVarR, aVar3.k(), mVarA, 6);
            mVarA.L(-1323940314);
            x3.d dVar2 = (x3.d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            j3 j3Var2 = (j3) mVarA.l(g1.s());
            Function0 function0A2 = aVar4.a();
            Function3 function3B2 = x2.w.b(eVarP);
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
            d.a(fVar.getError(), mVarA, 0);
            c.a(fVar.getDescription(), mVarA, 0);
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            androidx.compose.ui.e eVarA2 = x2.a(p2.r(wVar.h(i3.h(aVar, 0.0f, 1, (Object) null), aVar3.d()), aVar2.b().b().getXxLarge(), 0.0f, aVar2.b().b().getXxLarge(), aVar2.b().b().getMedium(), 2, (Object) null), "pinErrorActionButtonRow");
            mVarA.L(1157296644);
            boolean zChanged = mVarA.changed(function1);
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new a(function1);
                mVarA.G(objN);
            }
            mVarA.X();
            mVar2 = mVarA;
            oc.a.a(eVarA2, fVar, (Function1) objN, mVar2, (i2 << 3) & 112, 0);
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
        w3VarC.a(new b(fVar, function1, i));
    }
}
