package com.disney.wdpro.ma.orion.ui.payments_modal.di;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.ui.confirmation.mapper.OrionPaymentConfirmedBindingHelper;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionUiPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.payments_modal.navigation.OrionPaymentConfirmationNavigationImpl;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBindingHelper;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.navigation.OrionTermsAndConditionsNavigatorImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/di/OrionPaymentsActivityModule;", "", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "reviewPassThroughData", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionPaymentConfirmedBindingHelper;", "bindingHelper", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "provideConfirmationNavigator", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionPaymentConfirmedBindingHelper;)Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentConfirmationNavigator;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "provideTermsAndConditionsNavigator", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;)Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentsActivityModule {
    public static final int $stable = 8;

    @NotNull
    private final c navigator;

    @NotNull
    private final OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewPassThroughData;

    public OrionPaymentsActivityModule(@NotNull c cVar, @NotNull OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData reviewSelectionPassThroughData) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(reviewSelectionPassThroughData, "reviewPassThroughData");
        this.navigator = cVar;
        this.reviewPassThroughData = reviewSelectionPassThroughData;
    }

    @NotNull
    public final OrionPaymentConfirmationNavigator provideConfirmationNavigator(@NotNull OrionPaymentConfirmedBindingHelper bindingHelper) {
        Intrinsics.checkNotNullParameter(bindingHelper, "bindingHelper");
        return new OrionPaymentConfirmationNavigationImpl(this.navigator, bindingHelper, this.reviewPassThroughData);
    }

    @NotNull
    public final OrionTermsAndConditionsNavigator provideTermsAndConditionsNavigator(@NotNull OrionTermsAndConditionsBindingHelper bindingHelper) {
        Intrinsics.checkNotNullParameter(bindingHelper, "bindingHelper");
        return new OrionTermsAndConditionsNavigatorImpl(this.navigator, bindingHelper);
    }
}
