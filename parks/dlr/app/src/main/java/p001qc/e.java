package p001qc;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.a6;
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
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import n3.a0;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.f;
import u3.k;
import u3.l;
import u3.q;
import u3.s;
import x2.d0;
import x3.d;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lqc/c;", "buttonState", "Lkotlin/Function0;", "", "onClick", "a", "(Landroidx/compose/ui/e;Lqc/c;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ProgressButtonKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,171:1\n25#2:172\n36#2:179\n460#2,13:202\n473#2,3:218\n1114#3,6:173\n1114#3,6:180\n154#4:186\n154#4:216\n154#4:217\n79#5,2:187\n81#5:215\n85#5:222\n75#6:189\n76#6,11:191\n89#6:221\n76#7:190\n*S KotlinDebug\n*F\n+ 1 ProgressButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ProgressButtonKt\n*L\n55#1:172\n63#1:179\n57#1:202,13\n57#1:218,3\n55#1:173,6\n63#1:180,6\n67#1:186\n74#1:216\n80#1:217\n57#1:187,2\n57#1:215\n57#1:222\n57#1:189\n57#1:191,11\n57#1:221\n57#1:190\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0) {
            super(0);
            this.l = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m237invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m237invoke() {
            this.l.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e l;
        final /* synthetic */ c p;
        final /* synthetic */ Function0<Unit> q;
        final /* synthetic */ int r;
        final /* synthetic */ int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.e eVar, c cVar, Function0<Unit> function0, int i, int i2) {
            super(2);
            this.l = eVar;
            this.p = cVar;
            this.q = function0;
            this.r = i;
            this.s = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            e.a(this.l, this.p, this.q, mVar, b3.a(this.r | 1), this.s);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@Nullable androidx.compose.ui.e eVar, @NotNull c cVar, @NotNull Function0<Unit> function0, @Nullable m mVar, int i, int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        androidx.compose.ui.e eVar3;
        m mVar2;
        Intrinsics.checkNotNullParameter(cVar, "buttonState");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        m mVarA = mVar.A(2011920267);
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
            i3 |= mVarA.changed(cVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i3 & 731) == 146 && mVarA.b()) {
            mVarA.n();
            eVar3 = eVar2;
            mVar2 = mVarA;
        } else {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(2011920267, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ProgressButton (ProgressButton.kt:49)");
            }
            mVarA.L(-492369756);
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.valueOf(cVar.getClickable()), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            mVarA.X();
            b2.e.c cVarI = b2.e.a.i();
            j.f fVarE = j.a.e();
            boolean zBooleanValue = ((Boolean) ((b2) objN).getValue()).booleanValue();
            mVarA.L(1157296644);
            boolean zChanged = mVarA.changed(function0);
            Object objN2 = mVarA.N();
            if (zChanged || objN2 == aVar.a()) {
                objN2 = new a(function0);
                mVarA.G(objN2);
            }
            mVarA.X();
            eVar3 = eVar4;
            androidx.compose.ui.e eVarA = x2.a(h.c(z.h(eVar4, zBooleanValue, (String) null, (g3.j) null, (Function0) objN2, 6, (Object) null), cVar.getBackgroundColor(), o0.h.d(x3.h.h(20))), "progressButton");
            mVarA.L(693286680);
            d0 d0VarB = c3.b(fVarE, cVarI, mVarA, 54);
            mVarA.L(-1323940314);
            d dVar = (d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            Function3 function3B = x2.w.b(eVarA);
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, dVar, aVar2.c());
            z4.b(mVarA2, tVar, aVar2.d());
            z4.b(mVarA2, j3Var, aVar2.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g3 g3Var = g3.a;
            mVarA.L(-1147832562);
            if (cVar instanceof c.d) {
                androidx.compose.ui.e eVarR = i3.r(x2.a(androidx.compose.ui.e.a, "progressIndicator"), x3.h.h(25));
                sc.a aVar3 = sc.a.a;
                a6.e(p2.r(eVarR, aVar3.b().b().getSmall(), aVar3.b().b().getXSmall(), 0.0f, aVar3.b().b().getXSmall(), 4, (Object) null), k0.d(4279923688L), x3.h.h(2), 0L, 0, mVarA, 438, 24);
            }
            mVarA.X();
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            sc.a aVar5 = sc.a.a;
            mVar2 = mVarA;
            oa.l(e3.h.a(cVar.getText(), mVarA, 0), x2.a(p2.n(aVar4, aVar5.b().b().getSmall()), "progressButtonText"), cVar.getForegroundColor(), 0L, (n3.z) null, (e0) null, n3.m.b.d(), 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(i0.b.k(), x3.w.i(aVar5.d().a().getSize().getMedium()), (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (u3.j) null, (l) null, 0L, (s) null, (o0) null, (u3.h) null, (f) null, (u3.e) null, 4194300, (DefaultConstructorMarker) null), mVar2, 48, 1572864, 65464);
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
        w3VarC.a(new b(eVar3, cVar, function0, i, i2));
    }
}
