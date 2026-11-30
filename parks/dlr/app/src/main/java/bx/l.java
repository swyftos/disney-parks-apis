package bx;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$a;", "state", "", "e", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$a;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePhotoPassPopupScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePhotoPassPopupScreenComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/ui/composables/HawkeyePhotoPassPopupScreenComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,171:1\n1282#2,6:172\n1282#2,6:178\n1282#2,6:184\n1282#2,6:230\n1282#2,6:276\n113#3:190\n113#3:228\n113#3:229\n113#3:236\n113#3:237\n113#3:275\n113#3:282\n113#3:283\n87#4:191\n84#4,9:192\n87#4:238\n84#4,9:239\n94#4:287\n94#4:291\n80#5,6:201\n87#5,3:216\n90#5,2:225\n80#5,6:248\n87#5,3:263\n90#5,2:272\n94#5:286\n94#5:290\n391#6,9:207\n400#6:227\n391#6,9:254\n400#6:274\n401#6,2:284\n401#6,2:288\n4360#7,6:219\n4360#7,6:266\n*S KotlinDebug\n*F\n+ 1 HawkeyePhotoPassPopupScreenComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/ui/composables/HawkeyePhotoPassPopupScreenComposableKt\n*L\n165#1:172,6\n166#1:178,6\n167#1:184,6\n68#1:230,6\n105#1:276,6\n52#1:190\n59#1:228\n66#1:229\n84#1:236\n98#1:237\n103#1:275\n116#1:282\n117#1:283\n49#1:191\n49#1:192,9\n95#1:238\n95#1:239,9\n95#1:287\n49#1:291\n49#1:201,6\n49#1:216,3\n49#1:225,2\n95#1:248,6\n95#1:263,3\n95#1:272,2\n95#1:286\n49#1:290\n49#1:207,9\n49#1:227\n95#1:254,9\n95#1:274\n95#1:284,2\n49#1:288,2\n49#1:219,6\n95#1:266,6\n*E\n"})
public final class l {
    public static final void e(@Nullable androidx.compose.ui.e eVar, @Nullable final com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a aVar, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        m mVarA = mVar.A(-1817763083);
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
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            final androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-1817763083, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.ui.composables.HawkeyePhotoPassPopupScreenComposable (HawkeyePhotoPassPopupScreenComposable.kt:41)");
            }
            if (aVar instanceof com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a.DisplayOptions) {
                mVarA.s(-2032040982);
                eVar3 = eVar4;
                v7.c(i3.f(eVar4, 0.0f, 1, (Object) null), (x1) null, k0.d(4294967295L), 0L, (t) null, 0.0f, v.e(2120162572, true, new Function2() { // from class: bx.h
                    public final Object invoke(Object obj, Object obj2) {
                        return l.f(eVar4, aVar, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 1573248, 58);
            } else {
                eVar3 = eVar4;
                mVarA.s(-2034673843);
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: bx.i
                public final Object invoke(Object obj, Object obj2) {
                    return l.i(eVar3, aVar, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(androidx.compose.ui.e eVar, final com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a aVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(2120162572, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.ui.composables.HawkeyePhotoPassPopupScreenComposable.<anonymous> (HawkeyePhotoPassPopupScreenComposable.kt:48)");
            }
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(i3.h(eVar, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f), 0.0f, x3.h.h(f), 5, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a.DisplayOptions displayOptions = (com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a.DisplayOptions) aVar;
            MAAssetType headerAsset = displayOptions.getHeaderAsset();
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            MAAssetComposableKt.MAAssetComposable(i3.t(g0Var.b(aVar4, aVar2.g()), x3.h.h(140), x3.h.h(182)), headerAsset, (String) null, (x2.h) null, mVar, 0, 12);
            String text = displayOptions.getHeaderTitle().getText();
            int iA = u3.j.b.a();
            float f2 = 8;
            androidx.compose.ui.e eVarB = g0Var.b(p2.r(aVar4, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), aVar2.g());
            Object objN = mVar.N();
            m.a aVar5 = m.a;
            if (objN == aVar5.a()) {
                objN = new Function1() { // from class: bx.j
                    public final Object invoke(Object obj) {
                        return l.g((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(eVarB, false, (Function1) objN, 1, (Object) null);
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(text, eVarF, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar, 0, 0, 65020);
            oa.l(displayOptions.getHeaderSubtitle().getText(), p2.q(aVar4, x3.h.h(f), x3.h.h(f2), x3.h.h(f), x3.h.h(10)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar, 0, 0, 65532);
            g.g(null, displayOptions.e(), displayOptions.getSelectedOption(), displayOptions.g(), mVar, 0, 1);
            l3.a(f0.c(g0Var, aVar4, 1.0f, false, 2, (Object) null), mVar, 0);
            androidx.compose.ui.e eVarR2 = p2.r(i3.h(aVar4, 0.0f, 1, (Object) null), x3.h.h(f), x3.h.h(f), x3.h.h(f), 0.0f, 8, (Object) null);
            d0 d0VarA2 = c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarR2);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA2, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            float f3 = 44;
            androidx.compose.ui.e eVarI = i3.i(i3.h(aVar4, 0.0f, 1, (Object) null), x3.h.h(f3));
            MAHyperionButtonType.PRIMARY primary = MAHyperionButtonType.PRIMARY.INSTANCE;
            MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration = new MAHyperionButtonTextContentConfiguration(displayOptions.getUnlinkCtaText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
            String accessibilityText = displayOptions.getUnlinkCtaText().getAccessibilityText();
            boolean zChanged = mVar.changed(aVar);
            Object objN2 = mVar.N();
            if (zChanged || objN2 == aVar5.a()) {
                objN2 = new Function0() { // from class: bx.k
                    public final Object invoke() {
                        return l.h(aVar);
                    }
                };
                mVar.G(objN2);
            }
            int i2 = (MAHyperionButtonType.PRIMARY.$stable << 3) | 3078;
            int i3 = MAHyperionButtonTextContentConfiguration.$stable;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVarI, primary, (Function0) objN2, true, (MAHyperionButtonConfiguration) null, accessibilityText, mAHyperionButtonTextContentConfiguration, (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVar, i2 | (i3 << 18), 912);
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(i3.i(p2.r(i3.h(aVar4, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f), 0.0f, 0.0f, 13, (Object) null), x3.h.h(f3)), MAHyperionButtonType.SECONDARY.INSTANCE, displayOptions.f(), true, (MAHyperionButtonConfiguration) null, displayOptions.getCancelCtaText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(displayOptions.getCancelCtaText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVar, (MAHyperionButtonType.SECONDARY.$stable << 3) | 3078 | (i3 << 18), 912);
            mVar.i();
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a aVar) {
        ((com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a.DisplayOptions) aVar).h().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.e eVar, com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i.a aVar, int i, int i2, m mVar, int i3) {
        e(eVar, aVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
