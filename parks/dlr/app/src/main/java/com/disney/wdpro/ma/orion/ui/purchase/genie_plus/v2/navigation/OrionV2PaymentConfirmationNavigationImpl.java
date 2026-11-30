package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.OrionGeniePlusV2PaymentConfirmedActivity;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.OrionV2PaymentConfirmedBindingHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.payments_modal.v2.OrionV2UiPaymentsBottomSheetActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/navigation/OrionV2PaymentConfirmationNavigationImpl;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper;", "paymentConfirmedBindingHelper", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "reviewPassThroughData", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper;Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;", "output", "", "navigate", "(Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;)V", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionV2PaymentConfirmationNavigationImpl implements OrionPaymentConfirmationNavigator {
    public static final int $stable = 8;

    @NotNull
    private final c navigator;

    @NotNull
    private final OrionV2PaymentConfirmedBindingHelper paymentConfirmedBindingHelper;

    @NotNull
    private final OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 reviewPassThroughData;

    public OrionV2PaymentConfirmationNavigationImpl(@NotNull c cVar, @NotNull OrionV2PaymentConfirmedBindingHelper orionV2PaymentConfirmedBindingHelper, @NotNull OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(orionV2PaymentConfirmedBindingHelper, "paymentConfirmedBindingHelper");
        Intrinsics.checkNotNullParameter(reviewSelectionPassThroughDataV2, "reviewPassThroughData");
        this.navigator = cVar;
        this.paymentConfirmedBindingHelper = orionV2PaymentConfirmedBindingHelper;
        this.reviewPassThroughData = reviewSelectionPassThroughDataV2;
    }

    public void navigate(@NotNull PaymentSheetOutput output) {
        Intrinsics.checkNotNullParameter(output, "output");
        OrionGeniePlusPaymentConfirmedV2NavData paymentConfirmedNavData = this.paymentConfirmedBindingHelper.getPaymentConfirmedNavData(output, this.reviewPassThroughData);
        c cVar = this.navigator;
        OrionGeniePlusV2PaymentConfirmedActivity.Companion companion = OrionGeniePlusV2PaymentConfirmedActivity.INSTANCE;
        Activity activityH = cVar.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        cVar.o(companion.createNavigationEntry(activityH, paymentConfirmedNavData));
    }
}
