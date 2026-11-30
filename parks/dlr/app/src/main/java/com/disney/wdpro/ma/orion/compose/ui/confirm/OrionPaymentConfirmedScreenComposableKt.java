package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmationNumberDateModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmedDisplayMessageModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAContactUsSectionModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAOrderConfirmedCTAModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAPaymentTransactionDetailModel;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.OrionPaymentConfirmedScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.model.OrionConfirmedItem;
import d0.w0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState;", "state", "", "OrionPaymentConfirmedScreenComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState$Confirmed;", "PaymentConfirmedDataFetchedComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState$Confirmed;Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "PaymentConfirmedDetailsScrollableContentComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PaymentConfirmedUiState$Confirmed;Ln1/m;II)V", "", "LOADER_TAG", "Ljava/lang/String;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPaymentConfirmedScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentConfirmedScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/OrionPaymentConfirmedScreenComposableKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,185:1\n70#2:186\n67#2,9:187\n77#2:231\n80#3,6:196\n87#3,3:211\n90#3,2:220\n94#3:230\n80#3,6:242\n87#3,3:257\n90#3,2:266\n94#3:280\n391#4,9:202\n400#4:222\n401#4,2:228\n391#4,9:248\n400#4:268\n401#4,2:278\n4360#5,6:214\n4360#5,6:260\n113#6:223\n113#6:224\n113#6:225\n113#6:226\n113#6:227\n113#6:276\n87#7:232\n84#7,9:233\n94#7:281\n1869#8:269\n1870#8:277\n1282#9,6:270\n*S KotlinDebug\n*F\n+ 1 OrionPaymentConfirmedScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/OrionPaymentConfirmedScreenComposableKt\n*L\n86#1:186\n86#1:187,9\n86#1:231\n86#1:196,6\n86#1:211,3\n86#1:220,2\n86#1:230\n116#1:242,6\n116#1:257,3\n116#1:266,2\n116#1:280\n86#1:202,9\n86#1:222\n86#1:228,2\n116#1:248,9\n116#1:268\n116#1:278,2\n86#1:214,6\n116#1:260,6\n92#1:223\n101#1:224\n102#1:225\n103#1:226\n104#1:227\n169#1:276\n116#1:232\n116#1:233,9\n116#1:281\n119#1:269\n119#1:277\n139#1:270,6\n*E\n"})
public final class OrionPaymentConfirmedScreenComposableKt {

