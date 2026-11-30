package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionLabelWithValue;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrionPaymentPriceInfoComposeKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import g3.u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "data", "", "MAOrionPaymentPriceInfoCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;Ln1/m;II)V", "TotalOrderCompose", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails$PricePaidDetailsWithAdditionalPricing;", "SubTotCompose", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails$PricePaidDetailsWithAdditionalPricing;Ln1/m;I)V", "TaxCompose", "MAOrionPaymentPriceInfoComposePreview", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAOrionPaymentPriceInfoCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAOrionPaymentPriceInfoCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrionPaymentPriceInfoComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,201:1\n113#2:202\n113#2:203\n113#2:204\n113#2:205\n113#2:289\n113#2:294\n113#2:337\n113#2:342\n113#2:385\n87#3:206\n84#3,9:207\n94#3:246\n80#4,6:216\n87#4,3:231\n90#4,2:240\n94#4:245\n80#4,6:262\n87#4,3:277\n90#4,2:286\n94#4:292\n80#4,6:310\n87#4,3:325\n90#4,2:334\n94#4:340\n80#4,6:358\n87#4,3:373\n90#4,2:382\n94#4:388\n391#5,9:222\n400#5,3:242\n391#5,9:268\n400#5:288\n401#5,2:290\n391#5,9:316\n400#5:336\n401#5,2:338\n391#5,9:364\n400#5:384\n401#5,2:386\n4360#6,6:234\n4360#6,6:280\n4360#6,6:328\n4360#6,6:376\n1282#7,6:247\n1282#7,6:295\n1282#7,6:343\n99#8:253\n97#8,8:254\n106#8:293\n99#8:301\n97#8,8:302\n106#8:341\n99#8:349\n97#8,8:350\n106#8:389\n*S KotlinDebug\n*F\n+ 1 MAOrionPaymentPriceInfoCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrionPaymentPriceInfoComposeKt\n*L\n36#1:202\n37#1:203\n38#1:204\n39#1:205\n80#1:289\n100#1:294\n117#1:337\n137#1:342\n153#1:385\n33#1:206\n33#1:207,9\n33#1:246\n33#1:216,6\n33#1:231,3\n33#1:240,2\n33#1:245\n61#1:262,6\n61#1:277,3\n61#1:286,2\n61#1:292\n97#1:310,6\n97#1:325,3\n97#1:334,2\n97#1:340\n134#1:358,6\n134#1:373,3\n134#1:382,2\n134#1:388\n33#1:222,9\n33#1:242,3\n61#1:268,9\n61#1:288\n61#1:290,2\n97#1:316,9\n97#1:336\n97#1:338,2\n134#1:364,9\n134#1:384\n134#1:386,2\n33#1:234,6\n61#1:280,6\n97#1:328,6\n134#1:376,6\n64#1:247,6\n101#1:295,6\n138#1:343,6\n61#1:253\n61#1:254,8\n61#1:293\n97#1:301\n97#1:302,8\n97#1:341\n134#1:349\n134#1:350,8\n134#1:389\n*E\n"})
public final class MAOrionPaymentPriceInfoComposeKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAOrionPaymentPriceInfoCompose(@Nullable e eVar, @NotNull final PricePaidDetails pricePaidDetails, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        e eVar2;
        int i3;
        final e eVar3;
        Intrinsics.checkNotNullParameter(pricePaidDetails, "data");
        m mVarA = mVar.A(1425766976);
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
            i3 |= mVarA.P(pricePaidDetails) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1425766976, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrionPaymentPriceInfoCompose (MAOrionPaymentPriceInfoCompose.kt:31)");
            }
            float f = 20;
            float f2 = 16;
            e eVarD = h.d(p2.q(eVar3, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), i0.b.k(), (x1) null, 2, (Object) null);
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarD);
            g.a aVar = g.k0;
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            if (pricePaidDetails instanceof PricePaidDetails.PricePaidDetailsWithAdditionalPricing) {
                mVarA.s(292345602);
                PricePaidDetails.PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing = (PricePaidDetails.PricePaidDetailsWithAdditionalPricing) pricePaidDetails;
                if (pricePaidDetailsWithAdditionalPricing.getSubTotal().getValue().length() > 0) {
                    mVarA.s(292396721);
                    SubTotCompose(pricePaidDetailsWithAdditionalPricing, mVarA, (i3 >> 3) & 14);
                } else {
                    mVarA.s(290412876);
                }
                mVarA.q();
                int i5 = (i3 >> 3) & 14;
                TaxCompose(pricePaidDetailsWithAdditionalPricing, mVarA, i5);
                TotalOrderCompose(pricePaidDetails, mVarA, i5);
                mVarA.q();
            } else {
                if (!(pricePaidDetails instanceof PricePaidDetails.PricePaidDetailsTotalOrderOnly)) {
                    mVarA.s(840712442);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(292592021);
                TotalOrderCompose(pricePaidDetails, mVarA, (i3 >> 3) & 14);
                mVarA.q();
            }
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
            w3VarC.a(new Function2() { // from class: rz.x
                public final Object invoke(Object obj, Object obj2) {
                    return MAOrionPaymentPriceInfoComposeKt.MAOrionPaymentPriceInfoCompose$lambda$1(eVar3, pricePaidDetails, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAOrionPaymentPriceInfoCompose$lambda$1(e eVar, PricePaidDetails pricePaidDetails, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        MAOrionPaymentPriceInfoCompose(eVar, pricePaidDetails, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAOrionPaymentPriceInfoComposePreview(@Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        m mVarA = mVar.A(848242394);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(848242394, i, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrionPaymentPriceInfoComposePreview (MAOrionPaymentPriceInfoCompose.kt:182)");
            }
            MAOrionPaymentPriceInfoCompose(null, new PricePaidDetails.PricePaidDetailsWithAdditionalPricing(new OrionLabelWithValue(new TextWithAccessibility("Total Order", (String) null, 2, (DefaultConstructorMarker) null), "$15.00"), new OrionLabelWithValue(new TextWithAccessibility("Subtotal:", (String) null, 2, (DefaultConstructorMarker) null), "$10.00"), new OrionLabelWithValue(new TextWithAccessibility("Tax", (String) null, 2, (DefaultConstructorMarker) null), "$1545.35")), mVarA, 0, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.y
                public final Object invoke(Object obj, Object obj2) {
                    return MAOrionPaymentPriceInfoComposeKt.MAOrionPaymentPriceInfoComposePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAOrionPaymentPriceInfoComposePreview$lambda$0(int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        MAOrionPaymentPriceInfoComposePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void SubTotCompose(final PricePaidDetails.PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing, m mVar, final int i) {
        int i2;
        m mVar2;
        m mVarA = mVar.A(74632009);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(pricePaidDetailsWithAdditionalPricing) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(74632009, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.SubTotCompose (MAOrionPaymentPriceInfoCompose.kt:95)");
            }
            e.a aVar = e.a;
            e eVarR = p2.r(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, x3.h.h(14), 7, (Object) null);
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: rz.t
                    public final Object invoke(Object obj) {
                        return MAOrionPaymentPriceInfoComposeKt.SubTotCompose$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarE = u.e(eVarR, true, (Function1) objN);
            j.f fVarH = j.a.h();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(fVarH, aVar2.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarE);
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            e eVarD = f3.d(g3Var, aVar, 3.0f, false, 2, (Object) null);
            String text = pricePaidDetailsWithAdditionalPricing.getSubTotal().getLabel().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null);
            u3.j.a aVar4 = u3.j.b;
            mVar2 = mVarA;
            oa.l(text, eVarD, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar2, 0, 0, 65020);
            oa.l(pricePaidDetailsWithAdditionalPricing.getSubTotal().getValue(), f3.d(g3Var, g3Var.b(p2.r(aVar, x3.h.h(16), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar2.a()), 1.0f, false, 2, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, 0, 0, 65020);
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
            w3VarC.a(new Function2() { // from class: rz.u
                public final Object invoke(Object obj, Object obj2) {
                    return MAOrionPaymentPriceInfoComposeKt.SubTotCompose$lambda$2(pricePaidDetailsWithAdditionalPricing, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubTotCompose$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubTotCompose$lambda$2(PricePaidDetails.PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing, int i, m mVar, int i2) {
        SubTotCompose(pricePaidDetailsWithAdditionalPricing, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void TaxCompose(final PricePaidDetails.PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing, m mVar, final int i) {
        int i2;
        m mVar2;
        m mVarA = mVar.A(914172639);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(pricePaidDetailsWithAdditionalPricing) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(914172639, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.TaxCompose (MAOrionPaymentPriceInfoCompose.kt:132)");
            }
            e.a aVar = e.a;
            e eVarR = p2.r(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, x3.h.h(14), 7, (Object) null);
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: rz.z
                    public final Object invoke(Object obj) {
                        return MAOrionPaymentPriceInfoComposeKt.TaxCompose$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarE = u.e(eVarR, true, (Function1) objN);
            j.f fVarH = j.a.h();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(fVarH, aVar2.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarE);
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            String text = pricePaidDetailsWithAdditionalPricing.getTax().getLabel().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null);
            u3.j.a aVar4 = u3.j.b;
            mVar2 = mVarA;
            oa.l(text, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar2, 0, 0, 65022);
            oa.l(pricePaidDetailsWithAdditionalPricing.getTax().getValue(), g3Var.b(p2.r(aVar, x3.h.h(16), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar2.a()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, 0, 0, 65020);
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
            w3VarC.a(new Function2() { // from class: rz.a0
                public final Object invoke(Object obj, Object obj2) {
                    return MAOrionPaymentPriceInfoComposeKt.TaxCompose$lambda$2(pricePaidDetailsWithAdditionalPricing, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaxCompose$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaxCompose$lambda$2(PricePaidDetails.PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing, int i, m mVar, int i2) {
        TaxCompose(pricePaidDetailsWithAdditionalPricing, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void TotalOrderCompose(final PricePaidDetails pricePaidDetails, m mVar, final int i) {
        int i2;
        m mVar2;
        m mVarA = mVar.A(1487621341);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(pricePaidDetails) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1487621341, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.TotalOrderCompose (MAOrionPaymentPriceInfoCompose.kt:59)");
            }
            e.a aVar = e.a;
            e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: rz.v
                    public final Object invoke(Object obj) {
                        return MAOrionPaymentPriceInfoComposeKt.TotalOrderCompose$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarE = u.e(eVarH, true, (Function1) objN);
            j.f fVarH = j.a.h();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(fVarH, aVar2.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarE);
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            e eVarD = f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null);
            String text = pricePaidDetails.getTotalOrder().getLabel().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null);
            u3.j.a aVar4 = u3.j.b;
            mVar2 = mVarA;
            oa.l(text, eVarD, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar2, 0, 0, 65020);
            oa.l(pricePaidDetails.getTotalOrder().getValue(), f3.d(g3Var, g3Var.b(p2.r(aVar, x3.h.h(16), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar2.a()), 1.0f, false, 2, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, 0, 0, 65020);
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
            w3VarC.a(new Function2() { // from class: rz.w
                public final Object invoke(Object obj, Object obj2) {
                    return MAOrionPaymentPriceInfoComposeKt.TotalOrderCompose$lambda$2(pricePaidDetails, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalOrderCompose$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalOrderCompose$lambda$2(PricePaidDetails pricePaidDetails, int i, m mVar, int i2) {
        TotalOrderCompose(pricePaidDetails, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
