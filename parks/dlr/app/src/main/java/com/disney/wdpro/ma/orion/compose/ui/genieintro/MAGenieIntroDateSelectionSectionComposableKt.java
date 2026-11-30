package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;", MMEConstants.ML_MODEL, "", "MAGenieIntroDateSelectionSectionComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;Ln1/m;II)V", "config", "MAGenieIntroDateSelectionSectionComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroDateSelectionSectionComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroDateSelectionSectionComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n87#2:157\n84#2,9:158\n94#2:231\n80#3,6:167\n87#3,3:182\n90#3,2:191\n94#3:230\n391#4,9:173\n400#4:193\n401#4,2:228\n4360#5,6:185\n113#6:194\n113#6:205\n113#6:212\n113#6:213\n113#6:220\n113#6:221\n1282#7,6:195\n1282#7,6:206\n1282#7,6:214\n1282#7,6:222\n1563#8:201\n1634#8,3:202\n295#8,2:232\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroDateSelectionSectionComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionComposableKt\n*L\n34#1:157\n34#1:158,9\n34#1:231\n34#1:167,6\n34#1:182,3\n34#1:191,2\n34#1:230\n34#1:173,9\n34#1:193\n34#1:228,2\n34#1:185,6\n40#1:194\n58#1:205\n87#1:212\n88#1:213\n102#1:220\n103#1:221\n41#1:195,6\n65#1:206,6\n91#1:214,6\n104#1:222,6\n54#1:201\n54#1:202,3\n66#1:232,2\n*E\n"})
public final class MAGenieIntroDateSelectionSectionComposableKt {
    public static final void MAGenieIntroDateSelectionSectionComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        int i4;
        boolean z;
        Intrinsics.checkNotNullParameter(mAGenieIntroDateSelectionSectionModel, MMEConstants.ML_MODEL);
        n1.m mVarA = mVar.A(1840991429);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= mVarA.P(mAGenieIntroDateSelectionSectionModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i5 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1840991429, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionSectionComposable (MAGenieIntroDateSelectionSectionComposable.kt:30)");
            }
            final MAGenieIntroMenuItemInfoModel itemToSelect = mAGenieIntroDateSelectionSectionModel.getMenuModel().getItemToSelect();
            boolean z2 = itemToSelect != null && mAGenieIntroDateSelectionSectionModel.getWarning() == null;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVar3, androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            androidx.compose.ui.e eVar4 = eVar3;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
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
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            float f = 16;
            androidx.compose.ui.e eVarO = p2.o(androidx.compose.ui.e.a, x3.h.h(f), x3.h.h(20));
            boolean zP = mVarA.P(mAGenieIntroDateSelectionSectionModel);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.m0
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionSectionComposableKt.MAGenieIntroDateSelectionSectionComposable$lambda$0$0$0(mAGenieIntroDateSelectionSectionModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            oa.l(mAGenieIntroDateSelectionSectionModel.getHeading().getText(), g3.u.f(eVarO, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 20, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65532);
            List<MAGenieIntroMenuItemInfoModel> dateMenuItems = mAGenieIntroDateSelectionSectionModel.getMenuModel().getDateMenuItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dateMenuItems, 10));
            Iterator<T> it = dateMenuItems.iterator();
            while (it.hasNext()) {
                arrayList.add(((MAGenieIntroMenuItemInfoModel) it.next()).getDisplayTextWithAccessibility());
            }
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = p2.p(aVar2, x3.h.h(f), 0.0f, 2, (Object) null);
            String label = mAGenieIntroDateSelectionSectionModel.getMenuModel().getLabel();
            MAAssetType trailingIconAsset = mAGenieIntroDateSelectionSectionModel.getMenuModel().getTrailingIconAsset();
            MAGenieIntroMenuItemInfoModel itemToSelect2 = mAGenieIntroDateSelectionSectionModel.getMenuModel().getItemToSelect();
            MAGenieIntroDateSelectionMenuConfig mAGenieIntroDateSelectionMenuConfig = new MAGenieIntroDateSelectionMenuConfig(arrayList, label, trailingIconAsset, itemToSelect2 != null ? itemToSelect2.getDisplayTextWithAccessibility() : null);
            boolean zP2 = mVarA.P(mAGenieIntroDateSelectionSectionModel);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.n0
                    public final Object invoke(Object obj) {
                        return MAGenieIntroDateSelectionSectionComposableKt.MAGenieIntroDateSelectionSectionComposable$lambda$0$2$0(mAGenieIntroDateSelectionSectionModel, (TextWithAccessibility) obj);
                    }
                };
                mVarA.G(objN2);
            }
            MAGenieIntroDateSelectionComposableKt.MAGenieIntroDateSelectionComposable(eVarP, mAGenieIntroDateSelectionMenuConfig, (Function1) objN2, mVarA, 6, 0);
            MAGenieIntroWarningModel warning = mAGenieIntroDateSelectionSectionModel.getWarning();
            if (warning == null) {
                mVarA.s(-1444102513);
                mVarA.q();
                i4 = 1;
                z = false;
            } else {
                mVarA.s(-1444102512);
                MAGenieIntroMenuSectionWarningConfig mAGenieIntroMenuSectionWarningConfig = new MAGenieIntroMenuSectionWarningConfig(warning.getTextWithAccessibility(), warning.getAssetType(), 0L, null, 12, null);
                i4 = 1;
                z = false;
                MAGenieIntroMenuSectionWarningComposableKt.MAGenieIntroMenuSectionWarningComposable(null, mAGenieIntroMenuSectionWarningConfig, mVarA, 0, 1);
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            float f2 = 24;
            androidx.compose.ui.e eVarI = i3.i(p2.o(i3.h(aVar2, 0.0f, i4, (Object) null), x3.h.h(f), x3.h.h(f2)), x3.h.h(44));
            int i6 = i4;
            TextWithAccessibility cta = mAGenieIntroDateSelectionSectionModel.getCta();
            boolean zP3 = mVarA.P(itemToSelect) | mVarA.P(mAGenieIntroDateSelectionSectionModel);
            Object objN3 = mVarA.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.o0
                    public final Object invoke() {
                        return MAGenieIntroDateSelectionSectionComposableKt.MAGenieIntroDateSelectionSectionComposable$lambda$0$4$0(itemToSelect, mAGenieIntroDateSelectionSectionModel);
                    }
                };
                mVarA.G(objN3);
            }
            MADrawableSpecButtonComposableKt.MADrawableSpecButtonComposable(eVarI, cta, z2, null, (Function0) objN3, mVarA, 0, 8);
            mVarA = mVarA;
            final TextWithAccessibility priceDisclaimer = mAGenieIntroDateSelectionSectionModel.getPriceDisclaimer();
            if (priceDisclaimer == null) {
                mVarA.s(-1443333031);
            } else {
                mVarA.s(-1443333030);
                if (priceDisclaimer.getText().length() > 0) {
                    mVarA.s(-1736248253);
                    androidx.compose.ui.e eVarR = p2.r(p2.p(aVar2, x3.h.h(f), 0.0f, 2, (Object) null), 0.0f, 0.0f, 0.0f, x3.h.h(f2), 7, (Object) null);
                    boolean zP4 = mVarA.P(priceDisclaimer);
                    Object objN4 = mVarA.N();
                    if (zP4 || objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.p0
                            public final Object invoke(Object obj) {
                                return MAGenieIntroDateSelectionSectionComposableKt.MAGenieIntroDateSelectionSectionComposable$lambda$0$5$0$0(priceDisclaimer, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    oa.l(priceDisclaimer.getText(), g3.u.f(eVarR, z, (Function1) objN4, i6, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65532);
                    mVarA = mVarA;
                } else {
                    mVarA.s(-1740236806);
                }
                mVarA.q();
                Unit unit2 = Unit.INSTANCE;
            }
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.q0
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionSectionComposableKt.MAGenieIntroDateSelectionSectionComposable$lambda$1(eVar2, mAGenieIntroDateSelectionSectionModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionSectionComposable$lambda$0$0$0(MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAGenieIntroDateSelectionSectionModel.getHeading().getAccessibilityText());
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionSectionComposable$lambda$0$2$0(MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, TextWithAccessibility textWithAccessibility) {
        Object next;
        Intrinsics.checkNotNullParameter(textWithAccessibility, "item");
        Iterator<T> it = mAGenieIntroDateSelectionSectionModel.getMenuModel().getDateMenuItems().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((MAGenieIntroMenuItemInfoModel) next).getDisplayTextWithAccessibility(), textWithAccessibility));
        MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel = (MAGenieIntroMenuItemInfoModel) next;
        if (mAGenieIntroMenuItemInfoModel != null) {
            mAGenieIntroDateSelectionSectionModel.getMenuSelectionListener().invoke(mAGenieIntroMenuItemInfoModel);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionSectionComposable$lambda$0$4$0(MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel, MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel) {
        LocalDate date;
        if (mAGenieIntroMenuItemInfoModel != null && (date = mAGenieIntroMenuItemInfoModel.getDate()) != null) {
            mAGenieIntroDateSelectionSectionModel.getCtaAction().invoke(date);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionSectionComposable$lambda$0$5$0$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionSectionComposable$lambda$1(androidx.compose.ui.e eVar, MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroDateSelectionSectionComposable(eVar, mAGenieIntroDateSelectionSectionModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAGenieIntroDateSelectionSectionComposablePreview(@NotNull final MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mAGenieIntroDateSelectionSectionModel, "config");
        n1.m mVarA = mVar.A(-1030030574);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAGenieIntroDateSelectionSectionModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1030030574, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionSectionComposablePreview (MAGenieIntroDateSelectionSectionComposable.kt:150)");
            }
            MAGenieIntroDateSelectionSectionComposable(null, mAGenieIntroDateSelectionSectionModel, mVarA, (i2 << 3) & 112, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.l0
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroDateSelectionSectionComposableKt.MAGenieIntroDateSelectionSectionComposablePreview$lambda$0(mAGenieIntroDateSelectionSectionModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroDateSelectionSectionComposablePreview$lambda$0(MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, int i, n1.m mVar, int i2) {
        MAGenieIntroDateSelectionSectionComposablePreview(mAGenieIntroDateSelectionSectionModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
