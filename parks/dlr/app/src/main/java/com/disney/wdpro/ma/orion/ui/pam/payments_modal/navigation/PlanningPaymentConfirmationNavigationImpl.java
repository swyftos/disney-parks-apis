package com.disney.wdpro.ma.orion.ui.pam.payments_modal.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.ui.pam.CheckoutSucceededEvent;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedActivity;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper.PlanningPaymentConfirmedBindingHelper;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.OrionPamPaymentsBottomSheetActivity;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\"\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/navigation/PlanningPaymentConfirmationNavigationImpl;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentConfirmationNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper;", "paymentConfirmedBindingHelper", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "reviewPassThroughData", "", "", "analyticsData", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper;Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;Ljava/util/Map;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentSheetOutput;", "output", "", "navigate", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentSheetOutput;)V", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlanningPaymentConfirmationNavigationImpl implements OrionPamPaymentConfirmationNavigator {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> analyticsData;

    @NotNull
    private final c navigator;

    @NotNull
    private final PlanningPaymentConfirmedBindingHelper paymentConfirmedBindingHelper;

    @NotNull
    private final OrionPamPaymentsBottomSheetActivity.PamReviewSelectionPassThroughData reviewPassThroughData;

    public PlanningPaymentConfirmationNavigationImpl(@NotNull c cVar, @NotNull PlanningPaymentConfirmedBindingHelper planningPaymentConfirmedBindingHelper, @NotNull OrionPamPaymentsBottomSheetActivity.PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(planningPaymentConfirmedBindingHelper, "paymentConfirmedBindingHelper");
        Intrinsics.checkNotNullParameter(pamReviewSelectionPassThroughData, "reviewPassThroughData");
        this.navigator = cVar;
        this.paymentConfirmedBindingHelper = planningPaymentConfirmedBindingHelper;
        this.reviewPassThroughData = pamReviewSelectionPassThroughData;
        this.analyticsData = map;
    }

    public void navigate(@NotNull PaymentSheetOutput output) {
        Intrinsics.checkNotNullParameter(output, "output");
        OrionPamPaymentConfirmedNavData paymentConfirmedNavData = this.paymentConfirmedBindingHelper.getPaymentConfirmedNavData(output, this.reviewPassThroughData, this.analyticsData);
        Objects.toString(paymentConfirmedNavData);
        CheckoutSucceededEvent.INSTANCE.invoke();
        c cVar = this.navigator;
        OrionPamPaymentConfirmedActivity.Companion companion = OrionPamPaymentConfirmedActivity.INSTANCE;
        Activity activityH = cVar.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        cVar.o(companion.createNavigationEntry(activityH, paymentConfirmedNavData));
    }
}
