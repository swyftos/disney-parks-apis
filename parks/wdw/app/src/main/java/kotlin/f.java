package kotlin;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.oa;
import h2.k;
import j3.e3;
import j3.f3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.h;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import n3.e0;
import n3.z;
import o3.e1;
import o3.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.m2;
import p0.n2;
import p0.s;
import v1.v;
import x2.d0;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "input", "", "b", "(Ljava/lang/String;Ln1/m;I)V", "", "character", "a", "(CLn1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nInputFeedbackRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,95:1\n154#2:96\n*S KotlinDebug\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt\n*L\n74#1:96\n*E\n"})
public final class f {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<j2.f, Unit> {
        public static final a l = new a();

        a() {
            super(1);
        }

        public final void a(@NotNull j2.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
            j2.f.g2(fVar, i0.b.k(), h2.f.a(0.0f, k.i(fVar.b())), h2.f.a(k.k(fVar.b()), k.i(fVar.b())), 8.0f, 0, (l1) null, 0.0f, (j0) null, 0, 496, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.f) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ char l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(char c, int i) {
            super(2);
            this.l = c;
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

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function1<t0, Unit> {
        public static final c l = new c();

        c() {
            super(1);
        }

        public final void a(@NotNull t0 t0Var) {
            Intrinsics.checkNotNullParameter(t0Var, "it");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((t0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nInputFeedbackRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt$InputFeedbackRow$2\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,95:1\n76#2,5:96\n81#2:127\n85#2:132\n75#3:101\n76#3,11:103\n89#3:131\n76#4:102\n460#5,13:114\n473#5,3:128\n*S KotlinDebug\n*F\n+ 1 InputFeedbackRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/InputFeedbackRowKt$InputFeedbackRow$2\n*L\n51#1:96,5\n51#1:127\n51#1:132\n51#1:101\n51#1:103,11\n51#1:131\n51#1:102\n51#1:114,13\n51#1:128,3\n*E\n"})
    static final class d extends Lambda implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(3);
            this.l = str;
        }

        public final void a(@NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(function2, "it");
            if ((i & 81) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-411901195, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.InputFeedbackRow.<anonymous> (InputFeedbackRow.kt:49)");
            }
            j.f fVarH = j.a.h();
            androidx.compose.ui.e eVarA = x2.a(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), "inputFeedbackRow");
            String str = this.l;
            mVar.L(693286680);
            d0 d0VarB = c3.b(fVarH, b2.e.a.l(), mVar, 6);
            mVar.L(-1323940314);
            x3.d dVar = (x3.d) mVar.l(g1.f());
            t tVar = (t) mVar.l(g1.l());
            j3 j3Var = (j3) mVar.l(g1.s());
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            Function3 function3B = x2.w.b(eVarA);
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            mVar.S();
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar.e());
            z4.b(mVarA, dVar, aVar.c());
            z4.b(mVarA, tVar, aVar.d());
            z4.b(mVarA, j3Var, aVar.h());
            mVar.v();
            function3B.invoke(y3.a(y3.b(mVar)), mVar, 0);
            mVar.L(2058660585);
            g3 g3Var = g3.a;
            mVar.L(1231977122);
            for (int i2 = 0; i2 < 4; i2++) {
                Character orNull = StringsKt.getOrNull(str, i2);
                f.a(orNull != null ? orNull.charValue() : ' ', mVar, 0);
            }
            mVar.X();
            mVar.X();
            mVar.i();
            mVar.X();
            mVar.X();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ String l;
        final /* synthetic */ int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, int i) {
            super(2);
            this.l = str;
            this.p = i;
        }

        public final void a(@Nullable m mVar, int i) {
            f.b(this.l, mVar, b3.a(this.p | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(char c2, m mVar, int i) {
        int i2;
        m mVar2;
        m mVarA = mVar.A(80373713);
        if ((i & 14) == 0) {
            i2 = (mVarA.y(c2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && mVarA.b()) {
            mVarA.n();
            mVar2 = mVarA;
        } else {
            if (w.P()) {
                w.Y(80373713, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.CharHolder (InputFeedbackRow.kt:69)");
            }
            mVar2 = mVarA;
            String strValueOf = String.valueOf(c2);
            androidx.compose.ui.e eVarW = i3.w(androidx.compose.ui.e.a, x3.h.h(48));
            sc.a aVar = sc.a.a;
            androidx.compose.ui.e eVarO = p2.o(eVarW, aVar.b().b().getXSmall(), aVar.b().b().getSmall());
            i0.a aVar2 = i0.b;
            oa.l(strValueOf, androidx.compose.ui.draw.b.b(androidx.compose.foundation.h.d(eVarO, aVar2.i(), (x1) null, 2, (Object) null), a.l), aVar2.k(), x3.w.i(36), (z) null, (e0) null, n3.m.b.d(), 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 3456, 0, 130480);
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(c2, i));
    }

    public static final void b(@NotNull String str, @Nullable m mVar, int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(str, "input");
        m mVarA = mVar.A(854474175);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && mVarA.b()) {
            mVarA.n();
            mVar2 = mVarA;
        } else {
            if (w.P()) {
                w.Y(854474175, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.InputFeedbackRow (InputFeedbackRow.kt:44)");
            }
            mVar2 = mVarA;
            s.i(new t0(str, f3.a(str.length()), (e3) null, 4, (DefaultConstructorMarker) null), c.l, (androidx.compose.ui.e) null, false, false, (j3.g3) null, (n2) null, (m2) null, false, 0, 0, (e1) null, (Function1) null, (f0.m) null, (a0) null, v.b(mVarA, -411901195, true, new d(str)), mVar2, 3120, 196608, 32756);
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new e(str, i));
    }
}
