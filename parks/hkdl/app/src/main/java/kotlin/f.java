package kotlin;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.y5;
import e0.m;
import e2.k;
import g3.x2;
import g3.y2;
import g3.z2;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l3.e1;
import l3.t0;
import o0.m2;
import o0.n2;
import o0.s;
import r3.j;
import s1.v;
import u2.d0;
import u2.w;
import u3.h;
import u3.t;
import w2.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "input", "", "b", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "", "character", "a", "(CLandroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nInputFeedbackRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,95:1\n154#2:96\n*S KotlinDebug\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt\n*L\n74#1:96\n*E\n"})
public final class f {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<g2.f, Unit> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final void a(g2.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
            g2.f.Z0(fVar, i0.b.j(), e2.f.a(0.0f, k.g(fVar.b())), e2.f.a(k.i(fVar.b()), k.g(fVar.b())), 8.0f, 0, (l1) null, 0.0f, (j0) null, 0, 496, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g2.f) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ char a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(char c, int i) {
            super(2);
            this.a = c;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            f.a(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function1<t0, Unit> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public final void a(t0 t0Var) {
            Intrinsics.checkNotNullParameter(t0Var, "it");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((t0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nInputFeedbackRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt$InputFeedbackRow$2\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,95:1\n76#2,5:96\n81#2:127\n85#2:132\n75#3:101\n76#3,11:103\n89#3:131\n76#4:102\n460#5,13:114\n473#5,3:128\n*S KotlinDebug\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt$InputFeedbackRow$2\n*L\n51#1:96,5\n51#1:127\n51#1:132\n51#1:101\n51#1:103,11\n51#1:131\n51#1:102\n51#1:114,13\n51#1:128,3\n*E\n"})
    static final class d extends Lambda implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(3);
            this.a = str;
        }

        public final void a(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(function2, "it");
            if ((i & 81) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-411901195, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.InputFeedbackRow.<anonymous> (InputFeedbackRow.kt:49)");
            }
            i.f fVarH = i.a.h();
            Modifier modifierA = v2.a(g3.h(Modifier.a, 0.0f, 1, (Object) null), "inputFeedbackRow");
            String str = this.a;
            composer.N(693286680);
            d0 d0VarB = b3.b(fVarH, y1.e.a.l(), composer, 6);
            composer.N(-1323940314);
            u3.d dVar = (u3.d) composer.p(g1.f());
            t tVar = (t) composer.p(g1.l());
            h3 h3Var = (h3) composer.p(g1.s());
            g.a aVar = g.y0;
            Function0 function0A = aVar.a();
            Function3 function3B = w.b(modifierA);
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            composer.U();
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, dVar, aVar.c());
            q3.b(composerA, tVar, aVar.d());
            q3.b(composerA, h3Var, aVar.h());
            composer.y();
            function3B.invoke(f3.a(f3.b(composer)), composer, 0);
            composer.N(2058660585);
            androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
            composer.N(1231977122);
            for (int i2 = 0; i2 < 4; i2++) {
                Character orNull = StringsKt.getOrNull(str, i2);
                f.a(orNull != null ? orNull.charValue() : ' ', composer, 0);
            }
            composer.Z();
            composer.Z();
            composer.l();
            composer.Z();
            composer.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, int i) {
            super(2);
            this.a = str;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            f.b(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(char c2, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(80373713);
        if ((i & 14) == 0) {
            i2 = (composerD.B(c2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerD.c()) {
            composerD.r();
            composer2 = composerD;
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(80373713, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.CharHolder (InputFeedbackRow.kt:69)");
            }
            composer2 = composerD;
            String strValueOf = String.valueOf(c2);
            Modifier modifierW = g3.w(Modifier.a, h.h(48));
            lc.a aVar = lc.a.a;
            Modifier modifierO = o2.o(modifierW, aVar.b().b().getXSmall(), aVar.b().b().getSmall());
            i0.a aVar2 = i0.b;
            y5.l(strValueOf, androidx.compose.ui.draw.b.b(androidx.compose.foundation.h.d(modifierO, aVar2.h(), (x1) null, 2, (Object) null), a.a), aVar2.j(), u3.w.f(36), (y) null, (k3.d0) null, l.b.d(), 0L, (r3.k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 3456, 0, 130480);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composer2.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new b(c2, i));
    }

    public static final void b(String str, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(str, "input");
        Composer composerD = composer.D(854474175);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerD.c()) {
            composerD.r();
            composer2 = composerD;
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(854474175, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.InputFeedbackRow (InputFeedbackRow.kt:44)");
            }
            composer2 = composerD;
            s.i(new t0(str, y2.a(str.length()), (x2) null, 4, (DefaultConstructorMarker) null), c.a, (Modifier) null, false, false, (z2) null, (n2) null, (m2) null, false, 0, 0, (e1) null, (Function1) null, (m) null, (a0) null, v.b(composerD, -411901195, true, new d(str)), composer2, 3120, 196608, 32756);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composer2.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new e(str, i));
    }
}
