package p000jc;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.y5;
import g3.z2;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import k3.h0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.h;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import u2.d0;
import u2.w;
import u3.t;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectErrorPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectErrorPanel.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectErrorPanelKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,86:1\n75#2,6:87\n81#2:119\n85#2:163\n75#3:93\n76#3,11:95\n75#3:127\n76#3,11:129\n89#3:157\n89#3:162\n76#4:94\n76#4:128\n460#5,13:106\n460#5,13:140\n473#5,3:154\n473#5,3:159\n73#6,7:120\n80#6:153\n84#6:158\n*S KotlinDebug\n*F\n+ 1 QuickConnectErrorPanel.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectErrorPanelKt\n*L\n41#1:87,6\n41#1:119\n41#1:163\n41#1:93\n41#1:95,11\n42#1:127\n42#1:129,11\n42#1:157\n41#1:162\n41#1:94\n42#1:128\n41#1:106,13\n42#1:140,13\n42#1:154,3\n41#1:159,3\n42#1:120,7\n42#1:153\n42#1:158\n*E\n"})
public final class f {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.f a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.adobe.marketing.mobile.assurance.internal.f fVar, int i) {
            super(2);
            this.a = fVar;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            f.a(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(com.adobe.marketing.mobile.assurance.internal.f fVar, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(fVar, "error");
        Composer composerD = composer.D(-1164468386);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(fVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerD.c()) {
            composerD.r();
            composer2 = composerD;
        } else {
            if (d.P()) {
                d.Y(-1164468386, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectErrorPanel (QuickConnectErrorPanel.kt:38)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierA = v2.a(aVar, "connectionErrorPanel");
            composerD.N(693286680);
            i iVar = i.a;
            i.e eVarJ = iVar.j();
            e.a aVar2 = e.a;
            d0 d0VarB = b3.b(eVarJ, aVar2.l(), composerD, 0);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar3 = g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarB, aVar3.e());
            q3.b(composerA, dVar, aVar3.c());
            q3.b(composerA, tVar, aVar3.d());
            q3.b(composerA, h3Var, aVar3.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
            composerD.N(-483455358);
            d0 d0VarA = b0.a(iVar.k(), aVar2.k(), composerD, 0);
            composerD.N(-1323940314);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            h3 h3Var2 = (h3) composerD.p(g1.s());
            Function0 function0A2 = aVar3.a();
            Function3 function3B2 = w.b(aVar);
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
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, dVar2, aVar3.c());
            q3.b(composerA2, tVar2, aVar3.d());
            q3.b(composerA2, h3Var2, aVar3.h());
            composerD.y();
            function3B2.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            f0 f0Var = f0.a;
            Modifier modifierB = f0Var.b(g3.h(aVar, 0.0f, 1, (Object) null), aVar2.g());
            lc.a aVar4 = lc.a.a;
            Modifier modifierA2 = v2.a(o2.r(modifierB, 0.0f, aVar4.b().b().getSmall(), 0.0f, aVar4.b().b().getXSmall(), 5, (Object) null), "connectionErrorText");
            composer2 = composerD;
            String error = fVar.getError();
            i0.a aVar5 = i0.b;
            long j = aVar5.j();
            l.a aVar6 = l.b;
            h0 h0VarD = aVar6.d();
            j.a aVar7 = j.b;
            y5.l(error, modifierA2, j, 0L, (y) null, (k3.d0) null, h0VarD, 0L, (k) null, j.h(aVar7.a()), 0L, 0, false, 0, 0, (Function1) null, new z2(aVar5.j(), u3.w.f(aVar4.d().a().getSize().getLarge()), k3.d0.b.g(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (j) null, (r3.l) null, 0L, (s) null, (g3.i0) null, (h) null, (r3.f) null, (r3.e) null, 4194296, (DefaultConstructorMarker) null), composer2, 384, 1572864, 64952);
            Modifier modifierA3 = v2.a(o2.r(f0Var.b(g3.h(aVar, 0.0f, 1, (Object) null), aVar2.g()), 0.0f, aVar4.b().b().getSmall(), 0.0f, aVar4.b().b().getXSmall(), 5, (Object) null), "connectionErrorDescription");
            y5.l(fVar.getDescription(), modifierA3, aVar5.j(), 0L, (y) null, (k3.d0) null, aVar6.d(), 0L, (k) null, j.h(aVar7.f()), 0L, 0, false, 0, 0, (Function1) null, new z2(aVar5.j(), u3.w.f(aVar4.d().a().getSize().getLarge()), (k3.d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (j) null, (r3.l) null, 0L, (s) null, (g3.i0) null, (h) null, (r3.f) null, (r3.e) null, 4194300, (DefaultConstructorMarker) null), composer2, 384, 1572864, 64952);
            composer2.Z();
            composer2.l();
            composer2.Z();
            composer2.Z();
            composer2.Z();
            composer2.l();
            composer2.Z();
            composer2.Z();
            if (d.P()) {
                d.X();
            }
        }
        d3 d3VarF = composer2.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new a(fVar, i));
    }
}
