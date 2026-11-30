package pc;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.a6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.d;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinConnectingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinConnectingView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/loading/PinConnectingViewKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,58:1\n67#2,6:59\n73#2:91\n77#2:132\n75#3:65\n76#3,11:67\n75#3:94\n76#3,11:96\n89#3:126\n89#3:131\n76#4:66\n76#4:95\n460#5,13:78\n460#5,13:107\n473#5,3:123\n473#5,3:128\n78#6,2:92\n80#6:120\n84#6:127\n154#7:121\n154#7:122\n*S KotlinDebug\n*F\n+ 1 PinConnectingView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/loading/PinConnectingViewKt\n*L\n38#1:59,6\n38#1:91\n38#1:132\n38#1:65\n38#1:67,11\n44#1:94\n44#1:96,11\n44#1:126\n38#1:131\n38#1:66\n44#1:95\n38#1:78,13\n44#1:107,13\n44#1:123,3\n38#1:128,3\n44#1:92,2\n44#1:120\n44#1:127\n51#1:121\n53#1:122\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: pc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0074a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0074a(int i) {
            super(2);
            this.l = i;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(mVar, b3.a(this.l | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@Nullable m mVar, int i) {
        m mVarA = mVar.A(2121044911);
        if (i == 0 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(2121044911, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.loading.PinConnectingView (PinConnectingView.kt:36)");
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
            e eVarA = x2.a(i3.f(aVar, 0.0f, 1, (Object) null), "pinConnectingView");
            j.f fVarR = j.a.r(aVar2.b().c().getMedium());
            b2.e.b bVarG = aVar3.g();
            mVarA.L(-483455358);
            d0 d0VarA = c0.a(fVarR, bVarG, mVarA, 54);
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
            a6.e(x2.a(i3.w(aVar, x3.h.h(64)), "pinConnectingLoadingIndicator"), i0.b.g(), x3.h.h(6), 0L, 0, mVarA, 438, 24);
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new C0074a(i));
    }
}
