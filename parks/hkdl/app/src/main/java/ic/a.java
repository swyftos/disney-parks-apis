package ic;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import u2.w;
import u3.t;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinConnectingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinConnectingView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/loading/PinConnectingViewKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,58:1\n67#2,6:59\n73#2:91\n77#2:132\n75#3:65\n76#3,11:67\n75#3:94\n76#3,11:96\n89#3:126\n89#3:131\n76#4:66\n76#4:95\n460#5,13:78\n460#5,13:107\n473#5,3:123\n473#5,3:128\n78#6,2:92\n80#6:120\n84#6:127\n154#7:121\n154#7:122\n*S KotlinDebug\n*F\n+ 1 PinConnectingView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/loading/PinConnectingViewKt\n*L\n38#1:59,6\n38#1:91\n38#1:132\n38#1:65\n38#1:67,11\n44#1:94\n44#1:96,11\n44#1:126\n38#1:131\n38#1:66\n44#1:95\n38#1:78,13\n44#1:107,13\n44#1:123,3\n38#1:128,3\n44#1:92,2\n44#1:120\n44#1:127\n51#1:121\n53#1:122\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: ic.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0055a extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0055a(int i) {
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
        Composer composerD = composer.D(2121044911);
        if (i == 0 && composerD.c()) {
            composerD.r();
        } else {
            if (d.P()) {
                d.Y(2121044911, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.loading.PinConnectingView (PinConnectingView.kt:36)");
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
            Modifier modifierA = v2.a(g3.f(aVar, 0.0f, 1, (Object) null), "pinConnectingView");
            i.f fVarR = i.a.r(aVar2.b().c().getMedium());
            e.b bVarG = aVar3.g();
            composerD.N(-483455358);
            d0 d0VarA = b0.a(fVarR, bVarG, composerD, 54);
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
            b1.f3.e(v2.a(g3.w(aVar, u3.h.h(64)), "pinConnectingLoadingIndicator"), i0.b.f(), u3.h.h(6), 0L, 0, composerD, 438, 24);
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
        d3VarF.a(new C0055a(i));
    }
}
