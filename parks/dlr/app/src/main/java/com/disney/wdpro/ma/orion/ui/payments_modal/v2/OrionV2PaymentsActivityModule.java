package com.disney.wdpro.ma.orion.ui.payments_modal.v2;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.OrionV2PaymentConfirmedBindingHelper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.navigation.OrionV2PaymentConfirmationNavigationImpl;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBindingHelper;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.navigation.OrionTermsAndConditionsNavigatorImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2PaymentsActivityModule;", "", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "v2ReviewPassThroughData", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper;", "bindingHelper", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "provideV2ConfirmationNavigator", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper;)Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "provideTermsAndConditionsNavigator", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;)Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionV2PaymentsActivityModule {
    public static final int $stable = 8;

    @NotNull
    private final c navigator;

    @NotNull
    private final OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 v2ReviewPassThroughData;

    public OrionV2PaymentsActivityModule(@NotNull c cVar, @NotNull OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(reviewSelectionPassThroughDataV2, "v2ReviewPassThroughData");
        this.navigator = cVar;
        this.v2ReviewPassThroughData = reviewSelectionPassThroughDataV2;
    }

    @NotNull
    public final OrionTermsAndConditionsNavigator provideTermsAndConditionsNavigator(@NotNull OrionTermsAndConditionsBindingHelper bindingHelper) {
        Intrinsics.checkNotNullParameter(bindingHelper, "bindingHelper");
        return new OrionTermsAndConditionsNavigatorImpl(this.navigator, bindingHelper);
    }

    @NotNull
    public final OrionPaymentConfirmationNavigator provideV2ConfirmationNavigator(@NotNull OrionV2PaymentConfirmedBindingHelper bindingHelper) {
        Intrinsics.checkNotNullParameter(bindingHelper, "bindingHelper");
        return new OrionV2PaymentConfirmationNavigationImpl(this.navigator, bindingHelper, this.v2ReviewPassThroughData);
    }
}