    @NotNull
    private static final String LOADER_TAG = "OrionPaymentConfirmedLoader";

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OrionPaymentConfirmedScreenComposable(@Nullable final PaymentConfirmedUiState paymentConfirmedUiState, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-2013023244);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(paymentConfirmedUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-2013023244, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.OrionPaymentConfirmedScreenComposable (OrionPaymentConfirmedScreenComposable.kt:62)");
            }
            if (Intrinsics.areEqual(paymentConfirmedUiState, PaymentConfirmedUiState.Initialized.INSTANCE)) {
                mVarA.s(653017100);
                mVarA.q();
            } else if (paymentConfirmedUiState instanceof PaymentConfirmedUiState.Confirmed) {
                mVarA.s(653046178);
                PaymentConfirmedDataFetchedComposable((PaymentConfirmedUiState.Confirmed) paymentConfirmedUiState, mVarA, i2 & 14);
                mVarA.q();
            } else if (paymentConfirmedUiState instanceof PaymentConfirmedUiState.Loading) {
                mVarA.s(653148602);
                OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "OrionPaymentConfirmedScreenComposable", null, ((PaymentConfirmedUiState.Loading) paymentConfirmedUiState).getText(), null, null, null, null, mVarA, 54, 244);
                mVarA.q();
            } else if (paymentConfirmedUiState instanceof PaymentConfirmedUiState.Error) {
                mVarA.s(653377692);
                MAErrorBannerComposableKt.MAErrorBannerComposable(((PaymentConfirmedUiState.Error) paymentConfirmedUiState).getErrorBannerConfig(), (e) null, mVarA, MABannerConfig.$stable, 2);
                mVarA.q();
            } else {
                mVarA.s(653534924);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.i0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPaymentConfirmedScreenComposableKt.OrionPaymentConfirmedScreenComposable$lambda$0(paymentConfirmedUiState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionPaymentConfirmedScreenComposable$lambda$0(PaymentConfirmedUiState paymentConfirmedUiState, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        OrionPaymentConfirmedScreenComposable(paymentConfirmedUiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PaymentConfirmedDataFetchedComposable(final PaymentConfirmedUiState.Confirmed confirmed, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(1658355739);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(confirmed) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1658355739, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.PaymentConfirmedDataFetchedComposable (OrionPaymentConfirmedScreenComposable.kt:84)");
            }
            e.a aVar = e.a;
            e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarI = q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarF);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            PaymentConfirmedDetailsScrollableContentComposable(p2.r(androidx.compose.foundation.h.d(aVar, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), 0.0f, 0.0f, 0.0f, x3.h.h(70), 7, (Object) null), confirmed, mVarA, ((i2 << 3) & 112) | 6, 0);
            float f = 20;
            float f2 = 16;
            MAOrderConfirmedCTAComposableKt.MAOrderConfirmedCTAComposable(p2.q(i3.h(wVar.h(aVar, aVar2.b()), 0.0f, 1, (Object) null), x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), confirmed.getDockedCtaModel(), mVarA, MAOrderConfirmedCTAModel.$stable << 3, 0);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.f0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPaymentConfirmedScreenComposableKt.PaymentConfirmedDataFetchedComposable$lambda$1(confirmed, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PaymentConfirmedDataFetchedComposable$lambda$1(PaymentConfirmedUiState.Confirmed confirmed, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        PaymentConfirmedDataFetchedComposable(confirmed, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PaymentConfirmedDetailsScrollableContentComposable(e eVar, final PaymentConfirmedUiState.Confirmed confirmed, m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        e eVar2;
        int i3;
        final e eVar3;
        m mVarA = mVar.A(-483792131);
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
            i3 |= mVarA.P(confirmed) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-483792131, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.PaymentConfirmedDetailsScrollableContentComposable (OrionPaymentConfirmedScreenComposable.kt:114)");
            }
            e eVarI = l2.i(eVar3, l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null);
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarI);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                h.d();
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
            mVarA.s(-1174017358);
            for (final OrionConfirmedItem orionConfirmedItem : confirmed.getScrollableItems()) {
                if (orionConfirmedItem instanceof OrionConfirmedItem.ImageLottie) {
                    mVarA.s(-389695141);
                    MAConfirmationImageLottieComposableKt.MAConfirmationImageLottieComposable(null, ((OrionConfirmedItem.ImageLottie) orionConfirmedItem).getImageLottie(), mVarA, 0, 1);
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.ConfirmationMessage) {
                    mVarA.s(-389485581);
                    MAConfirmationDisplayMessageComposeKt.MAConfirmedDisplayMessageCompose(null, ((OrionConfirmedItem.ConfirmationMessage) orionConfirmedItem).getConfirmationMessage(), mVarA, MAConfirmedDisplayMessageModel.$stable << 3, 1);
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.ConfirmationNumberDate) {
                    mVarA.s(-389266070);
                    MAConfirmationNumberDateComposeKt.MAConfirmationNumberDateCompose(null, ((OrionConfirmedItem.ConfirmationNumberDate) orionConfirmedItem).getConfirmationNumberDate(), mVarA, MAConfirmationNumberDateModel.$stable << 3, 1);
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.OrderItem) {
                    mVarA.s(-389076691);
                    MAOrderConfirmationProductDisplayData orderItem = ((OrionConfirmedItem.OrderItem) orionConfirmedItem).getOrderItem();
                    boolean zP = mVarA.P(orionConfirmedItem);
                    Object objN = mVarA.N();
                    if (zP || objN == m.a.a()) {
                        objN = new Function0() { // from class: rz.g0
                            public final Object invoke() {
                                return OrionPaymentConfirmedScreenComposableKt.PaymentConfirmedDetailsScrollableContentComposable$lambda$0$0$0$0(orionConfirmedItem);
                            }
                        };
                        mVarA.G(objN);
                    }
                    MAOrderConfirmationProductsDisplayComposableKt.MAOrderConfirmationProductsDisplayComposable(null, orderItem, (Function0) objN, mVarA, 0, 1);
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.ContactInfoSection) {
                    mVarA.s(-388732622);
                    MAContactInfoSectionComposeKt.MAContactInfoSectionCompose(null, ((OrionConfirmedItem.ContactInfoSection) orionConfirmedItem).getContactInfoSection(), mVarA, 0, 1);
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.PricePaidDetail) {
                    mVarA.s(-388550094);
                    MAOrionPaymentPriceInfoComposeKt.MAOrionPaymentPriceInfoCompose(null, ((OrionConfirmedItem.PricePaidDetail) orionConfirmedItem).getPricePaidDetail(), mVarA, 0, 1);
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.PaymentTransactionDetail) {
                    mVarA.s(-388358235);
                    MAPaymentTransactionDetailsComposeKt.MAPaymentTransactionDetailsCompose(null, ((OrionConfirmedItem.PaymentTransactionDetail) orionConfirmedItem).getPaymentTransactionDetail(), mVarA, MAPaymentTransactionDetailModel.$stable << 3, 1);
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.ContactUsSection) {
                    mVarA.s(-388157727);
                    OrionConfirmedItem.ContactUsSection contactUsSection = (OrionConfirmedItem.ContactUsSection) orionConfirmedItem;
                    m mVar2 = mVarA;
                    MAContactUsSectionComposeKt.MAContactUsSectionCompose(null, contactUsSection.getContactUsSection(), contactUsSection.getDialActionHandler(), contactUsSection.getAccessibilityDialActionHandler(), mVar2, MAContactUsSectionModel.$stable << 3, 1);
                    mVarA = mVar2;
                    mVarA.q();
                } else if (orionConfirmedItem instanceof OrionConfirmedItem.Divider) {
                    mVarA.s(-387812914);
                    OrionConfirmedItem.Divider divider = (OrionConfirmedItem.Divider) orionConfirmedItem;
                    m mVar3 = mVarA;
                    h1.b(p2.q(e.a, divider.getPadding().getStart-D9Ej5fM(), divider.getPadding().getTop-D9Ej5fM(), divider.getPadding().getEnd-D9Ej5fM(), divider.getPadding().getBottom-D9Ej5fM()), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar3, 384, 8);
                    mVarA = mVar3;
                    mVarA.q();
                } else {
                    if (!(orionConfirmedItem instanceof OrionConfirmedItem.Spacer)) {
                        mVarA.s(-2090779977);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-387342737);
                    l3.a(i3.r(e.a, ((OrionConfirmedItem.Spacer) orionConfirmedItem).m280getWidthD9Ej5fM()), mVarA, 0);
                    mVarA.q();
                }
            }
            mVarA.q();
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
            w3VarC.a(new Function2() { // from class: rz.h0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPaymentConfirmedScreenComposableKt.PaymentConfirmedDetailsScrollableContentComposable$lambda$1(eVar3, confirmed, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentConfirmedDetailsScrollableContentComposable$lambda$0$0$0$0(OrionConfirmedItem orionConfirmedItem) {
        Function0<Unit> importantDetailsClickHandler = ((OrionConfirmedItem.OrderItem) orionConfirmedItem).getImportantDetailsClickHandler();
        if (importantDetailsClickHandler != null) {
            importantDetailsClickHandler.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PaymentConfirmedDetailsScrollableContentComposable$lambda$1(e eVar, PaymentConfirmedUiState.Confirmed confirmed, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        PaymentConfirmedDetailsScrollableContentComposable(eVar, confirmed, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
