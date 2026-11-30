package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/d1;", "data", "", "e", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/d1;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeEmptyMagicBandPlusComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeEmptyMagicBandPlusComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeEmptyMagicBandPlusComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,103:1\n87#2:104\n84#2,9:105\n94#2:158\n80#3,6:114\n87#3,3:129\n90#3,2:138\n94#3:157\n391#4,9:120\n400#4:140\n401#4,2:155\n4360#5,6:132\n1282#6,6:141\n1282#6,6:149\n1282#6,6:159\n113#7:147\n113#7:148\n113#7:165\n113#7:166\n113#7:167\n*S KotlinDebug\n*F\n+ 1 HawkeyeEmptyMagicBandPlusComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeEmptyMagicBandPlusComposableKt\n*L\n41#1:104\n41#1:105,9\n41#1:158\n41#1:114,6\n41#1:129,3\n41#1:138,2\n41#1:157\n41#1:120,9\n41#1:140\n41#1:155,2\n41#1:132,6\n44#1:141,6\n64#1:149,6\n90#1:159,6\n48#1:147\n63#1:148\n54#1:165\n55#1:166\n56#1:167\n*E\n"})
public final class h {
    public static final void e(@Nullable androidx.compose.ui.e eVar, @NotNull final MBPlusEmptyStateModel mBPlusEmptyStateModel, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(mBPlusEmptyStateModel, "data");
        n1.m mVarA = mVar.A(-679591412);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mBPlusEmptyStateModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-679591412, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeEmptyMagicBandPlusComposable (HawkeyeEmptyMagicBandPlusComposable.kt:38)");
            }
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar3);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            final androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            boolean zP = mVarA.P(mBPlusEmptyStateModel);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.d
                    public final Object invoke(Object obj) {
                        return h.f(mBPlusEmptyStateModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarA = f2.e.a(i3.i(i3.h(g3.u.c(aVar2, (Function1) objN), 0.0f, 1, (Object) null), x3.h.h(249)), new dw.a());
            long jD = androidx.compose.ui.graphics.k0.d(4293324271L);
            v1.b bVarE = v1.v.e(-2104512230, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.g(g0Var, mBPlusEmptyStateModel, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            androidx.compose.ui.e eVar4 = eVar3;
            v7.c(eVarA, (x1) null, jD, 0L, (androidx.compose.foundation.t) null, 0.0f, bVarE, mVarA, 1573248, 58);
            float f = 32;
            androidx.compose.ui.e eVarR = p2.r(aVar2, x3.h.h(f), x3.h.h(24), x3.h.h(f), 0.0f, 8, (Object) null);
            boolean zP2 = mVarA.P(mBPlusEmptyStateModel);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.f
                    public final Object invoke(Object obj) {
                        return h.h(mBPlusEmptyStateModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(mBPlusEmptyStateModel.getEmptyMessage().getText(), g3.u.f(eVarR, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar4;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.i(eVar2, mBPlusEmptyStateModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(MBPlusEmptyStateModel mBPlusEmptyStateModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mBPlusEmptyStateModel.getAssetAccessibility());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.foundation.layout.f0 f0Var, MBPlusEmptyStateModel mBPlusEmptyStateModel, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2104512230, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeEmptyMagicBandPlusComposable.<anonymous>.<anonymous> (HawkeyeEmptyMagicBandPlusComposable.kt:51)");
            }
            float f = 150;
            MAAssetComposableKt.MAAssetComposable(f0Var.b(i3.i(i3.w(p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(30), 0.0f, x3.h.h(10), 5, (Object) null), x3.h.h(f)), x3.h.h(f)), b2.e.a.g()), mBPlusEmptyStateModel.getAssetType(), (String) null, (x2.h) null, mVar, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(MBPlusEmptyStateModel mBPlusEmptyStateModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mBPlusEmptyStateModel.getEmptyMessage().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.e eVar, MBPlusEmptyStateModel mBPlusEmptyStateModel, int i, int i2, n1.m mVar, int i3) {
        e(eVar, mBPlusEmptyStateModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
