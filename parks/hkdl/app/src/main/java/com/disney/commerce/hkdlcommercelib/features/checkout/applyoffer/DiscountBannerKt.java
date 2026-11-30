package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountBannerKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import j70.c;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.l;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import u2.d0;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"DiscountBanner", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerDisplayModel;", "onClickApply", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerDisplayModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PreviewDiscountBanner", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiscountBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscountBanner.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,109:1\n70#2:110\n67#2,9:111\n77#2:236\n80#3,6:120\n87#3,3:135\n90#3,2:144\n80#3,6:158\n87#3,3:173\n90#3,2:182\n80#3,6:196\n87#3,3:211\n90#3,2:220\n94#3:227\n94#3:231\n94#3:235\n391#4,9:126\n400#4:146\n391#4,9:164\n400#4:184\n391#4,9:202\n400#4:222\n401#4,2:225\n401#4,2:229\n401#4,2:233\n4360#5,6:138\n4360#5,6:176\n4360#5,6:214\n113#6:147\n113#6:185\n113#6:223\n113#6:224\n87#7:148\n84#7,9:149\n94#7:232\n99#8:186\n96#8,9:187\n106#8:228\n1282#9,6:237\n*S KotlinDebug\n*F\n+ 1 DiscountBanner.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerKt\n*L\n37#1:110\n37#1:111,9\n37#1:236\n37#1:120,6\n37#1:135,3\n37#1:144,2\n47#1:158,6\n47#1:173,3\n47#1:182,2\n61#1:196,6\n61#1:211,3\n61#1:220,2\n61#1:227\n47#1:231\n37#1:235\n37#1:126,9\n37#1:146\n47#1:164,9\n47#1:184\n61#1:202,9\n61#1:222\n61#1:225,2\n47#1:229,2\n37#1:233,2\n37#1:138,6\n47#1:176,6\n61#1:214,6\n49#1:147\n60#1:185\n85#1:223\n88#1:224\n47#1:148\n47#1:149,9\n47#1:232\n61#1:186\n61#1:187,9\n61#1:228\n107#1:237,6\n*E\n"})
public final class DiscountBannerKt {
    public static final void DiscountBanner(final Modifier modifier, final DiscountBannerDisplayModel discountBannerDisplayModel, Function0<Unit> function0, Composer composer, int i) {
        int i2;
        final int i3;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(discountBannerDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function0, "onClickApply");
        Composer composerD = composer.D(312704291);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(discountBannerDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function0) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(312704291, i2, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountBanner (DiscountBanner.kt:35)");
            }
            Modifier modifierD = h.d(modifier, a.a(c.hyperion_cool_gray_000, composerD, 0), (x1) null, 2, (Object) null);
            e.a aVar = e.a;
            d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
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
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            v vVar = v.a;
            i2.d dVarC = b3.d.c(discountBannerDisplayModel.getBackgroundImageRes(), composerD, 0);
            u2.h hVarE = u2.h.a.e();
            e eVarF = aVar.f();
            Modifier.a aVar3 = Modifier.a;
            d1.c(dVarC, (String) null, vVar.j(aVar3), eVarF, hVarE, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 27696, 96);
            float f = 16;
            Modifier modifierO = o2.o(aVar3, u3.h.h(f), u3.h.h(f));
            i iVar = i.a;
            d0 d0VarA = b0.a(iVar.k(), aVar.k(), composerD, 0);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO);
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
            q3.b(composerA2, d0VarA, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            f0 f0Var = f0.a;
            String title = discountBannerDisplayModel.getTitle();
            l lVarB = m.b(new k[]{s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
            k3.d0.a aVar4 = k3.d0.b;
            af.g(title, aVar3, a.a(R.color.hyperion_slate_900, composerD, 0), (i3) null, w.f(16), (y) null, aVar4.b(), lVarB, 0L, (r3.k) null, (j) null, w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597488, 48, 259880);
            float f2 = 8;
            j3.a(g3.r(aVar3, u3.h.h(f2)), composerD, 6);
            e.c cVarI = aVar.i();
            i3 = i;
            Modifier modifierF = z.f(g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), (e0.m) null, (e1) null, false, (String) null, (d3.j) null, function0, 28, (Object) null);
            DiscountBannerAccessibility accessibility = discountBannerDisplayModel.getAccessibility();
            Modifier semanticsDescription = ViewKt.setSemanticsDescription(modifierF, accessibility != null ? accessibility.getBannerRedirectBtnContentDescription() : null);
            d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
            int iHashCode3 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, semanticsDescription);
            Function0 function0A3 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarB, aVar2.e());
            q3.b(composerA3, c0VarI3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar2.f());
            f3 f3Var = f3.a;
            String subtitle = discountBannerDisplayModel.getSubtitle();
            l lVarB2 = m.b(new k[]{s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
            k3.d0 d0VarB2 = aVar4.b();
            long jF = w.f(16);
            long jF2 = w.f(24);
            long jA = a.a(c.hyperion_blue_700, composerD, 0);
            DiscountBannerAccessibility accessibility2 = discountBannerDisplayModel.getAccessibility();
            function1 = function0;
            af.g(subtitle, ViewKt.setSemanticsDescription(aVar3, accessibility2 != null ? accessibility2.getBannerRedirectTextContentDescription() : null), jA, (i3) null, jF, (y) null, d0VarB2, lVarB2, 0L, (r3.k) null, (j) null, jF2, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
            composerD = composerD;
            j3.a(g3.r(aVar3, u3.h.h(f2)), composerD, 6);
            d1.c(b3.d.c(R.drawable.next_light, composerD, 0), "Voucher icon", f3Var.b(g3.t(aVar3, u3.h.h(f), u3.h.h(f)), aVar.i()), (e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 48, 120);
            composerD.l();
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            i3 = i;
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk.w
                public final Object invoke(Object obj, Object obj2) {
                    return DiscountBannerKt.DiscountBanner$lambda$1(modifier, discountBannerDisplayModel, function1, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountBanner$lambda$1(Modifier modifier, DiscountBannerDisplayModel discountBannerDisplayModel, Function0 function0, int i, Composer composer, int i2) {
        DiscountBanner(modifier, discountBannerDisplayModel, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewDiscountBanner(Composer composer, final int i) {
        Composer composerD = composer.D(-665794614);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-665794614, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.PreviewDiscountBanner (DiscountBanner.kt:99)");
            }
            Modifier.a aVar = Modifier.a;
            DiscountBannerDisplayModel discountBannerDisplayModel = new DiscountBannerDisplayModel("Change to use membership offer?", "Apply membership", 0, null, 12, null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: mk.x
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            DiscountBanner(aVar, discountBannerDisplayModel, (Function0) objO, composerD, 390);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk.y
                public final Object invoke(Object obj, Object obj2) {
                    return DiscountBannerKt.PreviewDiscountBanner$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewDiscountBanner$lambda$1(int i, Composer composer, int i2) {
        PreviewDiscountBanner(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
