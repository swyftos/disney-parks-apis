package p001qc;

import android.content.res.Configuration;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import d0.w0;
import jc.b;
import jc.c;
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
import x3.d;
import x3.t;
import z2.g;

/* JADX INFO: renamed from: qc.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ln1/v4;", "Ljc/c;", "quickConnectState", "Lkotlin/Function1;", "Lqc/g;", "", "onAction", "a", "(Ln1/v4;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,128:1\n76#2:129\n76#2:137\n76#2:152\n76#2:181\n25#3:130\n25#3:138\n460#3,13:164\n460#3,13:193\n473#3,3:208\n473#3,3:213\n1114#4,6:131\n1114#4,6:139\n67#5,6:145\n73#5:177\n77#5:217\n75#6:151\n76#6,11:153\n75#6:180\n76#6,11:182\n89#6:211\n89#6:216\n78#7,2:178\n80#7:206\n84#7:212\n154#8:207\n*S KotlinDebug\n*F\n+ 1 QuickConnectView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectViewKt\n*L\n54#1:129\n58#1:137\n62#1:152\n69#1:181\n55#1:130\n59#1:138\n62#1:164,13\n69#1:193,13\n69#1:208,3\n62#1:213,3\n55#1:131,6\n59#1:139,6\n62#1:145,6\n62#1:177\n62#1:217\n62#1:151\n62#1:153,11\n69#1:180\n69#1:182,11\n69#1:211\n62#1:216\n69#1:178,2\n69#1:206\n69#1:212\n117#1:207\n*E\n"})
public final class v4 {

    /* JADX INFO: renamed from: qc.j$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ n1.v4<c> l;
        final /* synthetic */ Function1<g, Unit> p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(n1.v4<? extends c> v4Var, Function1<? super g, Unit> function1, int i) {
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

    public static final void a(@NotNull n1.v4<? extends c> v4Var, @NotNull Function1<? super g, Unit> function1, @Nullable m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(v4Var, "quickConnectState");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        m mVarA = mVar.A(-1141081827);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(v4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(-1141081827, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectView (QuickConnectView.kt:49)");
            }
            mVarA.L(1549438854);
            Configuration configuration = (Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f());
            mVarA.L(-492369756);
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = Boolean.valueOf((configuration.uiMode & 15) == 4);
                mVarA.G(objN);
            }
            mVarA.X();
            boolean zBooleanValue = ((Boolean) objN).booleanValue();
            mVarA.X();
            mVarA.L(1549439030);
            Configuration configuration2 = (Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f());
            mVarA.L(-492369756);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                int i3 = configuration2.orientation;
                objN2 = Boolean.valueOf(i3 == 2 || i3 == 0);
                mVarA.G(objN2);
            }
            mVarA.X();
            boolean zBooleanValue2 = ((Boolean) objN2).booleanValue();
            mVarA.X();
            e.a aVar2 = e.a;
            e eVarF = i3.f(aVar2, 0.0f, 1, (Object) null);
            sc.a aVar3 = sc.a.a;
            e eVarA = x2.a(p2.p(h.d(eVarF, aVar3.a(), (x1) null, 2, (Object) null), aVar3.b().b().getLarge(), 0.0f, 2, (Object) null), "quickConnectView");
            mVarA.L(733328855);
            b2.e.a aVar4 = b2.e.a;
            d0 d0VarK = q.k(aVar4.o(), false, mVarA, 0);
            mVarA.L(-1323940314);
            d dVar = (d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar5 = g.k0;
            Function0 function0A = aVar5.a();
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
            z4.b(mVarA2, d0VarK, aVar5.e());
            z4.b(mVarA2, dVar, aVar5.c());
            z4.b(mVarA2, tVar, aVar5.d());
            z4.b(mVarA2, j3Var, aVar5.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            e eVarA2 = x2.a(l2.i(i3.f(aVar2, 0.0f, 1, (Object) null), l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null), "quickConnectScrollView");
            j.f fVarR = j.a.r(aVar3.b().c().getMedium());
            b2.e.b bVarG = aVar4.g();
            mVarA.L(-483455358);
            d0 d0VarA = c0.a(fVarR, bVarG, mVarA, 54);
            mVarA.L(-1323940314);
            d dVar2 = (d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            j3 j3Var2 = (j3) mVarA.l(g1.s());
            Function0 function0A2 = aVar5.a();
            Function3 function3B2 = x2.w.b(eVarA2);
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
            z4.b(mVarA3, d0VarA, aVar5.e());
            z4.b(mVarA3, dVar2, aVar5.c());
            z4.b(mVarA3, tVar2, aVar5.d());
            z4.b(mVarA3, j3Var2, aVar5.h());
            mVarA.v();
            function3B2.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g0 g0Var = g0.a;
            jc.a.a(mVarA, 0);
            b.a(e3.h.a(hc.b.quick_connect_screen_header, mVarA, 0), mVarA, 0);
            l2.d dVarC = e3.d.c(hc.a.img_quick_connect, mVarA, 0);
            x2.h.a aVar6 = x2.h.a;
            int i4 = i2;
            d1.c(dVarC, "Quick Connect Flow", x2.a(i3.g(p2.o(aVar2, aVar3.b().b().getXLarge(), aVar3.b().b().getMedium()), (zBooleanValue || zBooleanValue2) ? 0.3f : 1.0f), "quickConnectLogo"), (b2.e) null, aVar6.d(), 0.0f, (j0) null, mVarA, 24632, 104);
            mVarA.L(1606358259);
            if (v4Var.getValue() instanceof c.Disconnected) {
                Object value = v4Var.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState.Disconnected");
                c.Disconnected disconnected = (c.Disconnected) value;
                if (disconnected.getError() != null) {
                    f.a(disconnected.getError(), mVarA, 0);
                }
            }
            mVarA.X();
            p001qc.a.a((c) v4Var.getValue(), function1, mVarA, i4 & 112);
            l3.a(f0.c(g0Var, aVar2, 1.0f, false, 2, (Object) null), mVarA, 0);
            d1.c(e3.d.c(hc.a.img_adobelogo, mVarA, 0), "Adobe Logo", x2.a(p2.r(i3.h(i3.i(aVar2, x3.h.h(20)), 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, aVar3.b().b().getXSmall(), 7, (Object) null), "adobeLogo"), (b2.e) null, aVar6.f(), 0.0f, (j0) null, mVarA, 25016, 104);
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new a(v4Var, function1, i));
    }
}
