package p000jc;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.b0;
import b1.x;
import b1.y;
import e0.m;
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
import u3.h;
import u3.t;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcc/c;", "quickConnectState", "Lkotlin/Function1;", "Ljc/g;", "", "onAction", "a", "(Lcc/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nActionButtonRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ActionButtonRowKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,103:1\n79#2,2:104\n81#2:132\n85#2:158\n75#3:106\n76#3,11:108\n89#3:157\n76#4:107\n460#5,13:119\n36#5:137\n50#5:146\n49#5:147\n473#5,3:154\n154#6:133\n154#6:134\n154#6:135\n154#6:136\n154#6:144\n154#6:145\n1114#7,6:138\n1114#7,6:148\n*S KotlinDebug\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ActionButtonRowKt\n*L\n49#1:104,2\n49#1:132\n49#1:158\n49#1:106\n49#1:108,11\n49#1:157\n49#1:107\n49#1:119,13\n67#1:137\n93#1:146\n93#1:147\n49#1:154,3\n63#1:133\n64#1:134\n70#1:135\n71#1:136\n90#1:144\n91#1:145\n67#1:138,6\n93#1:148,6\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: jc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0058a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<g, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0058a(Function1<? super g, Unit> function1) {
            super(0);
            this.a = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m223invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m223invoke() {
            this.a.invoke(g.a.a);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ p000jc.c a;
        final /* synthetic */ Function1<g, Unit> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(p000jc.c cVar, Function1<? super g, Unit> function1) {
            super(0);
            this.a = cVar;
            this.b = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m224invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m224invoke() {
            this.b.invoke(this.a instanceof jc.c.b ? g.b.a : g.c.a);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ cc.c a;
        final /* synthetic */ Function1<g, Unit> b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(cc.c cVar, Function1<? super g, Unit> function1, int i) {
            super(2);
            this.a = cVar;
            this.b = function1;
            this.c = i;
        }

        public final void a(Composer composer, int i) {
            a.a(this.a, this.b, composer, k2.a(this.c | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(cc.c cVar, Function1<? super g, Unit> function1, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(cVar, "quickConnectState");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer composerD = composer.D(284006471);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(cVar) ? 4 : 2) | i;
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
                d.Y(284006471, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ActionButtonRow (ActionButtonRow.kt:43)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            lc.a aVar2 = lc.a.a;
            Modifier modifierO = o2.o(modifierH, aVar2.b().b().getSmall(), aVar2.b().b().getMedium());
            i.f fVarI = i.a.i();
            e.c cVarI = e.a.i();
            composerD.N(693286680);
            d0 d0VarB = b3.b(fVarI, cVarI, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar3 = g.y0;
            Function0 function0A = aVar3.a();
            Function3 function3B = w.b(modifierO);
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
            Modifier modifierA = v2.a(g3.a(aVar, h.h(aVar2.b().a().getWidth().getMedium()), h.h(aVar2.b().a().getHeight().getMedium())), "cancelButton");
            float fH = h.h(2);
            i0.a aVar4 = i0.b;
            androidx.compose.foundation.t tVarA = u.a(fH, aVar4.j());
            n0.g gVarD = n0.h.d(h.h(20));
            b1.w wVarH = x.a.h(aVar4.h(), aVar4.j(), 0L, composerD, (x.l << 9) | 54, 4);
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(function1);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new C0058a(function1);
                composerD.I(objO);
            }
            composerD.Z();
            b0.g((Function0) objO, modifierA, false, (m) null, (y) null, gVarD, tVarA, wVarH, (r2) null, d.a.a(), composerD, 806879232, 284);
            p000jc.c cVarA = p000jc.c.INSTANCE.a(cVar);
            Modifier modifierA2 = g3.a(aVar, h.h(aVar2.b().a().getWidth().getMedium()), h.h(aVar2.b().a().getHeight().getMedium()));
            composerD.N(511388516);
            boolean zChanged2 = composerD.changed(cVarA) | composerD.changed(function1);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new b(cVarA, function1);
                composerD.I(objO2);
            }
            composerD.Z();
            e.a(modifierA2, cVarA, (Function0) objO2, composerD, 0, 0);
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
        d3VarF.a(new c(cVar, function1, i));
    }
}
