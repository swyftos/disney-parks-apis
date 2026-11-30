package com.disney.wdpro.ma.orion.compose.ui.pam.confirm;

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
import c1.f0;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmationNumberDateModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmedDisplayMessageModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAContactUsSectionModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAPaymentTransactionDetailModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.pam.MAPamOrderConfirmationProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationDisplayMessageComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationImageLottieComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationNumberDateComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactInfoSectionComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactUsSectionComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrionPaymentPriceInfoComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAPaymentTransactionDetailsComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.OrionPamPaymentConfirmedScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.model.OrionPamConfirmedItem;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.model.SeeImportantDetailsConfig;
import d0.w0;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "state", "", "OrionPamPaymentConfirmedScreenComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Confirmed;", "PaymentConfirmedDataFetchedComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Confirmed;Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "PamPaymentConfirmedDetailsScrollableContentComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Confirmed;Ln1/m;II)V", "", "LOADER_TAG", "Ljava/lang/String;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentConfirmedScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentConfirmedScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/confirm/OrionPamPaymentConfirmedScreenComposableKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,240:1\n70#2:241\n67#2,9:242\n77#2:281\n80#3,6:251\n87#3,3:266\n90#3,2:275\n94#3:280\n80#3,6:292\n87#3,3:307\n90#3,2:316\n94#3:346\n391#4,9:257\n400#4,3:277\n391#4,9:298\n400#4:318\n401#4,2:344\n4360#5,6:269\n4360#5,6:310\n87#6:282\n84#6,9:283\n94#6:347\n1869#7:319\n1870#7:343\n113#8:320\n113#8:321\n113#8:322\n113#8:323\n113#8:324\n113#8:325\n113#8:326\n113#8:327\n113#8:328\n113#8:329\n113#8:330\n113#8:331\n113#8:332\n113#8:333\n113#8:340\n113#8:341\n113#8:342\n1282#9,6:334\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentConfirmedScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/confirm/OrionPamPaymentConfirmedScreenComposableKt\n*L\n99#1:241\n99#1:242,9\n99#1:281\n99#1:251,6\n99#1:266,3\n99#1:275,2\n99#1:280\n115#1:292,6\n115#1:307,3\n115#1:316,2\n115#1:346\n99#1:257,9\n99#1:277,3\n115#1:298,9\n115#1:318\n115#1:344,2\n99#1:269,6\n115#1:310,6\n115#1:282\n115#1:283,9\n115#1:347\n118#1:319\n118#1:343\n138#1:320\n140#1:321\n148#1:322\n149#1:323\n150#1:324\n151#1:325\n152#1:326\n160#1:327\n162#1:328\n170#1:329\n171#1:330\n172#1:331\n173#1:332\n174#1:333\n203#1:340\n204#1:341\n224#1:342\n183#1:334,6\n*E\n"})
public final class OrionPamPaymentConfirmedScreenComposableKt {

