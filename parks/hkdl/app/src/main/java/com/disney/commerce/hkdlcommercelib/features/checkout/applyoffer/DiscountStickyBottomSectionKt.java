package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountStickyBottomSectionKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.ButtonStyle;
import com.disney.commerce.hkdlcommercelib.features.voucher.LargeButtonKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"DiscountStickyBottomSection", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "isConfirmButtonEnabled", C4Constants.LogDomain.DEFAULT, "confirmButtonLabel", C4Constants.LogDomain.DEFAULT, "discountBannerDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerDisplayModel;", "onClickConfirm", "Lkotlin/Function0;", "onClickApply", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerDisplayModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiscountStickyBottomSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscountStickyBottomSection.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountStickyBottomSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,85:1\n87#2:86\n84#2,9:87\n94#2:183\n80#3,6:96\n87#3,3:111\n90#3,2:120\n80#3,6:140\n87#3,3:155\n90#3,2:164\n94#3:178\n94#3:182\n391#4,9:102\n400#4:122\n391#4,9:146\n400#4:166\n401#4,2:176\n401#4,2:180\n4360#5,6:114\n4360#5,6:158\n1282#6,6:123\n1282#6,6:168\n113#7:129\n113#7:167\n113#7:174\n113#7:175\n99#8:130\n96#8,9:131\n106#8:179\n*S KotlinDebug\n*F\n+ 1 DiscountStickyBottomSection.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountStickyBottomSectionKt\n*L\n35#1:86\n35#1:87,9\n35#1:183\n35#1:96,6\n35#1:111,3\n35#1:120,2\n57#1:140,6\n57#1:155,3\n57#1:164,2\n57#1:178\n35#1:182\n35#1:102,9\n35#1:122\n57#1:146,9\n57#1:166\n57#1:176,2\n35#1:180,2\n35#1:114,6\n57#1:158,6\n45#1:123,6\n71#1:168,6\n52#1:129\n65#1:167\n75#1:174\n78#1:175\n57#1:130\n57#1:131,9\n57#1:179\n*E\n"})
public final class DiscountStickyBottomSectionKt {
    public static final void DiscountStickyBottomSection(final Modifier modifier, final boolean z, final String str, final DiscountBannerDisplayModel discountBannerDisplayModel, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        boolean z2;
        DiscountBannerAccessibility accessibility;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "confirmButtonLabel");
        Intrinsics.checkNotNullParameter(function0, "onClickConfirm");
        Intrinsics.checkNotNullParameter(function1, "onClickApply");
        Composer composerD = composer.D(500024602);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= composerD.w(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(discountBannerDisplayModel) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function1) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i2) != 74898, i2 & 1)) {
            if (d.P()) {
                d.Y(500024602, i2, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountStickyBottomSection (DiscountStickyBottomSection.kt:33)");
            }
            Modifier modifierD = h.d(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null);
            i iVar = i.a;
            i.m mVarK = iVar.k();
            e.a aVar = e.a;
            d0 d0VarA = b0.a(mVarK, aVar.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierD);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            if (discountBannerDisplayModel == null) {
                composerD.v(-1781196257);
            } else {
                composerD.v(-1781196256);
                Modifier.a aVar3 = Modifier.a;
                boolean z3 = (458752 & i2) == 131072;
                Object objO = composerD.O();
                if (z3 || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: mk.z
                        public final Object invoke() {
                            return DiscountStickyBottomSectionKt.DiscountStickyBottomSection$lambda$0$0$0$0(function1);
                        }
                    };
                    composerD.I(objO);
                }
                DiscountBannerKt.DiscountBanner(aVar3, discountBannerDisplayModel, (Function0) objO, composerD, 6);
                Unit unit = Unit.INSTANCE;
            }
            composerD.t();
            Modifier.a aVar4 = Modifier.a;
            j3.a(h.d(g3.h(g3.i(aVar4, u3.h.h(1)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_300, composerD, 0), (x1) null, 2, (Object) null), composerD, 0);
            e.c cVarI = aVar.i();
            Modifier modifierH = g3.h(aVar4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierH);
            Function0 function0A2 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            f3 f3Var = f3.a;
            float f = 16;
            Modifier semanticsDescription = ViewKt.setSemanticsDescription(o2.n(g3.h(aVar4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f)), (discountBannerDisplayModel == null || (accessibility = discountBannerDisplayModel.getAccessibility()) == null) ? null : accessibility.getSubmitBtnContentDescription());
            ButtonStyle.Primary primary = ButtonStyle.Primary.INSTANCE;
            boolean z4 = (57344 & i2) == 16384;
            Object objO2 = composerD.O();
            if (z4 || objO2 == Composer.a.a()) {
                objO2 = new Function0() { // from class: mk.a0
                    public final Object invoke() {
                        return DiscountStickyBottomSectionKt.DiscountStickyBottomSection$lambda$0$1$0$0(function0);
                    }
                };
                composerD.I(objO2);
            }
            LargeButtonKt.LargeButton(semanticsDescription, primary, str, z2, (Function0) objO2, composerD, (i2 & 896) | 48 | ((i2 << 6) & 7168), 0);
            j3.a(g3.r(aVar4, u3.h.h(8)), composerD, 6);
            d1.c(b3.d.c(R.drawable.next_light, composerD, 0), "apply membership arrow icon", f3Var.b(g3.t(aVar4, u3.h.h(f), u3.h.h(f)), aVar.i()), (e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 48, 120);
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk.b0
                public final Object invoke(Object obj, Object obj2) {
                    return DiscountStickyBottomSectionKt.DiscountStickyBottomSection$lambda$1(modifier, z, str, discountBannerDisplayModel, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountStickyBottomSection$lambda$0$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountStickyBottomSection$lambda$0$1$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountStickyBottomSection$lambda$1(Modifier modifier, boolean z, String str, DiscountBannerDisplayModel discountBannerDisplayModel, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        DiscountStickyBottomSection(modifier, z, str, discountBannerDisplayModel, function0, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
