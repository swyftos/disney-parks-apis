package hc;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import com.adobe.marketing.mobile.assurance.internal.f;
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

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/f;", "assuranceConnectionError", "Lkotlin/Function1;", "Lfc/a;", "Lkotlin/ParameterName;", "name", "action", "", "onAction", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinErrorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinErrorView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinErrorViewKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,75:1\n67#2,6:76\n73#2:108\n77#2:157\n75#3:82\n76#3,11:84\n75#3:114\n76#3,11:116\n89#3:144\n89#3:156\n76#4:83\n76#4:115\n460#5,13:95\n460#5,13:127\n473#5,3:141\n36#5:146\n473#5,3:153\n75#6,5:109\n80#6:140\n84#6:145\n1114#7,6:147\n*S KotlinDebug\n*F\n+ 1 PinErrorView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinErrorViewKt\n*L\n44#1:76,6\n44#1:108\n44#1:157\n44#1:82\n44#1:84,11\n50#1:114\n50#1:116,11\n50#1:144\n44#1:156\n44#1:83\n50#1:115\n44#1:95,13\n50#1:127,13\n50#1:141,3\n71#1:146\n44#1:153,3\n50#1:109,5\n50#1:140\n50#1:145\n71#1:147,6\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<fc.a, Unit> {
        final /* synthetic */ Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super fc.a, Unit> function1) {
            super(1);
            this.a = function1;
        }

        public final void a(fc.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "action");
            this.a.invoke(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((fc.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ f a;
        final /* synthetic */ Function1<fc.a, Unit> b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(f fVar, Function1<? super fc.a, Unit> function1, int i) {
            super(2);
            this.a = fVar;
            this.b = function1;
            this.c = i;
        }

        public final void a(Composer composer, int i) {
            e.a(this.a, this.b, composer, k2.a(this.c | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(f fVar, Function1<? super fc.a, Unit> function1, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(fVar, "assuranceConnectionError");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer composerD = composer.D(-394119839);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(fVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerD.c()) {
            composerD.r();
            composer2 = composerD;
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-394119839, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.PinErrorView (PinErrorView.kt:39)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            lc.a aVar2 = lc.a.a;
            Modifier modifierA = v2.a(h.d(modifierF, aVar2.a(), (x1) null, 2, (Object) null), "pinErrorView");
            composerD.N(733328855);
            y1.e.a aVar3 = y1.e.a;
            d0 d0VarK = p.k(aVar3.o(), false, composerD, 0);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar4 = g.y0;
            Function0 function0A = aVar4.a();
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
            q3.b(composerA, d0VarK, aVar4.e());
            q3.b(composerA, dVar, aVar4.c());
            q3.b(composerA, tVar, aVar4.d());
            q3.b(composerA, h3Var, aVar4.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            v vVar = v.a;
            Modifier modifierP = o2.p(g3.f(aVar, 0.0f, 1, (Object) null), aVar2.b().b().getXLarge(), 0.0f, 2, (Object) null);
            i.f fVarR = i.a.r(aVar2.b().c().getMedium());
            composerD.N(-483455358);
            d0 d0VarA = b0.a(fVarR, aVar3.k(), composerD, 6);
            composerD.N(-1323940314);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            h3 h3Var2 = (h3) composerD.p(g1.s());
            Function0 function0A2 = aVar4.a();
            Function3 function3B2 = w.b(modifierP);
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
            d.a(fVar.getError(), composerD, 0);
            c.a(fVar.getDescription(), composerD, 0);
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            Modifier modifierA2 = v2.a(o2.r(vVar.k(g3.h(aVar, 0.0f, 1, (Object) null), aVar3.d()), aVar2.b().b().getXxLarge(), 0.0f, aVar2.b().b().getXxLarge(), aVar2.b().b().getMedium(), 2, (Object) null), "pinErrorActionButtonRow");
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(function1);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new a(function1);
                composerD.I(objO);
            }
            composerD.Z();
            composer2 = composerD;
            hc.a.a(modifierA2, fVar, (Function1) objO, composer2, (i2 << 3) & 112, 0);
            composer2.Z();
            composer2.l();
            composer2.Z();
            composer2.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composer2.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new b(fVar, function1, i));
    }
}