    @NotNull
    private static final String LOADER_TAG = "OrionPamPaymentConfirmedLoader";

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OrionPamPaymentConfirmedScreenComposable(@Nullable final PaymentConfirmedUiState paymentConfirmedUiState, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-1896053602);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(paymentConfirmedUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1896053602, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.confirm.OrionPamPaymentConfirmedScreenComposable (OrionPamPaymentConfirmedScreenComposable.kt:75)");
            }
            if (Intrinsics.areEqual(paymentConfirmedUiState, PaymentConfirmedUiState.Initialized.INSTANCE)) {
                mVarA.s(2077147842);
                mVarA.q();
            } else if (paymentConfirmedUiState instanceof PaymentConfirmedUiState.Confirmed) {
                mVarA.s(2077176920);
                PaymentConfirmedDataFetchedComposable((PaymentConfirmedUiState.Confirmed) paymentConfirmedUiState, mVarA, i2 & 14);
                mVarA.q();
            } else if (paymentConfirmedUiState instanceof PaymentConfirmedUiState.Loading) {
                mVarA.s(2077279437);
                OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "OrionPamPaymentConfirmedScreenComposable", null, ((PaymentConfirmedUiState.Loading) paymentConfirmedUiState).getText(), null, null, null, null, mVarA, 54, 244);
                mVarA.q();
            } else if (paymentConfirmedUiState instanceof PaymentConfirmedUiState.Error) {
                mVarA.s(2077535218);
                MAErrorBannerComposableKt.MAErrorBannerComposable(((PaymentConfirmedUiState.Error) paymentConfirmedUiState).getErrorBannerConfig(), (e) null, mVarA, MABannerConfig.$stable, 2);
                mVarA.q();
            } else {
                mVarA.s(2077692450);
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
            w3VarC.a(new Function2() { // from class: vz.g
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPamPaymentConfirmedScreenComposableKt.OrionPamPaymentConfirmedScreenComposable$lambda$0(paymentConfirmedUiState, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionPamPaymentConfirmedScreenComposable$lambda$0(PaymentConfirmedUiState paymentConfirmedUiState, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        OrionPamPaymentConfirmedScreenComposable(paymentConfirmedUiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PamPaymentConfirmedDetailsScrollableContentComposable(e eVar, final PaymentConfirmedUiState.Confirmed confirmed, m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        final e eVar2;
        int i3;
        m mVar2;
        Iterator it;
        char c;
        m mVar3;
        int i4;
        int i5;
        int i6;
        char c2;
        m mVarA = mVar.A(-315823293);
        int i7 = i2 & 1;
        char c3 = 2;
        if (i7 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i8 = 16;
        if ((i & 48) == 0) {
            i3 |= mVarA.P(confirmed) ? 32 : 16;
        }
        char c4 = 18;
        int i9 = 0;
        int i10 = 1;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar3 = i7 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-315823293, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.confirm.PamPaymentConfirmedDetailsScrollableContentComposable (OrionPamPaymentConfirmedScreenComposable.kt:113)");
            }
            e eVarI = l2.i(eVar3, l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null);
            e eVar4 = eVar3;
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
            mVarA.s(-908934968);
            Iterator it2 = confirmed.getScrollableItems().iterator();
            while (it2.hasNext()) {
                final OrionPamConfirmedItem orionPamConfirmedItem = (OrionPamConfirmedItem) it2.next();
                if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.ImageLottie) {
                    mVarA.s(29570845);
                    MAConfirmationImageLottieComposableKt.MAConfirmationImageLottieComposable(null, ((OrionPamConfirmedItem.ImageLottie) orionPamConfirmedItem).getImageLottie(), mVarA, i9, i10);
                    mVarA.q();
                } else if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.ConfirmationMessage) {
                    mVarA.s(29780405);
                    MAConfirmationDisplayMessageComposeKt.MAConfirmedDisplayMessageCompose(null, ((OrionPamConfirmedItem.ConfirmationMessage) orionPamConfirmedItem).getConfirmationMessage(), mVarA, MAConfirmedDisplayMessageModel.$stable << 3, i10);
                    mVarA.q();
                } else {
                    if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.ConfirmationNumberDate) {
                        mVarA.s(29999916);
                        MAConfirmationNumberDateComposeKt.MAConfirmationNumberDateCompose(null, ((OrionPamConfirmedItem.ConfirmationNumberDate) orionPamConfirmedItem).getConfirmationNumberDate(), mVarA, MAConfirmationNumberDateModel.$stable << 3, i10);
                        mVarA.q();
                    } else {
                        float f = 0.0f;
                        if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.PrimaryCTA) {
                            mVarA.s(30233408);
                            float f2 = i8;
                            OrionPamConfirmedItem.PrimaryCTA primaryCTA = (OrionPamConfirmedItem.PrimaryCTA) orionPamConfirmedItem;
                            float f3 = i9;
                            c = c4;
                            m mVar4 = mVarA;
                            it = it2;
                            MAHyperionButtonComposableKt.MAHyperionButtonComposable(i3.i(i3.h(p2.r(e.a, x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null), 0.0f, i10, (Object) null), x3.h.h(44)), MAHyperionButtonType.PRIMARY.INSTANCE, primaryCTA.getCtaClick(), true, (MAHyperionButtonConfiguration) null, primaryCTA.getCtaTitle().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(primaryCTA.getCtaTitle().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 500L, f0.a.b(x3.h.h(f3), x3.h.h(f3), x3.h.h(f3), x3.h.h(f3), x3.h.h(f3), mVar4, (f0.l << 15) | 28086, 0), mVar4, (MAHyperionButtonType.PRIMARY.$stable << 3) | 100666374 | (MAHyperionButtonTextContentConfiguration.$stable << 18), 144);
                            mVar3 = mVar4;
                            mVar3.q();
                            i6 = i8;
                            i4 = 1;
                            i5 = 0;
                        } else {
                            it = it2;
                            c = c4;
                            int i11 = i8;
                            mVar3 = mVarA;
                            if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.SecondaryCTA) {
                                mVar3.s(31298816);
                                float f4 = i11;
                                OrionPamConfirmedItem.SecondaryCTA secondaryCTA = (OrionPamConfirmedItem.SecondaryCTA) orionPamConfirmedItem;
                                float f5 = 0;
                                i5 = 0;
                                i4 = 1;
                                MAHyperionButtonComposableKt.MAHyperionButtonComposable(i3.i(i3.h(p2.r(e.a, x3.h.h(f4), x3.h.h(f4), x3.h.h(f4), 0.0f, 8, (Object) null), 0.0f, 1, (Object) null), x3.h.h(44)), MAHyperionButtonType.SECONDARY.INSTANCE, secondaryCTA.getCtaClick(), true, (MAHyperionButtonConfiguration) null, secondaryCTA.getCtaTitle().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(secondaryCTA.getCtaTitle().getText(), (MAHyperionTypography.HyperionFontWeight) null, 15, (n3.m) null, 10, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 500L, f0.a.b(x3.h.h(f5), x3.h.h(f5), x3.h.h(f5), x3.h.h(f5), x3.h.h(f5), mVar3, (f0.l << 15) | 28086, 0), mVar3, (MAHyperionButtonType.SECONDARY.$stable << 3) | 100666368 | (MAHyperionButtonTextContentConfiguration.$stable << 18), 144);
                                mVar3 = mVar3;
                                mVar3.q();
                            } else {
                                i4 = 1;
                                i5 = 0;
                                if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.OrderItem) {
                                    mVar3.s(32349902);
                                    OrionPamConfirmedItem.OrderItem orderItem = (OrionPamConfirmedItem.OrderItem) orionPamConfirmedItem;
                                    MAPamOrderConfirmationProductDisplayData orderItem2 = orderItem.getOrderItem();
                                    String orderSequence = orderItem.getOrderSequence();
                                    boolean zP = mVar3.P(orionPamConfirmedItem);
                                    Object objN = mVar3.N();
                                    if (zP || objN == m.a.a()) {
                                        objN = new Function1() { // from class: vz.h
                                            public final Object invoke(Object obj) {
                                                return OrionPamPaymentConfirmedScreenComposableKt.PamPaymentConfirmedDetailsScrollableContentComposable$lambda$0$0$0$0(orionPamConfirmedItem, (SeeImportantDetailsConfig) obj);
                                            }
                                        };
                                        mVar3.G(objN);
                                    }
                                    MAPamOrderConfirmationProductsDisplayComposableKt.MAPamOrderConfirmationProductsDisplayComposable(null, orderItem2, orderSequence, (Function1) objN, mVar3, MAPamOrderConfirmationProductDisplayData.$stable << 3, 1);
                                    mVar3.q();
                                } else if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.ContactInfoSection) {
                                    mVar3.s(32756436);
                                    MAContactInfoSectionComposeKt.MAContactInfoSectionCompose(null, ((OrionPamConfirmedItem.ContactInfoSection) orionPamConfirmedItem).getContactInfoSection(), mVar3, 0, 1);
                                    mVar3.q();
                                } else if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.PricePaidDetail) {
                                    mVar3.s(32938964);
                                    MAOrionPaymentPriceInfoComposeKt.MAOrionPaymentPriceInfoCompose(null, ((OrionPamConfirmedItem.PricePaidDetail) orionPamConfirmedItem).getPricePaidDetail(), mVar3, 0, 1);
                                    mVar3.q();
                                } else if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.PaymentTransactionDetail) {
                                    mVar3.s(33147129);
                                    OrionPamConfirmedItem.PaymentTransactionDetail paymentTransactionDetail = (OrionPamConfirmedItem.PaymentTransactionDetail) orionPamConfirmedItem;
                                    int size = paymentTransactionDetail.getPaymentTransactionDetail().size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        if (i12 > 0) {
                                            mVar3.s(198801049);
                                            m mVar5 = mVar3;
                                            h1.b(androidx.compose.foundation.h.d(i3.h(i3.i(p2.p(e.a, x3.h.h(16), f, 2, (Object) null), x3.h.h(1)), f, 1, (Object) null), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), (x1) null, 2, (Object) null), 0L, 0.0f, 0.0f, mVar5, 0, 14);
                                            mVar3 = mVar5;
                                        } else {
                                            mVar3.s(189344251);
                                        }
                                        mVar3.q();
                                        MAPaymentTransactionDetailsComposeKt.MAPaymentTransactionDetailsCompose(null, paymentTransactionDetail.getPaymentTransactionDetail().get(i12), mVar3, MAPaymentTransactionDetailModel.$stable << 3, 1);
                                        i12++;
                                        f = f;
                                    }
                                    i6 = 16;
                                    c2 = 2;
                                    mVar3.q();
                                } else {
                                    i6 = 16;
                                    c2 = 2;
                                    if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.ContactUsSection) {
                                        mVar3.s(33853123);
                                        OrionPamConfirmedItem.ContactUsSection contactUsSection = (OrionPamConfirmedItem.ContactUsSection) orionPamConfirmedItem;
                                        MAContactUsSectionComposeKt.MAContactUsSectionCompose(null, contactUsSection.getContactUsSection(), contactUsSection.getDialActionHandler(), contactUsSection.getAccessibilityDialActionHandler(), mVar3, MAContactUsSectionModel.$stable << 3, 1);
                                        mVar3.q();
                                    } else if (orionPamConfirmedItem instanceof OrionPamConfirmedItem.Divider) {
                                        mVar3.s(34197936);
                                        OrionPamConfirmedItem.Divider divider = (OrionPamConfirmedItem.Divider) orionPamConfirmedItem;
                                        h1.b(p2.q(e.a, divider.getPadding().getStart-D9Ej5fM(), divider.getPadding().getTop-D9Ej5fM(), divider.getPadding().getEnd-D9Ej5fM(), divider.getPadding().getBottom-D9Ej5fM()), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar3, 384, 8);
                                        mVar3 = mVar3;
                                        mVar3.q();
                                    } else {
                                        if (!(orionPamConfirmedItem instanceof OrionPamConfirmedItem.Spacer)) {
                                            mVar3.s(-1245968508);
                                            mVar3.q();
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        mVar3.s(34668113);
                                        l3.a(i3.r(e.a, ((OrionPamConfirmedItem.Spacer) orionPamConfirmedItem).m308getWidthD9Ej5fM()), mVar3, 0);
                                        mVar3.q();
                                    }
                                }
                            }
                            i6 = 16;
                        }
                        c2 = 2;
                    }
                    i10 = i4;
                    i9 = i5;
                    mVarA = mVar3;
                    i8 = i6;
                    c4 = c;
                    c3 = c2;
                    it2 = it;
                }
                it = it2;
                c = c4;
                i5 = i9;
                i4 = i10;
                c2 = c3;
                i6 = i8;
                mVar3 = mVarA;
                i10 = i4;
                i9 = i5;
                mVarA = mVar3;
                i8 = i6;
                c4 = c;
                c3 = c2;
                it2 = it;
            }
            mVar2 = mVarA;
            mVar2.q();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vz.i
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPamPaymentConfirmedScreenComposableKt.PamPaymentConfirmedDetailsScrollableContentComposable$lambda$1(eVar2, confirmed, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PamPaymentConfirmedDetailsScrollableContentComposable$lambda$0$0$0$0(OrionPamConfirmedItem orionPamConfirmedItem, SeeImportantDetailsConfig seeImportantDetailsConfig) {
        Intrinsics.checkNotNullParameter(seeImportantDetailsConfig, "it");
        Function1<SeeImportantDetailsConfig, Unit> importantDetailsClickHandler = ((OrionPamConfirmedItem.OrderItem) orionPamConfirmedItem).getImportantDetailsClickHandler();
        if (importantDetailsClickHandler != null) {
            importantDetailsClickHandler.invoke(seeImportantDetailsConfig);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PamPaymentConfirmedDetailsScrollableContentComposable$lambda$1(e eVar, PaymentConfirmedUiState.Confirmed confirmed, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        PamPaymentConfirmedDetailsScrollableContentComposable(eVar, confirmed, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PaymentConfirmedDataFetchedComposable(final PaymentConfirmedUiState.Confirmed confirmed, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(538146757);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(confirmed) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(538146757, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.confirm.PaymentConfirmedDataFetchedComposable (OrionPamPaymentConfirmedScreenComposable.kt:97)");
            }
            e.a aVar = e.a;
            e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            d0 d0VarI = q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarF);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            PamPaymentConfirmedDetailsScrollableContentComposable(androidx.compose.foundation.h.d(aVar, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), confirmed, mVarA, ((i2 << 3) & 112) | 6, 0);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vz.j
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPamPaymentConfirmedScreenComposableKt.PaymentConfirmedDataFetchedComposable$lambda$1(confirmed, i, (m) obj, ((Integer) obj2).intValue());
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
}
