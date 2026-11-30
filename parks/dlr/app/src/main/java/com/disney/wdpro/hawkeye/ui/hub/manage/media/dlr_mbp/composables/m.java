package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import c1.oa;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/a1;", "data", "", "d", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/a1;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPSelectionsNotLoadingComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPSelectionsNotLoadingComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMBPSelectionsNotLoadingComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,81:1\n113#2:82\n113#2:126\n113#2:127\n113#2:128\n1282#3,6:83\n1282#3,6:129\n87#4:89\n84#4,9:90\n94#4:138\n80#5,6:99\n87#5,3:114\n90#5,2:123\n94#5:137\n391#6,9:105\n400#6:125\n401#6,2:135\n4360#7,6:117\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPSelectionsNotLoadingComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMBPSelectionsNotLoadingComposableKt\n*L\n33#1:82\n39#1:126\n40#1:127\n51#1:128\n34#1:83,6\n52#1:129,6\n31#1:89\n31#1:90,9\n31#1:138\n31#1:99,6\n31#1:114,3\n31#1:123,2\n31#1:137\n31#1:105,9\n31#1:125\n31#1:135,2\n31#1:117,6\n*E\n"})
public final class m {
    public static final void d(@Nullable androidx.compose.ui.e eVar, @NotNull final HawkeyeSelectionsNotLoadingModel hawkeyeSelectionsNotLoadingModel, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(hawkeyeSelectionsNotLoadingModel, "data");
        n1.m mVarA = mVar.A(1055494625);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(hawkeyeSelectionsNotLoadingModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1055494625, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMBPSelectionsNotLoadingComposable (HawkeyeMBPSelectionsNotLoadingComposable.kt:29)");
            }
            float f = 16;
            androidx.compose.ui.e eVarP = p2.p(eVar4, x3.h.h(f), 0.0f, 2, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.j
                    public final Object invoke(Object obj) {
                        return m.e((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarP, true, (Function1) objN);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            float f2 = 48;
            MAAssetComposableKt.MAAssetComposable(i3.i(i3.w(aVar3, x3.h.h(f2)), x3.h.h(f2)), hawkeyeSelectionsNotLoadingModel.getIcon(), (String) null, (x2.h) null, mVarA, 6, 12);
            g3 g3VarC = g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 18, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 25, 8, (Object) null), 0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null);
            androidx.compose.ui.e eVarR = p2.r(aVar3, 0.0f, x3.h.h(f), 0.0f, x3.h.h(45), 5, (Object) null);
            boolean zP = mVarA.P(hawkeyeSelectionsNotLoadingModel);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.k
                    public final Object invoke(Object obj) {
                        return m.f(hawkeyeSelectionsNotLoadingModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarR, false, (Function1) objN2, 1, (Object) null);
            eVar3 = eVar4;
            oa.l(hawkeyeSelectionsNotLoadingModel.getMessage().getText(), eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVarA, 0, 0, 65532);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.g(eVar3, hawkeyeSelectionsNotLoadingModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(HawkeyeSelectionsNotLoadingModel hawkeyeSelectionsNotLoadingModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, hawkeyeSelectionsNotLoadingModel.getMessage().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, HawkeyeSelectionsNotLoadingModel hawkeyeSelectionsNotLoadingModel, int i, int i2, n1.m mVar, int i3) {
        d(eVar, hawkeyeSelectionsNotLoadingModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
