package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import com.looksery.sdk.touch.Gestures;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aC\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022 \u0010\b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$UnavailablePark;", "item", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "selectedItem", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/z0;", "radioAssetMap", "", "UnavailableParkItem", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$UnavailablePark;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;Ljava/util/Map;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUnavailableParkItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnavailableParkItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UnavailableParkItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,74:1\n113#2:75\n113#2:76\n113#2:114\n113#2:115\n113#2:116\n113#2:117\n99#3:77\n96#3,9:78\n106#3:162\n80#4,6:87\n87#4,3:102\n90#4,2:111\n80#4,6:128\n87#4,3:143\n90#4,2:152\n94#4:157\n94#4:161\n391#5,9:93\n400#5:113\n391#5,9:134\n400#5,3:154\n401#5,2:159\n4360#6,6:105\n4360#6,6:146\n87#7:118\n84#7,9:119\n94#7:158\n*S KotlinDebug\n*F\n+ 1 UnavailableParkItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UnavailableParkItemKt\n*L\n34#1:75\n35#1:76\n46#1:114\n49#1:115\n53#1:116\n55#1:117\n31#1:77\n31#1:78,9\n31#1:162\n31#1:87,6\n31#1:102,3\n31#1:111,2\n56#1:128,6\n56#1:143,3\n56#1:152,2\n56#1:157\n31#1:161\n31#1:93,9\n31#1:113\n56#1:134,9\n56#1:154,3\n31#1:159,2\n31#1:105,6\n56#1:146,6\n56#1:118\n56#1:119,9\n56#1:158\n*E\n"})
public final class UnavailableParkItemKt {
    public static final void UnavailableParkItem(@NotNull final ParkSelectItem.UnavailablePark unavailablePark, @Nullable final ParkSelectItem parkSelectItem, @NotNull final Map<Pair<Boolean, Boolean>, ? extends z0> map, @Nullable n1.m mVar, final int i) {
        int i2;
        int i3;
        androidx.compose.ui.e eVar;
        Intrinsics.checkNotNullParameter(unavailablePark, "item");
        Intrinsics.checkNotNullParameter(map, "radioAssetMap");
        n1.m mVarA = mVar.A(663341966);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(unavailablePark) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(parkSelectItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(map) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(663341966, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.UnavailableParkItem (UnavailableParkItem.kt:29)");
            }
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarI = aVar.i();
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            float f = 20;
            androidx.compose.ui.e eVarA = f2.a.a(i3.h(p2.o(i3.i(eVar2, x3.h.h(98)), x3.h.h(16), x3.h.h(f)), 0.0f, 1, (Object) null), 0.2f);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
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
            z0 z0Var = map.get(TuplesKt.to(Boolean.valueOf(Intrinsics.areEqual(unavailablePark, parkSelectItem)), Boolean.FALSE));
            if (z0Var == null) {
                mVarA.s(-1796878406);
                mVarA.q();
                eVar = eVar2;
                i3 = 48;
            } else {
                mVarA.s(-1796878405);
                i3 = 48;
                eVar = eVar2;
                d1.g(z0Var, (String) null, i3.r(eVar2, x3.h.h(f)), (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, mVarA, 432, 248);
                mVarA.q();
            }
            l3.a(i3.w(eVar, x3.h.h(10)), mVarA, 6);
            float f2 = 58;
            MAAssetComposableKt.MAAssetComposable(i3.t(eVar, x3.h.h(f2), x3.h.h(f2)), unavailablePark.getAsset(), (String) null, (x2.h) null, mVarA, 6, 12);
            l3.a(i3.w(eVar, x3.h.h(15)), mVarA, 6);
            b2.e.b bVarK = aVar.k();
            androidx.compose.ui.e eVarG = i3.g(eVar, 0.7f);
            d0 d0VarA = c0.a(jVar.k(), bVarK, mVarA, i3);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarG);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g0 g0Var = g0.a;
            oa.l(unavailablePark.getTitle().getText(), (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 2, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 0, 3072, 57342);
            mVarA = mVarA;
            mVarA.i();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.x
                public final Object invoke(Object obj, Object obj2) {
                    return UnavailableParkItemKt.UnavailableParkItem$lambda$1(unavailablePark, parkSelectItem, map, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UnavailableParkItem$lambda$1(ParkSelectItem.UnavailablePark unavailablePark, ParkSelectItem parkSelectItem, Map map, int i, n1.m mVar, int i2) {
        UnavailableParkItem(unavailablePark, parkSelectItem, map, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
