package kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;
import td.k;
import u2.d0;
import u2.h;
import u2.w;
import u3.t;
import w2.g;

/* JADX INFO: renamed from: gc.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Function1;", "Lfc/a;", "", "onClick", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSymbolRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymbolRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/SymbolRowKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,96:1\n76#2,5:97\n81#2:128\n85#2:169\n75#3:102\n76#3,11:104\n89#3:168\n76#4:103\n76#4:136\n460#5,13:115\n36#5:129\n25#5:137\n25#5:144\n25#5:151\n36#5:158\n473#5,3:165\n1114#6,6:130\n1114#6,6:138\n1114#6,6:145\n1114#6,6:152\n1114#6,6:159\n*S KotlinDebug\n*F\n+ 1 SymbolRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/SymbolRowKt\n*L\n43#1:97,5\n43#1:128\n43#1:169\n43#1:102\n43#1:104,11\n43#1:168\n43#1:103\n78#1:136\n43#1:115,13\n71#1:129\n79#1:137\n80#1:144\n81#1:151\n93#1:158\n43#1:165,3\n71#1:130,6\n79#1:138,6\n80#1:145,6\n81#1:152,6\n93#1:159,6\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: gc.h$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        public static final a a = new a();

        a() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m218invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m218invoke() {
        }
    }

    /* JADX INFO: renamed from: gc.h$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(kotlin.jvm.functions.Function1<? super fc.a, Unit> function1) {
            super(0);
            this.a = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m219invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m219invoke() {
            this.a.invoke(new fc.a.Number("0"));
        }
    }

    /* JADX INFO: renamed from: gc.h$c */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Bitmap a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Bitmap bitmap) {
            super(2);
            this.a = bitmap;
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(992178540, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRow.<anonymous>.<anonymous> (SymbolRow.kt:82)");
            }
            Bitmap bitmap = this.a;
            Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
            d1.f(j.c(bitmap), "Delete", (Modifier) null, (y1.e) null, (h) null, 0.0f, (j0) null, 0, composer, 56, 252);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: gc.h$d */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function1<fc.a, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(kotlin.jvm.functions.Function1<? super fc.a, Unit> function1) {
            super(0);
            this.a = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m220invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m220invoke() {
            this.a.invoke(fc.a.c.a);
        }
    }

    /* JADX INFO: renamed from: gc.h$e */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function1<fc.a, Unit> a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(kotlin.jvm.functions.Function1<? super fc.a, Unit> function1, int i) {
            super(2);
            this.a = function1;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            Function1.a(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(kotlin.jvm.functions.Function1<? super fc.a, Unit> function1, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Composer composerD = composer.D(-2129695161);
        if ((i & 14) == 0) {
            i2 = (composerD.R(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2129695161, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRow (SymbolRow.kt:41)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierA = v2.a(g3.h(aVar, 0.0f, 1, (Object) null), "symbolRow");
            i.f fVarR = i.a.r(lc.a.a.b().c().getSmall());
            composerD.N(693286680);
            d0 d0VarB = b3.b(fVarR, y1.e.a.l(), composerD, 6);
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
            i0.a aVar3 = i0.b;
            long jH = aVar3.h();
            Modifier modifierC = e3.c(f3Var, androidx.compose.foundation.layout.j.b(aVar, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            kotlin.c cVar = kotlin.c.a;
            kotlin.d.a(modifierC, cVar.a(), jH, a.a, composerD, 3504, 0);
            long j = aVar3.j();
            Modifier modifierC2 = e3.c(f3Var, androidx.compose.foundation.layout.j.b(aVar, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            Function2<Composer, Integer, Unit> function2B = cVar.b();
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(function1);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new b(function1);
                composerD.I(objO);
            }
            composerD.Z();
            kotlin.d.a(modifierC2, function2B, j, (Function0) objO, composerD, 432, 0);
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            composerD.N(-492369756);
            Object objO2 = composerD.O();
            Composer.a aVar4 = Composer.a;
            if (objO2 == aVar4.a()) {
                objO2 = k.a(context.getAssets().open("PinPadDeleteIcon.txt"));
                composerD.I(objO2);
            }
            composerD.Z();
            String str = (String) objO2;
            composerD.N(-492369756);
            Object objO3 = composerD.O();
            if (objO3 == aVar4.a()) {
                objO3 = Base64.decode(str, 0);
                composerD.I(objO3);
            }
            composerD.Z();
            byte[] bArr = (byte[]) objO3;
            composerD.N(-492369756);
            Object objO4 = composerD.O();
            if (objO4 == aVar4.a()) {
                objO4 = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
                composerD.I(objO4);
            }
            composerD.Z();
            long jH2 = aVar3.h();
            Modifier modifierC3 = e3.c(f3Var, androidx.compose.foundation.layout.j.b(aVar, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            s1.b bVarB = v.b(composerD, 992178540, true, new c((Bitmap) objO4));
            composerD.N(1157296644);
            boolean zChanged2 = composerD.changed(function1);
            Object objO5 = composerD.O();
            if (zChanged2 || objO5 == aVar4.a()) {
                objO5 = new d(function1);
                composerD.I(objO5);
            }
            composerD.Z();
            kotlin.d.a(modifierC3, bVarB, jH2, (Function0) objO5, composerD, 432, 0);
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new e(function1, i));
    }
}
