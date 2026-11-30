package kotlin;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.v2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import c0.w0;
import fc.PinScreenState;
import java.util.List;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: renamed from: gc.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lk1/n3;", "Lfc/c;", "pinScreenState", "Lkotlin/Function1;", "Lfc/a;", "Lkotlin/ParameterName;", "name", "action", "", "onAction", "a", "(Lk1/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nDialPadView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialPadView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,97:1\n76#2:98\n76#2:107\n76#2:136\n174#3:99\n67#4,6:100\n73#4:132\n77#4:206\n75#5:106\n76#5,11:108\n75#5:135\n76#5,11:137\n89#5:193\n89#5:205\n460#6,13:119\n460#6,13:148\n36#6:162\n36#6:169\n36#6:176\n36#6:183\n473#6,3:190\n36#6:195\n473#6,3:202\n78#7,2:133\n80#7:161\n84#7:194\n1114#8,6:163\n1114#8,6:170\n1114#8,6:177\n1114#8,6:184\n1114#8,6:196\n*S KotlinDebug\n*F\n+ 1 DialPadView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadViewKt\n*L\n58#1:98\n60#1:107\n72#1:136\n65#1:99\n60#1:100,6\n60#1:132\n60#1:206\n60#1:106\n60#1:108,11\n72#1:135\n72#1:137,11\n72#1:193\n60#1:205\n60#1:119,13\n72#1:148,13\n80#1:162\n81#1:169\n82#1:176\n83#1:183\n72#1:190,3\n93#1:195\n60#1:202,3\n72#1:133,2\n72#1:161\n72#1:194\n80#1:163,6\n81#1:170,6\n82#1:177,6\n83#1:184,6\n93#1:196,6\n*E\n"})
public final class n3 {

    /* JADX INFO: renamed from: gc.e$a */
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

    /* JADX INFO: renamed from: gc.e$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function1<fc.a, Unit> {
        final /* synthetic */ Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super fc.a, Unit> function1) {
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

    /* JADX INFO: renamed from: gc.e$c */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function1<fc.a, Unit> {
        final /* synthetic */ Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super fc.a, Unit> function1) {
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

    /* JADX INFO: renamed from: gc.e$d */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function1<fc.a, Unit> {
        final /* synthetic */ Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super fc.a, Unit> function1) {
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

    /* JADX INFO: renamed from: gc.e$e */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function1<fc.a, Unit> {
        final /* synthetic */ Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super fc.a, Unit> function1) {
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

    /* JADX INFO: renamed from: gc.e$f */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class f extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ k1.n3<PinScreenState> a;
        final /* synthetic */ Function1<fc.a, Unit> b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(k1.n3<PinScreenState> n3Var, Function1<? super fc.a, Unit> function1, int i) {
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

    public static final void a(k1.n3<PinScreenState> n3Var, Function1<? super fc.a, Unit> function1, Composer composer, int i) {
        int i2;
        Composer composer2;
        k1.n3<PinScreenState> n3Var2 = n3Var;
        Intrinsics.checkNotNullParameter(n3Var2, "pinScreenState");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer composerD = composer.D(-1031054516);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(n3Var2) ? 4 : 2) | i;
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
                androidx.compose.runtime.d.Y(-1031054516, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadView (DialPadView.kt:51)");
            }
            v2 v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
            int i3 = ((Configuration) composerD.p(AndroidCompositionLocals_androidKt.f())).screenWidthDp;
            Modifier.a aVar = Modifier.a;
            Modifier modifierI = androidx.compose.foundation.k2.i(g3.y(g3.d(aVar, 0.0f, 1, (Object) null), 0.0f, h.h(Math.min(600.0f, i3)), 1, (Object) null), v2VarD, false, (w0) null, false, 14, (Object) null);
            lc.a aVar2 = lc.a.a;
            Modifier modifierA = androidx.compose.ui.platform.v2.a(o2.p(androidx.compose.foundation.h.d(modifierI, aVar2.a(), (x1) null, 2, (Object) null), aVar2.b().b().getXxLarge(), 0.0f, 2, (Object) null), "dialPadView");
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
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            i.f fVarR = i.a.r(aVar2.b().c().getMedium());
            y1.e.b bVarG = aVar3.g();
            composerD.N(-483455358);
            d0 d0VarA = b0.a(fVarR, bVarG, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            h3 h3Var2 = (h3) composerD.p(g1.s());
            Function0 function0A2 = aVar4.a();
            Function3 function3B2 = w.b(modifierF);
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
            cc.b.a(b3.h.a(ac.b.B, composerD, 0), composerD, 0);
            kotlin.f.b(((PinScreenState) n3Var.getValue()).getPin(), composerD, 0);
            List listListOf = CollectionsKt.listOf(new String[]{"1", "2", "3"});
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(function1);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new a(function1);
                composerD.I(objO);
            }
            composerD.Z();
            g.a(listListOf, (Function1) objO, composerD, 6);
            List listListOf2 = CollectionsKt.listOf(new String[]{"4", "5", "6"});
            composerD.N(1157296644);
            boolean zChanged2 = composerD.changed(function1);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new b(function1);
                composerD.I(objO2);
            }
            composerD.Z();
            g.a(listListOf2, (Function1) objO2, composerD, 6);
            List listListOf3 = CollectionsKt.listOf(new String[]{"7", "8", "9"});
            composerD.N(1157296644);
            boolean zChanged3 = composerD.changed(function1);
            Object objO3 = composerD.O();
            if (zChanged3 || objO3 == Composer.a.a()) {
                objO3 = new c(function1);
                composerD.I(objO3);
            }
            composerD.Z();
            g.a(listListOf3, (Function1) objO3, composerD, 6);
            composerD.N(1157296644);
            boolean zChanged4 = composerD.changed(function1);
            Object objO4 = composerD.O();
            if (zChanged4 || objO4 == Composer.a.a()) {
                objO4 = new d(function1);
                composerD.I(objO4);
            }
            composerD.Z();
            Function1.a((Function1) objO4, composerD, 0);
            j3.a(g3.i(aVar, aVar2.b().c().getXLarge()), composerD, 6);
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            Modifier modifierR = o2.r(vVar.k(g3.h(aVar, 0.0f, 1, (Object) null), aVar3.d()), 0.0f, 0.0f, 0.0f, aVar2.b().b().getMedium(), 7, (Object) null);
            composerD.N(1157296644);
            boolean zChanged5 = composerD.changed(function1);
            Object objO5 = composerD.O();
            if (zChanged5 || objO5 == Composer.a.a()) {
                objO5 = new e(function1);
                composerD.I(objO5);
            }
            composerD.Z();
            composer2 = composerD;
            n3Var2 = n3Var;
            kotlin.a.a(modifierR, n3Var2, (Function1) objO5, composer2, (i2 << 3) & 112, 0);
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
        d3VarF.a(new f(n3Var2, function1, i));
    }
}
