package p001qc;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.oa;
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
import n1.h;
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
import u3.q;
import u3.s;
import x2.d0;
import x3.d;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectErrorPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectErrorPanel.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectErrorPanelKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,86:1\n75#2,6:87\n81#2:119\n85#2:163\n75#3:93\n76#3,11:95\n75#3:127\n76#3,11:129\n89#3:157\n89#3:162\n76#4:94\n76#4:128\n460#5,13:106\n460#5,13:140\n473#5,3:154\n473#5,3:159\n73#6,7:120\n80#6:153\n84#6:158\n*S KotlinDebug\n*F\n+ 1 QuickConnectErrorPanel.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectErrorPanelKt\n*L\n41#1:87,6\n41#1:119\n41#1:163\n41#1:93\n41#1:95,11\n42#1:127\n42#1:129,11\n42#1:157\n41#1:162\n41#1:94\n42#1:128\n41#1:106,13\n42#1:140,13\n42#1:154,3\n41#1:159,3\n42#1:120,7\n42#1:153\n42#1:158\n*E\n"})
public final class f {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.f l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.adobe.marketing.mobile.assurance.internal.f fVar, int i) {
            super(2);
            this.l = fVar;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            f.a(this.l, mVar, b3.a(this.p | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull com.adobe.marketing.mobile.assurance.internal.f fVar, @Nullable m mVar, int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(fVar, "error");
        m mVarA = mVar.A(-1164468386);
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
                w.Y(-1164468386, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectErrorPanel (QuickConnectErrorPanel.kt:38)");
            }
            e.a aVar = e.a;
            e eVarA = x2.a(aVar, "connectionErrorPanel");
            mVarA.L(693286680);
            j jVar = j.a;
            j.e eVarJ = jVar.j();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(eVarJ, aVar2.l(), mVarA, 0);
            mVarA.L(-1323940314);
            d dVar = (d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            Function3 function3B = x2.w.b(eVarA);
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, dVar, aVar3.c());
            z4.b(mVarA2, tVar, aVar3.d());
            z4.b(mVarA2, j3Var, aVar3.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g3 g3Var = g3.a;
            mVarA.L(-483455358);
            d0 d0VarA = c0.a(jVar.k(), aVar2.k(), mVarA, 0);
            mVarA.L(-1323940314);
            d dVar2 = (d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            j3 j3Var2 = (j3) mVarA.l(g1.s());
            Function0 function0A2 = aVar3.a();
            Function3 function3B2 = x2.w.b(aVar);
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, dVar2, aVar3.c());
            z4.b(mVarA3, tVar2, aVar3.d());
            z4.b(mVarA3, j3Var2, aVar3.h());
            mVarA.v();
            function3B2.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g0 g0Var = g0.a;
            e eVarB = g0Var.b(i3.h(aVar, 0.0f, 1, (Object) null), aVar2.g());
            sc.a aVar4 = sc.a.a;
            e eVarA2 = x2.a(p2.r(eVarB, 0.0f, aVar4.b().b().getSmall(), 0.0f, aVar4.b().b().getXSmall(), 5, (Object) null), "connectionErrorText");
            mVar2 = mVarA;
            String error = fVar.getError();
            i0.a aVar5 = i0.b;
            long jK = aVar5.k();
            n3.m.a aVar6 = n3.m.b;
            n3.i0 i0VarD = aVar6.d();
            u3.j.a aVar7 = u3.j.b;
            oa.l(error, eVarA2, jK, 0L, (z) null, (e0) null, i0VarD, 0L, (k) null, u3.j.h(aVar7.a()), 0L, 0, false, 0, 0, (Function1) null, new j3.g3(aVar5.k(), x3.w.i(aVar4.d().a().getSize().getLarge()), e0.b.g(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (u3.j) null, (l) null, 0L, (s) null, (o0) null, (u3.h) null, (u3.f) null, (u3.e) null, 4194296, (DefaultConstructorMarker) null), mVar2, 384, 1572864, 64952);
            e eVarA3 = x2.a(p2.r(g0Var.b(i3.h(aVar, 0.0f, 1, (Object) null), aVar2.g()), 0.0f, aVar4.b().b().getSmall(), 0.0f, aVar4.b().b().getXSmall(), 5, (Object) null), "connectionErrorDescription");
            oa.l(fVar.getDescription(), eVarA3, aVar5.k(), 0L, (z) null, (e0) null, aVar6.d(), 0L, (k) null, u3.j.h(aVar7.f()), 0L, 0, false, 0, 0, (Function1) null, new j3.g3(aVar5.k(), x3.w.i(aVar4.d().a().getSize().getLarge()), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (u3.j) null, (l) null, 0L, (s) null, (o0) null, (u3.h) null, (u3.f) null, (u3.e) null, 4194300, (DefaultConstructorMarker) null), mVar2, 384, 1572864, 64952);
            mVar2.X();
            mVar2.i();
            mVar2.X();
            mVar2.X();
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
        w3VarC.a(new a(fVar, i));
    }
}
