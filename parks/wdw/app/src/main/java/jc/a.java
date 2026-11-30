package jc;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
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

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceHeader.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/common/AssuranceHeaderKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,58:1\n79#2,2:59\n81#2:87\n85#2:92\n75#3:61\n76#3,11:63\n89#3:91\n76#4:62\n460#5,13:74\n473#5,3:88\n*S KotlinDebug\n*F\n+ 1 AssuranceHeader.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/common/AssuranceHeaderKt\n*L\n38#1:59,2\n38#1:87\n38#1:92\n38#1:61\n38#1:63,11\n38#1:91\n38#1:62\n38#1:74,13\n38#1:88,3\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: jc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0055a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0055a(int i) {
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
        m mVar2;
        m mVarA = mVar.A(-2102871859);
        if (i == 0 && mVarA.b()) {
            mVarA.n();
            mVar2 = mVarA;
        } else {
            if (w.P()) {
                w.Y(-2102871859, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.common.AssuranceHeader (AssuranceHeader.kt:36)");
            }
            e.a aVar = e.a;
            e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            j.f fVarE = j.a.e();
            b2.e.a aVar2 = b2.e.a;
            b2.e.c cVarL = aVar2.l();
            mVarA.L(693286680);
            d0 d0VarB = c3.b(fVarE, cVarL, mVarA, 54);
            mVarA.L(-1323940314);
            d dVar = (d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            Function3 function3B = x2.w.b(eVarH);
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
            mVar2 = mVarA;
            oa.l(e3.h.a(hc.b.assurance_title, mVarA, 0), x2.a(i3.C(aVar, aVar2.e(), false, 2, (Object) null), "assuranceHeader"), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(i0.b.k(), x3.w.i(40), e0.b.e(), (z) null, (a0) null, n3.m.b.d(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, u3.j.h(u3.j.b.a()), (l) null, 0L, (s) null, (o0) null, (u3.h) null, (f) null, (u3.e) null, 4177880, (DefaultConstructorMarker) null), mVar2, 48, 0, 65532);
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
        w3VarC.a(new C0055a(i));
    }
}
