package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuSectionWarningConfig;", "config", "", "MAGenieIntroMenuSectionWarningComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuSectionWarningConfig;Ln1/m;II)V", "MAGenieIntroMenuSectionWarningComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuSectionWarningConfig;Ln1/m;I)V", "", "ORION_INFO_ICON", "Ljava/lang/String;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroMenuSectionWarningComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroMenuSectionWarningComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuSectionWarningComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,78:1\n113#2:79\n113#2:80\n113#2:124\n1282#3,6:81\n1282#3,6:125\n99#4:87\n96#4,9:88\n106#4:134\n80#5,6:97\n87#5,3:112\n90#5,2:121\n94#5:133\n391#6,9:103\n400#6:123\n401#6,2:131\n4360#7,6:115\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroMenuSectionWarningComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuSectionWarningComposableKt\n*L\n33#1:79\n34#1:80\n51#1:124\n35#1:81,6\n52#1:125,6\n30#1:87\n30#1:88,9\n30#1:134\n30#1:97,6\n30#1:112,3\n30#1:121,2\n30#1:133\n30#1:103,9\n30#1:123\n30#1:131,2\n30#1:115,6\n*E\n"})
public final class MAGenieIntroMenuSectionWarningComposableKt {

    @NotNull
    public static final String ORION_INFO_ICON = "\ue274";

    public static final void MAGenieIntroMenuSectionWarningComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroMenuSectionWarningConfig mAGenieIntroMenuSectionWarningConfig, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(mAGenieIntroMenuSectionWarningConfig, "config");
        n1.m mVarA = mVar.A(-1781457303);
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
            i3 |= mVarA.P(mAGenieIntroMenuSectionWarningConfig) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1781457303, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuSectionWarningComposable (MAGenieIntroMenuSectionWarningComposable.kt:28)");
            }
            androidx.compose.ui.e eVar4 = eVar3;
            androidx.compose.ui.e eVarR = p2.r(p2.p(androidx.compose.foundation.h.d(eVar3, androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(16), 0.0f, 2, (Object) null), 0.0f, x3.h.h(24), 0.0f, 0.0f, 13, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.e1
                    public final Object invoke(Object obj) {
                        return MAGenieIntroMenuSectionWarningComposableKt.MAGenieIntroMenuSectionWarningComposable$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarR, true, (Function1) objN);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA, 0);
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            mVarA.s(-374696337);
            OrionWarningMessageIconKt.m276OrionAssetWithBackgroundComposable3JVO9M(mAGenieIntroMenuSectionWarningConfig.m302getBackgroundColor0d7_KjU(), mAGenieIntroMenuSectionWarningConfig.getAssetType(), mAGenieIntroMenuSectionWarningConfig.getConfig(), mVarA, 0);
            String text = mAGenieIntroMenuSectionWarningConfig.getTextWithAccessibility().getText();
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null);
            androidx.compose.ui.e eVarR2 = p2.r(androidx.compose.ui.e.a, x3.h.h(8), x3.h.h(2), 0.0f, 0.0f, 12, (Object) null);
            boolean zP = mVarA.P(mAGenieIntroMenuSectionWarningConfig);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.f1
                    public final Object invoke(Object obj) {
                        return MAGenieIntroMenuSectionWarningComposableKt.MAGenieIntroMenuSectionWarningComposable$lambda$1$0$0$0(mAGenieIntroMenuSectionWarningConfig, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(text, g3.u.f(eVarR2, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVarA, 0, 0, 65532);
            mVarA = mVarA;
            mVarA.q();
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.g1
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroMenuSectionWarningComposableKt.MAGenieIntroMenuSectionWarningComposable$lambda$2(eVar2, mAGenieIntroMenuSectionWarningConfig, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuSectionWarningComposable$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuSectionWarningComposable$lambda$1$0$0$0(MAGenieIntroMenuSectionWarningConfig mAGenieIntroMenuSectionWarningConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAGenieIntroMenuSectionWarningConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuSectionWarningComposable$lambda$2(androidx.compose.ui.e eVar, MAGenieIntroMenuSectionWarningConfig mAGenieIntroMenuSectionWarningConfig, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroMenuSectionWarningComposable(eVar, mAGenieIntroMenuSectionWarningConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAGenieIntroMenuSectionWarningComposablePreview(@NotNull final MAGenieIntroMenuSectionWarningConfig mAGenieIntroMenuSectionWarningConfig, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mAGenieIntroMenuSectionWarningConfig, "config");
        n1.m mVarA = mVar.A(1346333436);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAGenieIntroMenuSectionWarningConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1346333436, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuSectionWarningComposablePreview (MAGenieIntroMenuSectionWarningComposable.kt:72)");
            }
            MAGenieIntroMenuSectionWarningComposable(null, mAGenieIntroMenuSectionWarningConfig, mVarA, (i2 << 3) & 112, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.d1
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroMenuSectionWarningComposableKt.MAGenieIntroMenuSectionWarningComposablePreview$lambda$0(mAGenieIntroMenuSectionWarningConfig, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroMenuSectionWarningComposablePreview$lambda$0(MAGenieIntroMenuSectionWarningConfig mAGenieIntroMenuSectionWarningConfig, int i, n1.m mVar, int i2) {
        MAGenieIntroMenuSectionWarningComposablePreview(mAGenieIntroMenuSectionWarningConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
