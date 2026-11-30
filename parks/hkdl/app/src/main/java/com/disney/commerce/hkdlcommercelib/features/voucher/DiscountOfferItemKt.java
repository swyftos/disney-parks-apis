package com.disney.commerce.hkdlcommercelib.features.voucher;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.extensions.ViewKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"DiscountOfferItem", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferDisplayModel;", "onSelected", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiscountOfferItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscountOfferItem.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferItemKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,113:1\n87#2:114\n83#2,10:115\n87#2:198\n83#2,10:199\n94#2:240\n94#2:248\n80#3,6:125\n87#3,3:140\n90#3,2:149\n80#3,6:169\n87#3,3:184\n90#3,2:193\n80#3,6:209\n87#3,3:224\n90#3,2:233\n94#3:239\n94#3:243\n94#3:247\n391#4,9:131\n400#4:151\n391#4,9:175\n400#4:195\n391#4,9:215\n400#4:235\n401#4,2:237\n401#4,2:241\n401#4,2:245\n4360#5,6:143\n4360#5,6:187\n4360#5,6:227\n113#6:152\n113#6:196\n113#6:197\n113#6:236\n1282#7,6:153\n99#8:159\n96#8,9:160\n106#8:244\n*S KotlinDebug\n*F\n+ 1 DiscountOfferItem.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferItemKt\n*L\n34#1:114\n34#1:115,10\n61#1:198\n61#1:199,10\n61#1:240\n34#1:248\n34#1:125,6\n34#1:140,3\n34#1:149,2\n35#1:169,6\n35#1:184,3\n35#1:193,2\n61#1:209,6\n61#1:224,3\n61#1:233,2\n61#1:239\n35#1:243\n34#1:247\n34#1:131,9\n34#1:151\n35#1:175,9\n35#1:195\n61#1:215,9\n61#1:235\n61#1:237,2\n35#1:241,2\n34#1:245,2\n34#1:143,6\n35#1:187,6\n61#1:227,6\n38#1:152\n48#1:196\n59#1:197\n94#1:236\n40#1:153,6\n35#1:159\n35#1:160,9\n35#1:244\n*E\n"})
public final class DiscountOfferItemKt {
    public static final void DiscountOfferItem(final DiscountOfferDisplayModel discountOfferDisplayModel, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        i2.d dVarC;
        Intrinsics.checkNotNullParameter(discountOfferDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function1, "onSelected");
        Composer composerD = composer.D(-1186032793);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(discountOfferDisplayModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1186032793, i2, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.DiscountOfferItem (DiscountOfferItem.kt:32)");
            }
            Modifier.a aVar = Modifier.a;
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            y1.e.c cVarI = aVar2.i();
            float f = 8;
            Modifier modifierO = o2.o(aVar, u3.h.h(16), u3.h.h(f));
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.f
                    public final Object invoke() {
                        return DiscountOfferItemKt.DiscountOfferItem$lambda$0$0$0(discountOfferDisplayModel, function1);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = androidx.compose.foundation.z.f(modifierO, (e0.m) null, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, (Function0) objO, 28, (Object) null);
            u2.d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f3 f3Var = f3.a;
            if (discountOfferDisplayModel.isImageVisible()) {
                composerD.v(-1527610298);
                float f2 = 20;
                Modifier modifierB = f3Var.b(g3.t(aVar, u3.h.h(f2), u3.h.h(f2)), aVar2.i());
                if (discountOfferDisplayModel.isSelected()) {
                    composerD.v(-1527398909);
                    dVarC = b3.d.c(discountOfferDisplayModel.getSelectedImageRes(), composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1527299647);
                    dVarC = b3.d.c(discountOfferDisplayModel.getUnselectedImageRes(), composerD, 0);
                    composerD.t();
                }
                DiscountOfferAccessibility accessibility = discountOfferDisplayModel.getAccessibility();
                i4 = 0;
                i3 = 1;
                androidx.compose.foundation.d1.c(dVarC, accessibility != null ? accessibility.getSelectionContentDescription() : null, modifierB, (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composerD, 0, 120);
            } else {
                i3 = 1;
                i4 = 0;
                composerD.v(-1529396735);
            }
            composerD.t();
            j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, i4);
            int iHashCode3 = Long.hashCode(k1.g.b(composerD, i4));
            k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, aVar);
            Function0 function0A3 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA2, aVar3.e());
            q3.b(composerA3, c0VarI3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar3.f());
            if (discountOfferDisplayModel.getTitle() == null) {
                composerD.v(-1197093525);
                composerD.t();
                i5 = i3;
            } else {
                composerD.v(-1197093524);
                DiscountOfferAccessibility accessibility2 = discountOfferDisplayModel.getAccessibility();
                Modifier semanticsDescription = ViewKt.setSemanticsDescription(aVar, accessibility2 != null ? accessibility2.getTitleContentDescription() : null);
                String title = discountOfferDisplayModel.getTitle();
                int iB = r3.v.a.b();
                int iF = r3.j.b.f();
                long jA = b3.a.a(j70.c.hyperion_slate_900, composerD, i4);
                k3.k[] kVarArr = new k3.k[i3];
                kVarArr[i4] = k3.s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null);
                i5 = i3;
                af.g(title, semanticsDescription, jA, (i3) null, u3.w.f(12), (k3.y) null, k3.d0.b.b(), k3.m.b(kVarArr), 0L, (r3.k) null, r3.j.h(iF), u3.w.f(18), iB, false, 1, 0, (Function1) null, (z2) null, composerD, 1597440, 25008, 238376);
                composerD = composerD;
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            if (discountOfferDisplayModel.getEmptyLabel() == null) {
                composerD.v(-1196260245);
                composerD.t();
                i6 = 0;
                str = null;
            } else {
                composerD.v(-1196260244);
                DiscountOfferAccessibility accessibility3 = discountOfferDisplayModel.getAccessibility();
                Modifier modifierH = g3.h(ViewKt.setSemanticsDescription(aVar, accessibility3 != null ? accessibility3.getEmptyContentDescription() : null), BitmapDescriptorFactory.HUE_RED, i5, (Object) null);
                String emptyLabel = discountOfferDisplayModel.getEmptyLabel();
                int iA = r3.j.b.a();
                long jA2 = b3.a.a(j70.c.hyperion_cool_gray_400, composerD, 0);
                k3.k[] kVarArr2 = new k3.k[i5];
                kVarArr2[0] = k3.s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                str = null;
                Composer composer3 = composerD;
                i6 = 0;
                af.g(emptyLabel, modifierH, jA2, (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(kVarArr2), 0L, (r3.k) null, r3.j.h(iA), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 258856);
                composerD = composer3;
                Unit unit2 = Unit.INSTANCE;
                composerD.t();
            }
            if (discountOfferDisplayModel.getSubtitle() == null) {
                composerD.v(-1195456477);
                composerD.t();
                composer2 = composerD;
            } else {
                composerD.v(-1195456476);
                j3.a(g3.r(aVar, u3.h.h(4)), composerD, 6);
                DiscountOfferAccessibility accessibility4 = discountOfferDisplayModel.getAccessibility();
                Modifier semanticsDescription2 = ViewKt.setSemanticsDescription(aVar, accessibility4 != null ? accessibility4.getSubtitleContentDescription() : str);
                int iB2 = r3.v.a.b();
                String subtitle = discountOfferDisplayModel.getSubtitle();
                int iF2 = r3.j.b.f();
                long jA3 = b3.a.a(j70.c.hyperion_cool_gray_700, composerD, i6);
                k3.k[] kVarArr3 = new k3.k[1];
                kVarArr3[i6] = k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                composer2 = composerD;
                af.g(subtitle, semanticsDescription2, jA3, (i3) null, u3.w.f(10), (k3.y) null, k3.d0.b.f(), k3.m.b(kVarArr3), 0L, (r3.k) null, r3.j.h(iF2), u3.w.f(12), iB2, false, 1, 0, (Function1) null, (z2) null, composer2, 1597440, 25008, 238376);
                Unit unit3 = Unit.INSTANCE;
                composer2.t();
            }
            composer2.l();
            composer2.l();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.g
                public final Object invoke(Object obj, Object obj2) {
                    return DiscountOfferItemKt.DiscountOfferItem$lambda$1(discountOfferDisplayModel, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountOfferItem$lambda$0$0$0(DiscountOfferDisplayModel discountOfferDisplayModel, Function1 function1) {
        if (discountOfferDisplayModel.getEmptyLabel() == null) {
            function1.invoke(discountOfferDisplayModel.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountOfferItem$lambda$1(DiscountOfferDisplayModel discountOfferDisplayModel, Function1 function1, int i, Composer composer, int i2) {
        DiscountOfferItem(discountOfferDisplayModel, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
