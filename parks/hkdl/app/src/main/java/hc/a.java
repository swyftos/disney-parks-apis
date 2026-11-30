package hc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.b0;
import b1.y;
import com.adobe.marketing.mobile.assurance.internal.f;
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
import u3.t;
import w2.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aF\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "Lkotlin/Function1;", "Lfc/a;", "Lkotlin/ParameterName;", "name", "action", "", "onAction", "a", "(Landroidx/compose/ui/Modifier;Lcom/adobe/marketing/mobile/assurance/internal/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nActionButtonRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/ActionButtonRowKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,77:1\n76#2:78\n76#2:85\n76#3,5:79\n81#3:110\n85#3:122\n75#4:84\n76#4,11:86\n89#4:121\n460#5,13:97\n36#5:111\n473#5,3:118\n1114#6,6:112\n*S KotlinDebug\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/ActionButtonRowKt\n*L\n46#1:78\n48#1:85\n48#1:79,5\n48#1:110\n48#1:122\n48#1:84\n48#1:86,11\n48#1:121\n48#1:97,13\n66#1:111\n48#1:118,3\n66#1:112,6\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: hc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0049a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<fc.a, Unit> a;
        final /* synthetic */ Activity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0049a(Function1<? super fc.a, Unit> function1, Activity activity) {
            super(0);
            this.a = function1;
            this.b = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m221invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m221invoke() {
            this.a.invoke(fc.a.C0043a.a);
            this.b.finish();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super fc.a, Unit> function1) {
            super(0);
            this.a = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m222invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m222invoke() {
            this.a.invoke(fc.a.e.a);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;
        final /* synthetic */ f b;
        final /* synthetic */ Function1<fc.a, Unit> c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Modifier modifier, f fVar, Function1<? super fc.a, Unit> function1, int i, int i2) {
            super(2);
            this.a = modifier;
            this.b = fVar;
            this.c = function1;
            this.d = i;
            this.e = i2;
        }

        public final void a(Composer composer, int i) {
            a.a(this.a, this.b, this.c, composer, k2.a(this.d | 1), this.e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;
        final /* synthetic */ f b;
        final /* synthetic */ Function1<fc.a, Unit> c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Modifier modifier, f fVar, Function1<? super fc.a, Unit> function1, int i, int i2) {
            super(2);
            this.a = modifier;
            this.b = fVar;
            this.c = function1;
            this.d = i;
            this.e = i2;
        }

        public final void a(Composer composer, int i) {
            a.a(this.a, this.b, this.c, composer, k2.a(this.d | 1), this.e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(Modifier modifier, f fVar, Function1<? super fc.a, Unit> function1, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        f fVar2;
        Function1<? super fc.a, Unit> function2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer composerD = composer.D(-787762350);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerD.changed(fVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i3 & 731) == 146 && composerD.c()) {
            composerD.r();
            fVar2 = fVar;
            function2 = function1;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-787762350, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.ActionButtonRow (ActionButtonRow.kt:40)");
            }
            Activity activityA = bc.e.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g()));
            if (activityA == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3 d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                }
                d3VarF.a(new d(modifier4, fVar, function1, i, i2));
                return;
            }
            Modifier modifier5 = modifier4;
            fVar2 = fVar;
            function2 = function1;
            i.f fVarH = i.a.h();
            composerD.N(693286680);
            d0 d0VarB = b3.b(fVarH, y1.e.a.l(), composerD, 6);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar = g.y0;
            Function0 function0A = aVar.a();
            Function3 function3B = w.b(modifier5);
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
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, dVar, aVar.c());
            q3.b(composerA, tVar, aVar.d());
            q3.b(composerA, h3Var, aVar.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierA = v2.a(aVar2, "pinErrorCancelButton");
            C0049a c0049a = new C0049a(function2, activityA);
            hc.b bVar = hc.b.a;
            b0.h(c0049a, modifierA, false, (m) null, (y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, bVar.a(), composerD, 805306416, 508);
            composerD.N(-1273821308);
            if (fVar2 != null && fVar2.isRetryable) {
                Modifier modifierA2 = v2.a(aVar2, "pinErrorRetryButton");
                composerD.N(1157296644);
                boolean zChanged = composerD.changed(function2);
                Object objO = composerD.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new b(function2);
                    composerD.I(objO);
                }
                composerD.Z();
                b0.h((Function0) objO, modifierA2, false, (m) null, (y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, bVar.b(), composerD, 805306416, 508);
            }
            composerD.Z();
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
        }
        d3 d3VarF2 = composerD.F();
        if (d3VarF2 == null) {
            return;
        }
        d3VarF2.a(new c(modifier3, fVar2, function2, i, i2));
    }
}
