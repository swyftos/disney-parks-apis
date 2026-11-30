package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.draw.d;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.oa;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardParkPickerComposableKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import f0.l;
import g3.g0;
import g3.j;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerModel;", MMEConstants.ML_MODEL, "", "OrionTipBoardParkPickerComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerModel;Ln1/m;II)V", "Lkotlin/Function0;", "refreshListener", "OrionTipBoardPTRAccessibilityComposable", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "header", "subHeader", "changePark", "OrionTipBoardSelectedParkInformationComposable", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;I)V", "PreviewOrionTipBoardParkPickerComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerModel;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardParkPickerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardParkPickerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,202:1\n87#2:203\n84#2,9:204\n94#2:301\n87#2:329\n84#2,9:330\n94#2:371\n80#3,6:213\n87#3,3:228\n90#3,2:237\n80#3,6:266\n87#3,3:281\n90#3,2:290\n94#3:296\n94#3:300\n80#3,6:339\n87#3,3:354\n90#3,2:363\n94#3:370\n391#4,9:219\n400#4:239\n391#4,9:272\n400#4:292\n401#4,2:294\n401#4,2:298\n391#4,9:345\n400#4:365\n401#4,2:368\n4360#5,6:231\n4360#5,6:284\n4360#5,6:357\n113#6:240\n113#6:241\n113#6:242\n113#6:243\n113#6:293\n113#6:309\n113#6:328\n113#6:366\n113#6:367\n1282#7,6:244\n1282#7,6:250\n1282#7,6:303\n1282#7,6:310\n1282#7,6:316\n1282#7,6:322\n99#8:256\n96#8,9:257\n106#8:297\n75#9:302\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardParkPickerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerComposableKt\n*L\n49#1:203\n49#1:204,9\n49#1:301\n120#1:329\n120#1:330,9\n120#1:371\n49#1:213,6\n49#1:228,3\n49#1:237,2\n57#1:266,6\n57#1:281,3\n57#1:290,2\n57#1:296\n49#1:300\n120#1:339,6\n120#1:354,3\n120#1:363,2\n120#1:370\n49#1:219,9\n49#1:239\n57#1:272,9\n57#1:292\n57#1:294,2\n49#1:298,2\n120#1:345,9\n120#1:365\n120#1:368,2\n49#1:231,6\n57#1:284,6\n120#1:357,6\n61#1:240\n62#1:241\n63#1:242\n64#1:243\n77#1:293\n99#1:309\n122#1:328\n137#1:366\n138#1:367\n67#1:244,6\n71#1:250,6\n93#1:303,6\n101#1:310,6\n108#1:316,6\n103#1:322,6\n57#1:256\n57#1:257,9\n57#1:297\n92#1:302\n*E\n"})
public final class OrionTipBoardParkPickerComposableKt {
    private static final void OrionTipBoardPTRAccessibilityComposable(final Function0<Unit> function0, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(1634344675);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1634344675, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardPTRAccessibilityComposable (OrionTipBoardParkPickerComposable.kt:90)");
            }
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                Object systemService = context.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                objN = new MADefaultAccessibilityManager((AccessibilityManager) systemService);
                mVarA.G(objN);
            }
            final MADefaultAccessibilityManager mADefaultAccessibilityManager = (MADefaultAccessibilityManager) objN;
            e eVarD = h.d(i3.i(i3.h(e.a, 0.0f, 1, (Object) null), x3.h.h(16)), i0.b.i(), (x1) null, 2, (Object) null);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: n00.x
                    public final Object invoke(Object obj) {
                        return OrionTipBoardParkPickerComposableKt.OrionTipBoardPTRAccessibilityComposable$lambda$1$0((g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarC = u.c(eVarD, (Function1) objN2);
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = l.a();
                mVarA.G(objN3);
            }
            f0.m mVar2 = (f0.m) objN3;
            boolean zP = mVarA.P(mADefaultAccessibilityManager) | ((i2 & 14) == 4);
            Object objN4 = mVarA.N();
            if (zP || objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: n00.y
                    public final Object invoke() {
                        return OrionTipBoardParkPickerComposableKt.OrionTipBoardPTRAccessibilityComposable$lambda$3$0(mADefaultAccessibilityManager, function0);
                    }
                };
                mVarA.G(objN4);
            }
            l3.a(z.f(eVarC, mVar2, (e1) null, false, (String) null, (j) null, (Function0) objN4, 28, (Object) null), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.z
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardParkPickerComposableKt.OrionTipBoardPTRAccessibilityComposable$lambda$4(function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardPTRAccessibilityComposable$lambda$1$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardPTRAccessibilityComposable$lambda$3$0(MADefaultAccessibilityManager mADefaultAccessibilityManager, Function0 function0) {
        if (mADefaultAccessibilityManager.isScreenReaderOn()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardPTRAccessibilityComposable$lambda$4(Function0 function0, int i, m mVar, int i2) {
        OrionTipBoardPTRAccessibilityComposable(function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrionTipBoardParkPickerComposable(@Nullable e eVar, @NotNull final OrionTipBoardParkPickerModel orionTipBoardParkPickerModel, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        final e eVar3;
        Intrinsics.checkNotNullParameter(orionTipBoardParkPickerModel, MMEConstants.ML_MODEL);
        m mVarA = mVar.A(-482073683);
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
            i3 |= mVarA.P(orionTipBoardParkPickerModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-482073683, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardParkPickerComposable (OrionTipBoardParkPickerComposable.kt:47)");
            }
            e.a aVar = e.a;
            e eVarB = d.b(aVar, q80.d.g(orionTipBoardParkPickerModel.getBackground(), mVarA, 0), false, (b2.e) null, (x2.h) null, 0.0f, (j0) null, 62, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarB);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            OrionTipBoardPTRAccessibilityComposable(orionTipBoardParkPickerModel.getRefreshListener(), mVarA, 0);
            float f = 20;
            e eVarQ = p2.q(i3.h(eVar3, 0.0f, 1, (Object) null), x3.h.h(f), x3.h.h(0), x3.h.h(f), x3.h.h(16));
            Object objN = mVarA.N();
            m.a aVar4 = m.a;
            if (objN == aVar4.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            e eVarF = z.f(eVarQ, (f0.m) objN, (e1) null, false, (String) null, (j) null, orionTipBoardParkPickerModel.getChangeParkListener(), 28, (Object) null);
            Object objN2 = mVarA.N();
            if (objN2 == aVar4.a()) {
                objN2 = new Function1() { // from class: n00.b0
                    public final Object invoke(Object obj) {
                        return OrionTipBoardParkPickerComposableKt.OrionTipBoardParkPickerComposable$lambda$0$1$0((g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarE2 = u.e(eVarF, true, (Function1) objN2);
            d0 d0VarB = c3.b(jVar.j(), aVar2.l(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarE2);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            MAAssetComposableKt.MAAssetComposable(g3.a.b(i3.r(aVar, x3.h.h(80)), aVar2.i()), orionTipBoardParkPickerModel.getAsset(), (String) null, (x2.h) null, mVarA, 0, 12);
            OrionTipBoardSelectedParkInformationComposable(orionTipBoardParkPickerModel.getHeader(), orionTipBoardParkPickerModel.getSubHeader(), orionTipBoardParkPickerModel.getChangePark(), mVarA, 0);
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.c0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardParkPickerComposableKt.OrionTipBoardParkPickerComposable$lambda$1(eVar3, orionTipBoardParkPickerModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardParkPickerComposable$lambda$0$1$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardParkPickerComposable$lambda$1(e eVar, OrionTipBoardParkPickerModel orionTipBoardParkPickerModel, int i, int i2, m mVar, int i3) {
        OrionTipBoardParkPickerComposable(eVar, orionTipBoardParkPickerModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void OrionTipBoardSelectedParkInformationComposable(final TextWithAccessibility textWithAccessibility, final TextWithAccessibility textWithAccessibility2, final TextWithAccessibility textWithAccessibility3, m mVar, final int i) {
        int i2;
        m mVar2;
        m mVarA = mVar.A(-1138407969);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(textWithAccessibility2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(textWithAccessibility3) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-1138407969, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardSelectedParkInformationComposable (OrionTipBoardParkPickerComposable.kt:118)");
            }
            e.a aVar = e.a;
            e eVarR = p2.r(aVar, x3.h.h(10), x3.h.h(6), 0.0f, 0.0f, 12, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarR);
            g.a aVar2 = g.k0;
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            mVar2 = mVarA;
            oa.l(textWithAccessibility.getText(), (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 0, 0, 65534);
            float f = 5;
            e eVarR2 = p2.r(aVar, 0.0f, x3.h.h(f), 0.0f, x3.h.h(f), 5, (Object) null);
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            oa.l(textWithAccessibility2.getText(), eVarR2, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 48, 0, 65532);
            oa.l(textWithAccessibility3.getText(), (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 0, 0, 65534);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.a0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardParkPickerComposableKt.OrionTipBoardSelectedParkInformationComposable$lambda$1(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardSelectedParkInformationComposable$lambda$1(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, m mVar, int i2) {
        OrionTipBoardSelectedParkInformationComposable(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewOrionTipBoardParkPickerComposable(@NotNull final OrionTipBoardParkPickerModel orionTipBoardParkPickerModel, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionTipBoardParkPickerModel, MMEConstants.ML_MODEL);
        m mVarA = mVar.A(2105986932);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionTipBoardParkPickerModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(2105986932, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.PreviewOrionTipBoardParkPickerComposable (OrionTipBoardParkPickerComposable.kt:196)");
            }
            OrionTipBoardParkPickerComposable(null, orionTipBoardParkPickerModel, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.d0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardParkPickerComposableKt.PreviewOrionTipBoardParkPickerComposable$lambda$0(orionTipBoardParkPickerModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrionTipBoardParkPickerComposable$lambda$0(OrionTipBoardParkPickerModel orionTipBoardParkPickerModel, int i, m mVar, int i2) {
        PreviewOrionTipBoardParkPickerComposable(orionTipBoardParkPickerModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
