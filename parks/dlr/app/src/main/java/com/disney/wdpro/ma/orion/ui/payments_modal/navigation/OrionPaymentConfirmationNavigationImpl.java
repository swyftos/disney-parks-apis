package com.disney.wdpro.ma.orion.ui.payments_modal.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.ui.confirmation.OrionPaymentConfirmedActivity;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.confirmation.mapper.OrionPaymentConfirmedBindingHelper;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionUiPaymentsBottomSheetActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/navigation/OrionPaymentConfirmationNavigationImpl;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionPaymentConfirmedBindingHelper;", "paymentConfirmedBindingHelper", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "reviewPassThroughData", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionPaymentConfirmedBindingHelper;Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;", "output", "", "navigate", "(Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;)V", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionPaymentConfirmedBindingHelper;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentConfirmationNavigationImpl implements OrionPaymentConfirmationNavigator {
    public static final int $stable = 8;

    @NotNull
    private final c navigator;

    @NotNull
    private final OrionPaymentConfirmedBindingHelper paymentConfirmedBindingHelper;

    @NotNull
    private final OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewPassThroughData;

    public OrionPaymentConfirmationNavigationImpl(@NotNull c cVar, @NotNull OrionPaymentConfirmedBindingHelper orionPaymentConfirmedBindingHelper, @NotNull OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewSelectionPassThroughData) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(orionPaymentConfirmedBindingHelper, "paymentConfirmedBindingHelper");
        Intrinsics.checkNotNullParameter(reviewSelectionPassThroughData, "reviewPassThroughData");
        this.navigator = cVar;
        this.paymentConfirmedBindingHelper = orionPaymentConfirmedBindingHelper;
        this.reviewPassThroughData = reviewSelectionPassThroughData;
    }

    public void navigate(@NotNull PaymentSheetOutput output) {
        Intrinsics.checkNotNullParameter(output, "output");
        OrionPaymentConfirmedNavData paymentConfirmedNavData = this.paymentConfirmedBindingHelper.getPaymentConfirmedNavData(output, this.reviewPassThroughData);
        c cVar = this.navigator;
        OrionPaymentConfirmedActivity.Companion companion = OrionPaymentConfirmedActivity.INSTANCE;
        Activity activityH = cVar.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        cVar.o(companion.createNavigationEntry(activityH, paymentConfirmedNavData));
    }
}
