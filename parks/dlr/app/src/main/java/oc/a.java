package oc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.e0;
import c1.g0;
import c1.j0;
import com.adobe.marketing.mobile.assurance.internal.f;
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
import n1.h;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aF\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "Lkotlin/Function1;", "Lmc/a;", "Lkotlin/ParameterName;", "name", "action", "", "onAction", "a", "(Landroidx/compose/ui/e;Lcom/adobe/marketing/mobile/assurance/internal/f;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nActionButtonRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/ActionButtonRowKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,77:1\n76#2:78\n76#2:85\n76#3,5:79\n81#3:110\n85#3:122\n75#4:84\n76#4,11:86\n89#4:121\n460#5,13:97\n36#5:111\n473#5,3:118\n1114#6,6:112\n*S KotlinDebug\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/ActionButtonRowKt\n*L\n46#1:78\n48#1:85\n48#1:79,5\n48#1:110\n48#1:122\n48#1:84\n48#1:86,11\n48#1:121\n48#1:97,13\n66#1:111\n48#1:118,3\n66#1:112,6\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: oc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0068a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;
        final /* synthetic */ Activity p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0068a(Function1<? super mc.a, Unit> function1, Activity activity) {
            super(0);
            this.l = function1;
            this.p = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m233invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m233invoke() {
            this.l.invoke(mc.a.C0062a.a);
            this.p.finish();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super mc.a, Unit> function1) {
            super(0);
            this.l = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m234invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m234invoke() {
            this.l.invoke(mc.a.e.a);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e l;
        final /* synthetic */ f p;
        final /* synthetic */ Function1<mc.a, Unit> q;
        final /* synthetic */ int r;
        final /* synthetic */ int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.ui.e eVar, f fVar, Function1<? super mc.a, Unit> function1, int i, int i2) {
            super(2);
            this.l = eVar;
            this.p = fVar;
            this.q = function1;
            this.r = i;
            this.s = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(this.l, this.p, this.q, mVar, b3.a(this.r | 1), this.s);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e l;
        final /* synthetic */ f p;
        final /* synthetic */ Function1<mc.a, Unit> q;
        final /* synthetic */ int r;
        final /* synthetic */ int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(androidx.compose.ui.e eVar, f fVar, Function1<? super mc.a, Unit> function1, int i, int i2) {
            super(2);
            this.l = eVar;
            this.p = fVar;
            this.q = function1;
            this.r = i;
            this.s = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(this.l, this.p, this.q, mVar, b3.a(this.r | 1), this.s);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@Nullable androidx.compose.ui.e eVar, @Nullable f fVar, @NotNull Function1<? super mc.a, Unit> function1, @Nullable m mVar, int i, int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        f fVar2;
        Function1<? super mc.a, Unit> function2;
        androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(function1, "onAction");
        m mVarA = mVar.A(-787762350);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 14) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= mVarA.changed(fVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i3 & 731) == 146 && mVarA.b()) {
            mVarA.n();
            fVar2 = fVar;
            function2 = function1;
            eVar3 = eVar2;
        } else {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-787762350, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.ActionButtonRow (ActionButtonRow.kt:40)");
            }
            Activity activityA = u8.e.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()));
            if (activityA == null) {
                if (w.P()) {
                    w.X();
                }
                w3 w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                }
                w3VarC.a(new d(eVar4, fVar, function1, i, i2));
                return;
            }
            androidx.compose.ui.e eVar5 = eVar4;
            fVar2 = fVar;
            function2 = function1;
            j.f fVarH = j.a.h();
            mVarA.L(693286680);
            d0 d0VarB = c3.b(fVarH, b2.e.a.l(), mVarA, 6);
            mVarA.L(-1323940314);
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            Function3 function3B = x2.w.b(eVar5);
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, dVar, aVar.c());
            z4.b(mVarA2, tVar, aVar.d());
            z4.b(mVarA2, j3Var, aVar.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g3 g3Var = g3.a;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(aVar2, "pinErrorCancelButton");
            C0068a c0068a = new C0068a(function2, activityA);
            oc.b bVar = oc.b.a;
            j0.h(c0068a, eVarA, false, (f0.m) null, (g0) null, (x1) null, (androidx.compose.foundation.t) null, (e0) null, (s2) null, bVar.a(), mVarA, 805306416, 508);
            mVarA.L(-1273821308);
            if (fVar2 != null && fVar2.isRetryable) {
                androidx.compose.ui.e eVarA2 = x2.a(aVar2, "pinErrorRetryButton");
                mVarA.L(1157296644);
                boolean zChanged = mVarA.changed(function2);
                Object objN = mVarA.N();
                if (zChanged || objN == m.a.a()) {
                    objN = new b(function2);
                    mVarA.G(objN);
                }
                mVarA.X();
                j0.h((Function0) objN, eVarA2, false, (f0.m) null, (g0) null, (x1) null, (androidx.compose.foundation.t) null, (e0) null, (s2) null, bVar.b(), mVarA, 805306416, 508);
            }
            mVarA.X();
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 == null) {
            return;
        }
        w3VarC2.a(new c(eVar3, fVar2, function2, i, i2));
    }
}
