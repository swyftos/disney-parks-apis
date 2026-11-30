package kotlin;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.oa;
import j3.g3;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import u3.k;
import v1.v;
import x2.d0;
import x3.d;
import x3.t;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "", "contents", "Lkotlin/Function1;", "Lmc/a;", "", "onClick", "a", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nNumberRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NumberRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/NumberRowKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,63:1\n76#2,5:64\n81#2:95\n85#2:110\n75#3:69\n76#3,11:71\n89#3:109\n76#4:70\n460#5,13:82\n50#5:97\n49#5:98\n473#5,3:106\n1855#6:96\n1856#6:105\n1114#7,6:99\n*S KotlinDebug\n*F\n+ 1 NumberRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/NumberRowKt\n*L\n36#1:64,5\n36#1:95\n36#1:110\n36#1:69\n36#1:71,11\n36#1:109\n36#1:70\n36#1:82,13\n57#1:97\n57#1:98\n36#1:106,3\n42#1:96\n42#1:105\n57#1:99,6\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(2);
            this.l = str;
        }

        public final void a(@Nullable m mVar, int i) {
            if ((i & 11) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(789330040, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.NumberRow.<anonymous>.<anonymous>.<anonymous> (NumberRow.kt:43)");
            }
            long jK = i0.b.k();
            long jI = x3.w.i(28);
            n3.i0 i0VarD = n3.m.b.d();
            oa.l(this.l, x2.a(e.a, "dialPadNumericButton"), jK, jI, (z) null, (e0) null, i0VarD, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 3504, 0, 130992);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<mc.a, Unit> l;
        final /* synthetic */ String p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super mc.a, Unit> function1, String str) {
            super(0);
            this.l = function1;
            this.p = str;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m229invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m229invoke() {
            this.l.invoke(new mc.a.Number(this.p));
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ List<String> l;
        final /* synthetic */ Function1<mc.a, Unit> p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(List<String> list, Function1<? super mc.a, Unit> function1, int i) {
            super(2);
            this.l = list;
            this.p = function1;
            this.q = i;
        }

        public final void a(@Nullable m mVar, int i) {
            g.a(this.l, this.p, mVar, b3.a(this.q | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull List<String> list, @NotNull Function1<? super mc.a, Unit> function1, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(list, "contents");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        m mVarA = mVar.A(-1662531165);
        if (w.P()) {
            w.Y(-1662531165, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.NumberRow (NumberRow.kt:34)");
        }
        e eVarA = x2.a(i3.h(e.a, 0.0f, 1, (Object) null), "dialPadRow");
        androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(sc.a.a.b().c().getSmall());
        mVarA.L(693286680);
        d0 d0VarB = c3.b(fVarR, b2.e.a.l(), mVarA, 6);
        mVarA.L(-1323940314);
        d dVar = (d) mVarA.l(g1.f());
        t tVar = (t) mVarA.l(g1.l());
        j3 j3Var = (j3) mVarA.l(g1.s());
        z2.g.a aVar = z2.g.k0;
        Function0 function0A = aVar.a();
        Function3 function3B = x2.w.b(eVarA);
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
        z4.b(mVarA2, d0VarB, aVar.e());
        z4.b(mVarA2, dVar, aVar.c());
        z4.b(mVarA2, tVar, aVar.d());
        z4.b(mVarA2, j3Var, aVar.h());
        mVarA.v();
        function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
        mVarA.L(2058660585);
        androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
        mVarA.L(1696320498);
        for (String str : list) {
            long jK = i0.b.k();
            e eVarD = f3.d(g3Var, androidx.compose.foundation.layout.k.b(e.a, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            v1.b bVarB = v.b(mVarA, 789330040, true, new a(str));
            mVarA.L(511388516);
            boolean zChanged = mVarA.changed(function1) | mVarA.changed(str);
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new b(function1, str);
                mVarA.G(objN);
            }
            mVarA.X();
            d.a(eVarD, bVarB, jK, (Function0) objN, mVarA, 432, 0);
        }
        mVarA.X();
        mVarA.X();
        mVarA.i();
        mVarA.X();
        mVarA.X();
        if (w.P()) {
            w.X();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new c(list, function1, i));
    }
}
