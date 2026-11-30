package kc;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.j0;
import c1.oa;
import com.adobe.marketing.mobile.assurance.internal.f;
import j3.g3;
import j3.o0;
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
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.l;
import u3.s;
import x2.d0;
import x3.d;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/f;", "assuranceConnectionError", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceErrorScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/error/AssuranceErrorScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,111:1\n67#2,6:112\n73#2:144\n77#2:187\n75#3:118\n76#3,11:120\n75#3:150\n76#3,11:152\n89#3:180\n89#3:186\n76#4:119\n76#4:151\n76#4:182\n460#5,13:131\n460#5,13:163\n473#5,3:177\n473#5,3:183\n75#6,5:145\n80#6:176\n84#6:181\n*S KotlinDebug\n*F\n+ 1 AssuranceErrorScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/error/AssuranceErrorScreenKt\n*L\n50#1:112,6\n50#1:144\n50#1:187\n50#1:118\n50#1:120,11\n56#1:150\n56#1:152,11\n56#1:180\n50#1:186\n50#1:119\n56#1:151\n96#1:182\n50#1:131,13\n56#1:163,13\n56#1:177,3\n50#1:183,3\n56#1:145,5\n56#1:176\n56#1:181\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: kc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0057a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0057a(Activity activity) {
            super(0);
            this.l = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m224invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m224invoke() {
            Activity activity = this.l;
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ f l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, int i) {
            super(2);
            this.l = fVar;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(this.l, mVar, b3.a(this.p | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull f fVar, @Nullable m mVar, int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(fVar, "assuranceConnectionError");
        m mVarA = mVar.A(1182168821);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(fVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && mVarA.b()) {
            mVarA.n();
            mVar2 = mVarA;
        } else {
            if (w.P()) {
                w.Y(1182168821, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.error.AssuranceErrorScreen (AssuranceErrorScreen.kt:48)");
            }
            e.a aVar = e.a;
            e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            sc.a aVar2 = sc.a.a;
            e eVarP = p2.p(h.d(eVarF, aVar2.a(), (x1) null, 2, (Object) null), aVar2.b().b().getXLarge(), 0.0f, 2, (Object) null);
            mVarA.L(733328855);
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarK = q.k(aVar3.o(), false, mVarA, 0);
            mVarA.L(-1323940314);
            d dVar = (d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar4 = g.k0;
            Function0 function0A = aVar4.a();
            Function3 function3B = x2.w.b(eVarP);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarK, aVar4.e());
            z4.b(mVarA2, dVar, aVar4.c());
            z4.b(mVarA2, tVar, aVar4.d());
            z4.b(mVarA2, j3Var, aVar4.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            e eVarA = x2.a(i3.f(aVar, 0.0f, 1, (Object) null), "errorView");
            j.f fVarR = j.a.r(aVar2.b().c().getMedium());
            mVarA.L(-483455358);
            d0 d0VarA = c0.a(fVarR, aVar3.k(), mVarA, 6);
            mVarA.L(-1323940314);
            d dVar2 = (d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            j3 j3Var2 = (j3) mVarA.l(g1.s());
            Function0 function0A2 = aVar4.a();
            Function3 function3B2 = x2.w.b(eVarA);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar4.e());
            z4.b(mVarA3, dVar2, aVar4.c());
            z4.b(mVarA3, tVar2, aVar4.d());
            z4.b(mVarA3, j3Var2, aVar4.h());
            mVarA.v();
            function3B2.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g0 g0Var = g0.a;
            jc.a.a(mVarA, 0);
            String error = fVar.getError();
            i0.a aVar5 = i0.b;
            long jH = aVar5.h();
            n3.m.a aVar6 = n3.m.b;
            n3.i0 i0VarD = aVar6.d();
            long jI = x3.w.i(24);
            e0.a aVar7 = e0.b;
            mVar2 = mVarA;
            oa.l(error, x2.a(i3.C(i3.h(aVar, 0.0f, 1, (Object) null), aVar3.e(), false, 2, (Object) null), "errorTitle"), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(jH, jI, aVar7.g(), (z) null, (a0) null, i0VarD, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (u3.j) null, (l) null, 0L, (s) null, (o0) null, (u3.h) null, (u3.f) null, (u3.e) null, 4194264, (DefaultConstructorMarker) null), mVar2, 48, 0, 65532);
            oa.l(fVar.getDescription(), x2.a(i3.C(i3.h(aVar, 0.0f, 1, (Object) null), aVar3.e(), false, 2, (Object) null), "errorDescription"), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(aVar5.k(), x3.w.i(18), aVar7.f(), (z) null, (a0) null, aVar6.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, u3.j.h(u3.j.b.c()), (l) null, 0L, (s) null, (o0) null, (u3.h) null, (u3.f) null, (u3.e) null, 4177880, (DefaultConstructorMarker) null), mVar2, 48, 0, 65532);
            mVar2.X();
            mVar2.i();
            mVar2.X();
            mVar2.X();
            j0.h(new C0057a(u8.e.a((Context) mVar2.l(AndroidCompositionLocals_androidKt.g()))), x2.a(wVar.h(aVar, aVar3.b()), "dismissButton"), false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, (s2) null, kc.b.a.a(), mVar2, 805306368, 508);
            mVar2.X();
            mVar2.i();
            mVar2.X();
            mVar2.X();
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(fVar, i));
    }
}
