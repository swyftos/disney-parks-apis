package p000jc;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.y5;
import d3.j;
import g3.z2;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import k3.l;
import k3.y;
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
import r3.k;
import r3.q;
import r3.s;
import u2.w;
import u3.t;
import w2.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljc/c;", "buttonState", "Lkotlin/Function0;", "", "onClick", "a", "(Landroidx/compose/ui/Modifier;Ljc/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ProgressButtonKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,171:1\n25#2:172\n36#2:179\n460#2,13:202\n473#2,3:218\n1114#3,6:173\n1114#3,6:180\n154#4:186\n154#4:216\n154#4:217\n79#5,2:187\n81#5:215\n85#5:222\n75#6:189\n76#6,11:191\n89#6:221\n76#7:190\n*S KotlinDebug\n*F\n+ 1 ProgressButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ProgressButtonKt\n*L\n55#1:172\n63#1:179\n57#1:202,13\n57#1:218,3\n55#1:173,6\n63#1:180,6\n67#1:186\n74#1:216\n80#1:217\n57#1:187,2\n57#1:215\n57#1:222\n57#1:189\n57#1:191,11\n57#1:221\n57#1:190\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0) {
            super(0);
            this.a = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m225invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m225invoke() {
            this.a.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;
        final /* synthetic */ c b;
        final /* synthetic */ Function0<Unit> c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Modifier modifier, c cVar, Function0<Unit> function0, int i, int i2) {
            super(2);
            this.a = modifier;
            this.b = cVar;
            this.c = function0;
            this.d = i;
            this.e = i2;
        }

        public final void a(Composer composer, int i) {
            e.a(this.a, this.b, this.c, composer, k2.a(this.d | 1), this.e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(Modifier modifier, c cVar, Function0<Unit> function0, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        Modifier modifier3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(cVar, "buttonState");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(2011920267);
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
            i3 |= composerD.changed(cVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i3 & 731) == 146 && composerD.c()) {
            composerD.r();
            modifier3 = modifier2;
            composer2 = composerD;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(2011920267, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ProgressButton (ProgressButton.kt:49)");
            }
            composerD.N(-492369756);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.valueOf(cVar.getClickable()), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            composerD.Z();
            y1.e.c cVarI = y1.e.a.i();
            i.f fVarE = i.a.e();
            boolean zBooleanValue = ((Boolean) ((o1) objO).getValue()).booleanValue();
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(function0);
            Object objO2 = composerD.O();
            if (zChanged || objO2 == aVar.a()) {
                objO2 = new a(function0);
                composerD.I(objO2);
            }
            composerD.Z();
            modifier3 = modifier4;
            Modifier modifierA = v2.a(h.c(z.h(modifier4, zBooleanValue, (String) null, (j) null, (Function0) objO2, 6, (Object) null), cVar.getBackgroundColor(), n0.h.d(u3.h.h(20))), "progressButton");
            composerD.N(693286680);
            u2.d0 d0VarB = b3.b(fVarE, cVarI, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            g.a aVar2 = g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, dVar, aVar2.c());
            q3.b(composerA, tVar, aVar2.d());
            q3.b(composerA, h3Var, aVar2.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
            composerD.N(-1147832562);
            if (cVar instanceof c.d) {
                Modifier modifierR = g3.r(v2.a(Modifier.a, "progressIndicator"), u3.h.h(25));
                lc.a aVar3 = lc.a.a;
                b1.f3.e(o2.r(modifierR, aVar3.b().b().getSmall(), aVar3.b().b().getXSmall(), 0.0f, aVar3.b().b().getXSmall(), 4, (Object) null), k0.d(4279923688L), u3.h.h(2), 0L, 0, composerD, 438, 24);
            }
            composerD.Z();
            Modifier.a aVar4 = Modifier.a;
            lc.a aVar5 = lc.a.a;
            composer2 = composerD;
            y5.l(b3.h.a(cVar.getText(), composerD, 0), v2.a(o2.n(aVar4, aVar5.b().b().getSmall()), "progressButtonText"), cVar.getForegroundColor(), 0L, (y) null, (k3.d0) null, l.b.d(), 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(i0.b.j(), u3.w.f(aVar5.d().a().getSize().getMedium()), (k3.d0) null, (y) null, (k3.z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (r3.j) null, (r3.l) null, 0L, (s) null, (g3.i0) null, (r3.h) null, (f) null, (r3.e) null, 4194300, (DefaultConstructorMarker) null), composer2, 48, 1572864, 65464);
            composer2.Z();
            composer2.l();
            composer2.Z();
            composer2.Z();
            if (d.P()) {
                d.X();
            }
        }
        d3 d3VarF = composer2.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new b(modifier3, cVar, function0, i, i2));
    }
}
