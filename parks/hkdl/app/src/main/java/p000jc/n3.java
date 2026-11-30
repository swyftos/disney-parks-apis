package p000jc;

import android.content.res.Configuration;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import c0.w0;
import cc.b;
import cc.c;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import u2.w;
import u3.t;
import w2.g;
import y1.e;

/* JADX INFO: renamed from: jc.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lk1/n3;", "Lcc/c;", "quickConnectState", "Lkotlin/Function1;", "Ljc/g;", "", "onAction", "a", "(Lk1/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,128:1\n76#2:129\n76#2:137\n76#2:152\n76#2:181\n25#3:130\n25#3:138\n460#3,13:164\n460#3,13:193\n473#3,3:208\n473#3,3:213\n1114#4,6:131\n1114#4,6:139\n67#5,6:145\n73#5:177\n77#5:217\n75#6:151\n76#6,11:153\n75#6:180\n76#6,11:182\n89#6:211\n89#6:216\n78#7,2:178\n80#7:206\n84#7:212\n154#8:207\n*S KotlinDebug\n*F\n+ 1 QuickConnectView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectViewKt\n*L\n54#1:129\n58#1:137\n62#1:152\n69#1:181\n55#1:130\n59#1:138\n62#1:164,13\n69#1:193,13\n69#1:208,3\n62#1:213,3\n55#1:131,6\n59#1:139,6\n62#1:145,6\n62#1:177\n62#1:217\n62#1:151\n62#1:153,11\n69#1:180\n69#1:182,11\n69#1:211\n62#1:216\n69#1:178,2\n69#1:206\n69#1:212\n117#1:207\n*E\n"})
public final class n3 {

    /* JADX INFO: renamed from: jc.j$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ k1.n3<c> a;
        final /* synthetic */ Function1<g, Unit> b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(k1.n3<? extends c> n3Var, Function1<? super g, Unit> function1, int i) {
            super(2);
            this.a = n3Var;
            this.b = function1;
            this.c = i;
        }

        public final void a(Composer composer, int i) {
            n3.a(this.a, this.b, composer, k2.a(this.c | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(k1.n3<? extends c> n3Var, Function1<? super g, Unit> function1, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(n3Var, "quickConnectState");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer composerD = composer.D(-1141081827);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(n3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerD.c()) {
            composerD.r();
        } else {
            if (d.P()) {
                d.Y(-1141081827, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectView (QuickConnectView.kt:49)");
            }
            composerD.N(1549438854);
            Configuration configuration = (Configuration) composerD.p(AndroidCompositionLocals_androidKt.f());
            composerD.N(-492369756);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = Boolean.valueOf((configuration.uiMode & 15) == 4);
                composerD.I(objO);
            }
            composerD.Z();
            boolean zBooleanValue = ((Boolean) objO).booleanValue();
            composerD.Z();
            composerD.N(1549439030);
            Configuration configuration2 = (Configuration) composerD.p(AndroidCompositionLocals_androidKt.f());
            composerD.N(-492369756);
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                int i3 = configuration2.orientation;
                objO2 = Boolean.valueOf(i3 == 2 || i3 == 0);
                composerD.I(objO2);
            }
            composerD.Z();
            boolean zBooleanValue2 = ((Boolean) objO2).booleanValue();
            composerD.Z();
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierF = g3.f(aVar2, 0.0f, 1, (Object) null);
            lc.a aVar3 = lc.a.a;
            Modifier modifierA = v2.a(o2.p(h.d(modifierF, aVar3.a(), (x1) null, 2, (Object) null), aVar3.b().b().getLarge(), 0.0f, 2, (Object) null), "quickConnectView");
            composerD.N(733328855);
            e.a aVar4 = e.a;
            d0 d0VarK = p.k(aVar4.o(), false, composerD, 0);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar5 = g.y0;
            Function0 function0A = aVar5.a();
            Function3 function3B = w.b(modifierA);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerD.U();
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarK, aVar5.e());
            q3.b(composerA, dVar, aVar5.c());
            q3.b(composerA, tVar, aVar5.d());
            q3.b(composerA, h3Var, aVar5.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            v vVar = v.a;
            Modifier modifierA2 = v2.a(androidx.compose.foundation.k2.i(g3.f(aVar2, 0.0f, 1, (Object) null), androidx.compose.foundation.k2.d(0, composerD, 0, 1), false, (w0) null, false, 14, (Object) null), "quickConnectScrollView");
            i.f fVarR = i.a.r(aVar3.b().c().getMedium());
            e.b bVarG = aVar4.g();
            composerD.N(-483455358);
            d0 d0VarA = b0.a(fVarR, bVarG, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            h3 h3Var2 = (h3) composerD.p(g1.s());
            Function0 function0A2 = aVar5.a();
            Function3 function3B2 = w.b(modifierA2);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerD.U();
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar5.e());
            q3.b(composerA2, dVar2, aVar5.c());
            q3.b(composerA2, tVar2, aVar5.d());
            q3.b(composerA2, h3Var2, aVar5.h());
            composerD.y();
            function3B2.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            f0 f0Var = f0.a;
            cc.a.a(composerD, 0);
            b.a(b3.h.a(ac.b.G, composerD, 0), composerD, 0);
            i2.d dVarC = b3.d.c(ac.a.d, composerD, 0);
            u2.h.a aVar6 = u2.h.a;
            int i4 = i2;
            d1.c(dVarC, "Quick Connect Flow", v2.a(g3.g(o2.o(aVar2, aVar3.b().b().getXLarge(), aVar3.b().b().getMedium()), (zBooleanValue || zBooleanValue2) ? 0.3f : 1.0f), "quickConnectLogo"), (e) null, aVar6.d(), 0.0f, (j0) null, composerD, 24632, 104);
            composerD.N(1606358259);
            if (n3Var.getValue() instanceof c.Disconnected) {
                Object value = n3Var.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState.Disconnected");
                c.Disconnected disconnected = (c.Disconnected) value;
                if (disconnected.getError() != null) {
                    f.a(disconnected.getError(), composerD, 0);
                }
            }
            composerD.Z();
            p000jc.a.a((c) n3Var.getValue(), function1, composerD, i4 & 112);
            j3.a(e0.c(f0Var, aVar2, 1.0f, false, 2, (Object) null), composerD, 0);
            d1.c(b3.d.c(ac.a.c, composerD, 0), "Adobe Logo", v2.a(o2.r(g3.h(g3.i(aVar2, u3.h.h(20)), 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, aVar3.b().b().getXSmall(), 7, (Object) null), "adobeLogo"), (e) null, aVar6.f(), 0.0f, (j0) null, composerD, 25016, 104);
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            if (d.P()) {
                d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new a(n3Var, function1, i));
    }
}
