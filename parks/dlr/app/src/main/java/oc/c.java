package oc;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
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
import u3.f;
import u3.k;
import u3.l;
import u3.q;
import u3.s;
import x2.d0;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "text", "", "a", "(Ljava/lang/String;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinAuthErrorMessageContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinAuthErrorMessageContent.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinAuthErrorMessageContentKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,60:1\n74#2,7:61\n81#2:94\n85#2:99\n75#3:68\n76#3,11:70\n89#3:98\n76#4:69\n460#5,13:81\n473#5,3:95\n*S KotlinDebug\n*F\n+ 1 PinAuthErrorMessageContent.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinAuthErrorMessageContentKt\n*L\n39#1:61,7\n39#1:94\n39#1:99\n39#1:68\n39#1:70,11\n39#1:98\n39#1:69\n39#1:81,13\n39#1:95,3\n*E\n"})
public final class c {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ String l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, int i) {
            super(2);
            this.l = str;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            c.a(this.l, mVar, b3.a(this.p | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull String str, @Nullable m mVar, int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(str, "text");
        m mVarA = mVar.A(693481658);
        if ((i & 14) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && mVarA.b()) {
            mVarA.n();
            mVar2 = mVarA;
        } else {
            if (w.P()) {
                w.Y(693481658, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.PinAuthErrorMessageContent (PinAuthErrorMessageContent.kt:37)");
            }
            j.f fVarE = j.a.e();
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarL = aVar.l();
            mVarA.L(693286680);
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            d0 d0VarB = c3.b(fVarE, cVarL, mVarA, 54);
            mVarA.L(-1323940314);
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            Function3 function3B = x2.w.b(aVar2);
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
            oa.l(str, x2.a(p2.r(i3.C(i3.h(aVar2, 0.0f, 1, (Object) null), aVar.e(), false, 2, (Object) null), 0.0f, 0.0f, 0.0f, sc.a.a.b().b().getXSmall(), 7, (Object) null), "pinErrorContent"), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(i0.b.k(), x3.w.i(18), e0.b.f(), (z) null, (a0) null, n3.m.b.d(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, u3.j.h(u3.j.b.f()), (l) null, 0L, (s) null, (o0) null, (u3.h) null, (f) null, (u3.e) null, 4177880, (DefaultConstructorMarker) null), mVar2, (i2 & 14) | 48, 0, 65532);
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
        w3VarC.a(new a(str, i));
    }
}
