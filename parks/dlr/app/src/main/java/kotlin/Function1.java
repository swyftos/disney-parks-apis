package kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.k;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;
import x2.h;
import x3.t;
import z2.g;

/* JADX INFO: renamed from: nc.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Function1;", "Lmc/a;", "", "onClick", "a", "(Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSymbolRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymbolRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/SymbolRowKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,96:1\n76#2,5:97\n81#2:128\n85#2:169\n75#3:102\n76#3,11:104\n89#3:168\n76#4:103\n76#4:136\n460#5,13:115\n36#5:129\n25#5:137\n25#5:144\n25#5:151\n36#5:158\n473#5,3:165\n1114#6,6:130\n1114#6,6:138\n1114#6,6:145\n1114#6,6:152\n1114#6,6:159\n*S KotlinDebug\n*F\n+ 1 SymbolRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/SymbolRowKt\n*L\n43#1:97,5\n43#1:128\n43#1:169\n43#1:102\n43#1:104,11\n43#1:168\n43#1:103\n78#1:136\n43#1:115,13\n71#1:129\n79#1:137\n80#1:144\n81#1:151\n93#1:158\n43#1:165,3\n71#1:130,6\n79#1:138,6\n80#1:145,6\n81#1:152,6\n93#1:159,6\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: nc.h$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        public static final a l = new a();

        a() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m230invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m230invoke() {
        }
    }

    /* JADX INFO: renamed from: nc.h$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(kotlin.jvm.functions.Function1<? super mc.a, Unit> function1) {
            super(0);
            this.l = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m231invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m231invoke() {
            this.l.invoke(new mc.a.Number("0"));
        }
    }

    /* JADX INFO: renamed from: nc.h$c */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ Bitmap l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Bitmap bitmap) {
            super(2);
            this.l = bitmap;
        }

        public final void a(@Nullable m mVar, int i) {
            if ((i & 11) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(992178540, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRow.<anonymous>.<anonymous> (SymbolRow.kt:82)");
            }
            Bitmap bitmap = this.l;
            Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
            d1.g(j.c(bitmap), "Delete", (androidx.compose.ui.e) null, (b2.e) null, (h) null, 0.0f, (j0) null, 0, mVar, 56, 252);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: nc.h$d */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function1<mc.a, Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(kotlin.jvm.functions.Function1<? super mc.a, Unit> function1) {
            super(0);
            this.l = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m232invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m232invoke() {
            this.l.invoke(mc.a.c.a);
        }
    }

    /* JADX INFO: renamed from: nc.h$e */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function1<mc.a, Unit> l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(kotlin.jvm.functions.Function1<? super mc.a, Unit> function1, int i) {
            super(2);
            this.l = function1;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            Function1.a(this.l, mVar, b3.a(this.p | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull kotlin.jvm.functions.Function1<? super mc.a, Unit> function1, @Nullable m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function1, "onClick");
        m mVarA = mVar.A(-2129695161);
        if ((i & 14) == 0) {
            i2 = (mVarA.P(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(-2129695161, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRow (SymbolRow.kt:41)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(i3.h(aVar, 0.0f, 1, (Object) null), "symbolRow");
            androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(sc.a.a.b().c().getSmall());
            mVarA.L(693286680);
            d0 d0VarB = c3.b(fVarR, b2.e.a.l(), mVarA, 6);
            mVarA.L(-1323940314);
            x3.d dVar = (x3.d) mVarA.l(g1.f());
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
            i0.a aVar3 = i0.b;
            long jI = aVar3.i();
            androidx.compose.ui.e eVarD = f3.d(g3Var, k.b(aVar, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            kotlin.c cVar = kotlin.c.a;
            kotlin.d.a(eVarD, cVar.a(), jI, a.l, mVarA, 3504, 0);
            long jK = aVar3.k();
            androidx.compose.ui.e eVarD2 = f3.d(g3Var, k.b(aVar, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            Function2<m, Integer, Unit> function2B = cVar.b();
            mVarA.L(1157296644);
            boolean zChanged = mVarA.changed(function1);
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new b(function1);
                mVarA.G(objN);
            }
            mVarA.X();
            kotlin.d.a(eVarD2, function2B, jK, (Function0) objN, mVarA, 432, 0);
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            mVarA.L(-492369756);
            Object objN2 = mVarA.N();
            m.a aVar4 = m.a;
            if (objN2 == aVar4.a()) {
                objN2 = ae.k.a(context.getAssets().open("PinPadDeleteIcon.txt"));
                mVarA.G(objN2);
            }
            mVarA.X();
            String str = (String) objN2;
            mVarA.L(-492369756);
            Object objN3 = mVarA.N();
            if (objN3 == aVar4.a()) {
                objN3 = Base64.decode(str, 0);
                mVarA.G(objN3);
            }
            mVarA.X();
            byte[] bArr = (byte[]) objN3;
            mVarA.L(-492369756);
            Object objN4 = mVarA.N();
            if (objN4 == aVar4.a()) {
                objN4 = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
                mVarA.G(objN4);
            }
            mVarA.X();
            long jI2 = aVar3.i();
            androidx.compose.ui.e eVarD3 = f3.d(g3Var, k.b(aVar, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            v1.b bVarB = v.b(mVarA, 992178540, true, new c((Bitmap) objN4));
            mVarA.L(1157296644);
            boolean zChanged2 = mVarA.changed(function1);
            Object objN5 = mVarA.N();
            if (zChanged2 || objN5 == aVar4.a()) {
                objN5 = new d(function1);
                mVarA.G(objN5);
            }
            mVarA.X();
            kotlin.d.a(eVarD3, bVarB, jI2, (Function0) objN5, mVarA, 432, 0);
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
        w3VarC.a(new e(function1, i));
    }
}
