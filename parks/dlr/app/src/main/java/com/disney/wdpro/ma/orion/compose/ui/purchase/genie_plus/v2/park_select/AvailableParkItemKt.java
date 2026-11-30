package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import android.content.Context;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001ak\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022 \u0010\b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0010\u001a\u00020\n2\u0016\b\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;", "item", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "selectedItem", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/z0;", "radioAssetMap", "Lkotlin/Function1;", "", "onChangeState", "onLinkPressed", "AvailableParkItem", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "stateAndSelectedItem", "Preview_AvailableParkItem", "(Lkotlin/Pair;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvailableParkItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvailableParkItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/AvailableParkItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,173:1\n113#2:174\n113#2:175\n113#2:219\n113#2:220\n113#2:221\n113#2:222\n113#2:223\n113#2:277\n1282#3,6:176\n1282#3,6:261\n1282#3,6:267\n1282#3,6:325\n1282#3,6:331\n1282#3,6:337\n1282#3,6:343\n99#4:182\n96#4,9:183\n106#4:322\n80#5,6:192\n87#5,3:207\n90#5,2:216\n80#5,6:234\n87#5,3:249\n90#5,2:258\n94#5:275\n80#5,6:288\n87#5,3:303\n90#5,2:312\n94#5:317\n94#5:321\n391#6,9:198\n400#6:218\n391#6,9:240\n400#6:260\n401#6,2:273\n391#6,9:294\n400#6,3:314\n401#6,2:319\n4360#7,6:210\n4360#7,6:252\n4360#7,6:306\n87#8:224\n84#8,9:225\n94#8:276\n87#8:278\n84#8,9:279\n94#8:318\n75#9:323\n75#9:324\n*S KotlinDebug\n*F\n+ 1 AvailableParkItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/AvailableParkItemKt\n*L\n47#1:174\n49#1:175\n63#1:219\n64#1:220\n67#1:221\n71#1:222\n73#1:223\n121#1:277\n52#1:176,6\n111#1:261,6\n112#1:267,6\n154#1:325,6\n156#1:331,6\n165#1:337,6\n166#1:343,6\n44#1:182\n44#1:183,9\n44#1:322\n44#1:192,6\n44#1:207,3\n44#1:216,2\n74#1:234,6\n74#1:249,3\n74#1:258,2\n74#1:275\n119#1:288,6\n119#1:303,3\n119#1:312,2\n119#1:317\n44#1:321\n44#1:198,9\n44#1:218\n74#1:240,9\n74#1:260\n74#1:273,2\n119#1:294,9\n119#1:314,3\n44#1:319,2\n44#1:210,6\n74#1:252,6\n119#1:306,6\n74#1:224\n74#1:225,9\n74#1:276\n119#1:278\n119#1:279,9\n119#1:318\n152#1:323\n153#1:324\n*E\n"})
public final class AvailableParkItemKt {
    public static final void AvailableParkItem(@NotNull final ParkSelectItem.AvailablePark availablePark, @Nullable final ParkSelectItem parkSelectItem, @NotNull final Map<Pair<Boolean, Boolean>, ? extends z0> map, @NotNull final Function1<? super ParkSelectItem.AvailablePark, Unit> function1, @NotNull final Function1<? super ParkSelectItem.AvailablePark, Unit> function2, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVar3;
        androidx.compose.ui.e eVar;
        MAHyperionTypography.Companion companion;
        boolean z;
        Intrinsics.checkNotNullParameter(availablePark, "item");
        Intrinsics.checkNotNullParameter(map, "radioAssetMap");
        Intrinsics.checkNotNullParameter(function1, "onChangeState");
        Intrinsics.checkNotNullParameter(function2, "onLinkPressed");
        n1.m mVarA = mVar.A(2041940685);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(availablePark) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(parkSelectItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(map) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function1) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2041940685, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.AvailableParkItem (AvailableParkItem.kt:42)");
            }
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarL = aVar.l();
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            float f = 20;
            androidx.compose.ui.e eVarO = p2.o(i3.h(i3.k(eVar2, x3.h.h(98), 0.0f, 2, (Object) null), 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f));
            boolean zAreEqual = Intrinsics.areEqual(availablePark, parkSelectItem);
            g3.j jVarJ = g3.j.j(g3.j.b.f());
            boolean zP = ((i2 & 7168) == 2048) | mVarA.P(availablePark);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.d
                    public final Object invoke() {
                        return AvailableParkItemKt.AvailableParkItem$lambda$0$0(function1, availablePark);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.selection.a.d(eVarO, zAreEqual, false, jVarJ, (f0.m) null, (Function0) objN, 10, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            d0 d0VarB = c3.b(jVar.j(), cVarL, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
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
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            z0 z0Var = map.get(TuplesKt.to(Boolean.valueOf(Intrinsics.areEqual(availablePark, parkSelectItem)), Boolean.TRUE));
            if (z0Var == null) {
                mVarA.s(329050289);
                mVarA.q();
                mVar3 = mVarA;
            } else {
                mVarA.s(329050290);
                d1.g(z0Var, (String) null, i3.r(p2.r(eVar2, 0.0f, x3.h.h(f), 0.0f, 0.0f, 13, (Object) null), x3.h.h(f)), (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, mVarA, 432, 248);
                mVar3 = mVarA;
                Unit unit = Unit.INSTANCE;
                mVar3.q();
            }
            l3.a(i3.w(eVar2, x3.h.h(10)), mVar3, 6);
            float f2 = 58;
            MAAssetComposableKt.MAAssetComposable(i3.t(eVar2, x3.h.h(f2), x3.h.h(f2)), availablePark.getAsset(), (String) null, (x2.h) null, mVar3, 6, 12);
            l3.a(i3.w(eVar2, x3.h.h(15)), mVar3, 6);
            androidx.compose.ui.e eVarB = g3Var.b(i3.g(eVar2, 0.7f), aVar.i());
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVar3, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar3, 0));
            i0 i0VarF2 = mVar3.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar3, eVarB);
            Function0 function0A2 = aVar2.a();
            if (mVar3.B() == null) {
                n1.h.d();
            }
            mVar3.k();
            if (mVar3.z()) {
                mVar3.T(function0A2);
            } else {
                mVar3.g();
            }
            n1.m mVarA3 = z4.a(mVar3);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g0 g0Var = g0.a;
            String text = availablePark.getTitle().getText();
            MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(text, (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 2, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar3, 0, 3072, 57342);
            TextWithAccessibility description = availablePark.getDescription();
            String text2 = description != null ? description.getText() : null;
            if (text2 == null) {
                mVar3.s(298209817);
                mVar3.q();
                g3Var = g3Var;
                i2 = i2;
                eVar = eVar2;
                companion = companion2;
                z = true;
            } else {
                mVar3.s(298209818);
                if (text2.length() > 0) {
                    mVar3.s(2103317297);
                    n1.m mVar4 = mVar3;
                    companion = companion2;
                    eVar = eVar2;
                    z = true;
                    oa.l(text2, (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar4, 0, 0, 65534);
                    mVar3 = mVar4;
                } else {
                    eVar = eVar2;
                    companion = companion2;
                    z = true;
                    mVar3.s(2099559353);
                }
                mVar3.q();
                Unit unit2 = Unit.INSTANCE;
                mVar3.q();
            }
            String text3 = availablePark.getLink().getText();
            n1.m mVar5 = mVar3;
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null);
            boolean zP2 = mVar5.P(availablePark) | ((i2 & 57344) == 16384 ? z : false);
            Object objN2 = mVar5.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.e
                    public final Object invoke() {
                        return AvailableParkItemKt.AvailableParkItem$lambda$1$1$1$0(function2, availablePark);
                    }
                };
                mVar5.G(objN2);
            }
            androidx.compose.ui.e eVar3 = eVar;
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVar3, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
            boolean zP3 = mVar5.P(availablePark);
            Object objN3 = mVar5.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.f
                    public final Object invoke(Object obj) {
                        return AvailableParkItemKt.AvailableParkItem$lambda$1$1$2$0(availablePark, (g3.g0) obj);
                    }
                };
                mVar5.G(objN3);
            }
            oa.l(text3, g3.u.c(eVarJ, (Function1) objN3), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar5, 0, 0, 65532);
            mVar5.i();
            l3.a(f3.d(g3Var, eVar3, 1.0f, false, 2, (Object) null), mVar5, 0);
            androidx.compose.ui.e eVarR = p2.r(eVar3, 0.0f, x3.h.h(6), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarA2 = c0.a(jVar.k(), aVar.k(), mVar5, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar5, 0));
            i0 i0VarF3 = mVar5.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar5, eVarR);
            Function0 function0A3 = aVar2.a();
            if (mVar5.B() == null) {
                n1.h.d();
            }
            mVar5.k();
            if (mVar5.z()) {
                mVar5.T(function0A3);
            } else {
                mVar5.g();
            }
            n1.m mVarA4 = z4.a(mVar5);
            z4.b(mVarA4, d0VarA2, aVar2.e());
            z4.b(mVarA4, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar2.f());
            mVar2 = mVar5;
            oa.l(availablePark.getPrice().getText(), (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 20, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 30, 8, (Object) null), mVar2, 0, 0, 65534);
            oa.l(availablePark.getPricePerLabel().getText(), (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 18, 8, (Object) null), mVar2, 0, 0, 65534);
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.g
                public final Object invoke(Object obj, Object obj2) {
                    return AvailableParkItemKt.AvailableParkItem$lambda$2(availablePark, parkSelectItem, map, function1, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvailableParkItem$lambda$0$0(Function1 function1, ParkSelectItem.AvailablePark availablePark) {
        function1.invoke(availablePark);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvailableParkItem$lambda$1$1$1$0(Function1 function1, ParkSelectItem.AvailablePark availablePark) {
        function1.invoke(availablePark);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvailableParkItem$lambda$1$1$2$0(ParkSelectItem.AvailablePark availablePark, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, availablePark.getLink().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvailableParkItem$lambda$2(ParkSelectItem.AvailablePark availablePark, ParkSelectItem parkSelectItem, Map map, Function1 function1, Function1 function2, int i, n1.m mVar, int i2) {
        AvailableParkItem(availablePark, parkSelectItem, map, function1, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Preview_AvailableParkItem(@NotNull final Pair<? extends ParkSelectItem, ? extends ParkSelectItem> pair, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(pair, "stateAndSelectedItem");
        n1.m mVarA = mVar.A(-1832529128);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(pair) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1832529128, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.Preview_AvailableParkItem (AvailableParkItem.kt:148)");
            }
            ParkSelectItem parkSelectItem = (ParkSelectItem) pair.component1();
            ParkSelectItem parkSelectItem2 = (ParkSelectItem) pair.component2();
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new RadioAssetMapHelper();
                mVarA.G(objN);
            }
            RadioAssetMapHelper radioAssetMapHelper = (RadioAssetMapHelper) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = radioAssetMapHelper.createRadioAssetMap(context, dVar);
                mVarA.G(objN2);
            }
            Map map = (Map) objN2;
            if (parkSelectItem instanceof ParkSelectItem.AvailablePark) {
                mVarA.s(454553967);
                ParkSelectItem.AvailablePark availablePark = (ParkSelectItem.AvailablePark) parkSelectItem;
                Object objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.a
                        public final Object invoke(Object obj) {
                            return AvailableParkItemKt.Preview_AvailableParkItem$lambda$2$0((ParkSelectItem.AvailablePark) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function1 function1 = (Function1) objN3;
                Object objN4 = mVarA.N();
                if (objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.b
                        public final Object invoke(Object obj) {
                            return AvailableParkItemKt.Preview_AvailableParkItem$lambda$3$0((ParkSelectItem.AvailablePark) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                AvailableParkItem(availablePark, parkSelectItem2, map, function1, (Function1) objN4, mVarA, 27648);
                mVarA.q();
            } else {
                mVarA.s(-123875972);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.c
                public final Object invoke(Object obj, Object obj2) {
                    return AvailableParkItemKt.Preview_AvailableParkItem$lambda$4(pair, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_AvailableParkItem$lambda$2$0(ParkSelectItem.AvailablePark availablePark) {
        Intrinsics.checkNotNullParameter(availablePark, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_AvailableParkItem$lambda$3$0(ParkSelectItem.AvailablePark availablePark) {
        Intrinsics.checkNotNullParameter(availablePark, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_AvailableParkItem$lambda$4(Pair pair, int i, n1.m mVar, int i2) {
        Preview_AvailableParkItem(pair, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
