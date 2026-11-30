package dc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.y5;
import com.adobe.marketing.mobile.assurance.internal.f;
import e0.m;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/f;", "assuranceConnectionError", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceErrorScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/error/AssuranceErrorScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,111:1\n67#2,6:112\n73#2:144\n77#2:187\n75#3:118\n76#3,11:120\n75#3:150\n76#3,11:152\n89#3:180\n89#3:186\n76#4:119\n76#4:151\n76#4:182\n460#5,13:131\n460#5,13:163\n473#5,3:177\n473#5,3:183\n75#6,5:145\n80#6:176\n84#6:181\n*S KotlinDebug\n*F\n+ 1 AssuranceErrorScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/error/AssuranceErrorScreenKt\n*L\n50#1:112,6\n50#1:144\n50#1:187\n50#1:118\n50#1:120,11\n56#1:150\n56#1:152,11\n56#1:180\n50#1:186\n50#1:119\n56#1:151\n96#1:182\n50#1:131,13\n56#1:163,13\n56#1:177,3\n50#1:183,3\n56#1:145,5\n56#1:176\n56#1:181\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: dc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0038a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0038a(Activity activity) {
            super(0);
            this.a = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m212invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m212invoke() {
            Activity activity = this.a;
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ f a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, int i) {
            super(2);
            this.a = fVar;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            a.a(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(f fVar, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(fVar, "assuranceConnectionError");
        Composer composerD = composer.D(1182168821);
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
                d.Y(1182168821, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.error.AssuranceErrorScreen (AssuranceErrorScreen.kt:48)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            lc.a aVar2 = lc.a.a;
            Modifier modifierP = o2.p(h.d(modifierF, aVar2.a(), (x1) null, 2, (Object) null), aVar2.b().b().getXLarge(), 0.0f, 2, (Object) null);
            composerD.N(733328855);
            e.a aVar3 = e.a;
            d0 d0VarK = p.k(aVar3.o(), false, composerD, 0);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar4 = g.y0;
            Function0 function0A = aVar4.a();
            Function3 function3B = w.b(modifierP);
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
            q3.b(composerA, d0VarK, aVar4.e());
            q3.b(composerA, dVar, aVar4.c());
            q3.b(composerA, tVar, aVar4.d());
            q3.b(composerA, h3Var, aVar4.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            v vVar = v.a;
            Modifier modifierA = v2.a(g3.f(aVar, 0.0f, 1, (Object) null), "errorView");
            i.f fVarR = i.a.r(aVar2.b().c().getMedium());
            composerD.N(-483455358);
            d0 d0VarA = b0.a(fVarR, aVar3.k(), composerD, 6);
            composerD.N(-1323940314);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            h3 h3Var2 = (h3) composerD.p(g1.s());
            Function0 function0A2 = aVar4.a();
            Function3 function3B2 = w.b(modifierA);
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
            q3.b(composerA2, d0VarA, aVar4.e());
            q3.b(composerA2, dVar2, aVar4.c());
            q3.b(composerA2, tVar2, aVar4.d());
            q3.b(composerA2, h3Var2, aVar4.h());
            composerD.y();
            function3B2.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            f0 f0Var = f0.a;
            cc.a.a(composerD, 0);
            String error = fVar.getError();
            i0.a aVar5 = i0.b;
            long jG = aVar5.g();
            l.a aVar6 = l.b;
            h0 h0VarD = aVar6.d();
            long jF = u3.w.f(24);
            k3.d0.a aVar7 = k3.d0.b;
            composer2 = composerD;
            y5.l(error, v2.a(g3.C(g3.h(aVar, 0.0f, 1, (Object) null), aVar3.e(), false, 2, (Object) null), "errorTitle"), 0L, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(jG, jF, aVar7.g(), (y) null, (z) null, h0VarD, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (j) null, (r3.l) null, 0L, (s) null, (g3.i0) null, (r3.h) null, (r3.f) null, (r3.e) null, 4194264, (DefaultConstructorMarker) null), composer2, 48, 0, 65532);
            y5.l(fVar.getDescription(), v2.a(g3.C(g3.h(aVar, 0.0f, 1, (Object) null), aVar3.e(), false, 2, (Object) null), "errorDescription"), 0L, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(aVar5.j(), u3.w.f(18), aVar7.f(), (y) null, (z) null, aVar6.d(), (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, j.h(j.b.c()), (r3.l) null, 0L, (s) null, (g3.i0) null, (r3.h) null, (r3.f) null, (r3.e) null, 4177880, (DefaultConstructorMarker) null), composer2, 48, 0, 65532);
            composer2.Z();
            composer2.l();
            composer2.Z();
            composer2.Z();
            b1.b0.h(new C0038a(bc.e.a((Context) composer2.p(AndroidCompositionLocals_androidKt.g()))), v2.a(vVar.k(aVar, aVar3.b()), "dismissButton"), false, (m) null, (b1.y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, dc.b.a.a(), composer2, 805306368, 508);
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
        d3VarF.a(new b(fVar, i));
    }
}
