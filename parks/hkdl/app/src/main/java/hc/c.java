package hc;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.y5;
import g3.z2;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import k3.z;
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
import r3.f;
import r3.h;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import u2.d0;
import u2.w;
import u3.t;
import w2.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "text", "", "a", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinAuthErrorMessageContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinAuthErrorMessageContent.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinAuthErrorMessageContentKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,60:1\n74#2,7:61\n81#2:94\n85#2:99\n75#3:68\n76#3,11:70\n89#3:98\n76#4:69\n460#5,13:81\n473#5,3:95\n*S KotlinDebug\n*F\n+ 1 PinAuthErrorMessageContent.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/error/PinAuthErrorMessageContentKt\n*L\n39#1:61,7\n39#1:94\n39#1:99\n39#1:68\n39#1:70,11\n39#1:98\n39#1:69\n39#1:81,13\n39#1:95,3\n*E\n"})
public final class c {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, int i) {
            super(2);
            this.a = str;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            c.a(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(String str, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(str, "text");
        Composer composerD = composer.D(693481658);
        if ((i & 14) == 0) {
            i2 = i | (composerD.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerD.c()) {
            composerD.r();
            composer2 = composerD;
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(693481658, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.PinAuthErrorMessageContent (PinAuthErrorMessageContent.kt:37)");
            }
            i.f fVarE = i.a.e();
            y1.e.a aVar = y1.e.a;
            y1.e.c cVarL = aVar.l();
            composerD.N(693286680);
            Modifier.a aVar2 = Modifier.a;
            d0 d0VarB = b3.b(fVarE, cVarL, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar3 = g.y0;
            Function0 function0A = aVar3.a();
            Function3 function3B = w.b(aVar2);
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
            composer2 = composerD;
            y5.l(str, v2.a(o2.r(g3.C(g3.h(aVar2, 0.0f, 1, (Object) null), aVar.e(), false, 2, (Object) null), 0.0f, 0.0f, 0.0f, lc.a.a.b().b().getXSmall(), 7, (Object) null), "pinErrorContent"), 0L, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(i0.b.j(), u3.w.f(18), k3.d0.b.f(), (y) null, (z) null, l.b.d(), (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, j.h(j.b.f()), (r3.l) null, 0L, (s) null, (g3.i0) null, (h) null, (f) null, (r3.e) null, 4177880, (DefaultConstructorMarker) null), composer2, (i2 & 14) | 48, 0, 65532);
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
        d3VarF.a(new a(str, i));
    }
}
