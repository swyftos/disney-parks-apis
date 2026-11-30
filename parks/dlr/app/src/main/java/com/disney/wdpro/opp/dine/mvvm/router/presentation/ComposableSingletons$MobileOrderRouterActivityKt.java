package com.disney.wdpro.opp.dine.mvvm.router.presentation;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.viewinterop.k;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRouterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRouterActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/router/presentation/ComposableSingletons$MobileOrderRouterActivityKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,133:1\n87#2:134\n83#2,10:135\n94#2:181\n80#3,6:145\n87#3,3:160\n90#3,2:169\n94#3:180\n391#4,9:151\n400#4:171\n401#4,2:178\n4360#5,6:163\n1282#6,6:172\n*S KotlinDebug\n*F\n+ 1 MobileOrderRouterActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/router/presentation/ComposableSingletons$MobileOrderRouterActivityKt\n*L\n54#1:134\n54#1:135,10\n54#1:181\n54#1:145,6\n54#1:160,3\n54#1:169,2\n54#1:180\n54#1:151,9\n54#1:171\n54#1:178,2\n54#1:163,6\n55#1:172,6\n*E\n"})
public final class ComposableSingletons$MobileOrderRouterActivityKt {

    @NotNull
    public static final ComposableSingletons$MobileOrderRouterActivityKt INSTANCE = new ComposableSingletons$MobileOrderRouterActivityKt();

    /* JADX INFO: renamed from: lambda$-1462529529, reason: not valid java name */
    @NotNull
    private static Function2<m, Integer, Unit> f7lambda$1462529529 = v.c(-1462529529, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.router.presentation.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MobileOrderRouterActivityKt.lambda__1462529529$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1462529529$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1462529529, i, -1, "com.disney.wdpro.opp.dine.mvvm.router.presentation.ComposableSingletons$MobileOrderRouterActivityKt.lambda$-1462529529.<anonymous> (MobileOrderRouterActivity.kt:53)");
            }
            e.a aVar = e.a;
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, aVar);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = ComposableSingletons$MobileOrderRouterActivityKt$lambda$1462529529$1$1$1$1.INSTANCE;
                mVar.G(objN);
            }
            k.l((KFunction) objN, (e) null, (Function1) null, mVar, 6, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1462529529$opp_dine_ui_release, reason: not valid java name */
    public final Function2<m, Integer, Unit> m316getLambda$1462529529$opp_dine_ui_release() {
        return f7lambda$1462529529;
    }
}
