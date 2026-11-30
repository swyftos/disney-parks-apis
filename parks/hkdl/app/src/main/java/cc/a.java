package cc;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.y5;
import b3.h;
import g3.z2;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.f;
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
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceHeader.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/common/AssuranceHeaderKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,58:1\n79#2,2:59\n81#2:87\n85#2:92\n75#3:61\n76#3,11:63\n89#3:91\n76#4:62\n460#5,13:74\n473#5,3:88\n*S KotlinDebug\n*F\n+ 1 AssuranceHeader.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/common/AssuranceHeaderKt\n*L\n38#1:59,2\n38#1:87\n38#1:92\n38#1:61\n38#1:63,11\n38#1:91\n38#1:62\n38#1:74,13\n38#1:88,3\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: cc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0022a extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0022a(int i) {
            super(2);
            this.a = i;
        }

        public final void a(Composer composer, int i) {
            a.a(composer, k2.a(this.a | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(Composer composer, int i) {
        Composer composer2;
        Composer composerD = composer.D(-2102871859);
        if (i == 0 && composerD.c()) {
            composerD.r();
            composer2 = composerD;
        } else {
            if (d.P()) {
                d.Y(-2102871859, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.common.AssuranceHeader (AssuranceHeader.kt:36)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            i.f fVarE = i.a.e();
            e.a aVar2 = e.a;
            e.c cVarL = aVar2.l();
            composerD.N(693286680);
            d0 d0VarB = b3.b(fVarE, cVarL, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar3 = g.y0;
            Function0 function0A = aVar3.a();
            Function3 function3B = w.b(modifierH);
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
            composer2 = composerD;
            y5.l(h.a(ac.b.a, composerD, 0), v2.a(g3.C(aVar, aVar2.e(), false, 2, (Object) null), "assuranceHeader"), 0L, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(i0.b.j(), u3.w.f(40), k3.d0.b.e(), (y) null, (z) null, l.b.d(), (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, j.h(j.b.a()), (r3.l) null, 0L, (s) null, (g3.i0) null, (r3.h) null, (f) null, (r3.e) null, 4177880, (DefaultConstructorMarker) null), composer2, 48, 0, 65532);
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
        d3VarF.a(new C0022a(i));
    }
}
