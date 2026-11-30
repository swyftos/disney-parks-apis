package com.disney.wdpro.ma.orion.ui.pam.payments_modal.di;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper.PlanningPaymentConfirmedBindingHelper;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.OrionPamPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.navigation.PlanningPaymentConfirmationNavigationImpl;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBindingHelper;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.navigation.OrionTermsAndConditionsNavigatorImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamPaymentsActivityModule;", "", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "reviewPassThroughData", "", "", "analyticsData", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;Ljava/util/Map;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper;", "bindingHelper", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentConfirmationNavigator;", "provideConfirmationNavigator", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/PlanningPaymentConfirmedBindingHelper;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentConfirmationNavigator;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "provideTermsAndConditionsNavigator", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;)Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentsActivityModule {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> analyticsData;

    @NotNull
    private final c navigator;

    @NotNull
    private final OrionPamPaymentsBottomSheetActivity.PamReviewSelectionPassThroughData reviewPassThroughData;

    public OrionPamPaymentsActivityModule(@NotNull c cVar, @NotNull OrionPamPaymentsBottomSheetActivity.PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(pamReviewSelectionPassThroughData, "reviewPassThroughData");
        this.navigator = cVar;
        this.reviewPassThroughData = pamReviewSelectionPassThroughData;
        this.analyticsData = map;
    }

    @NotNull
    public final OrionPamPaymentConfirmationNavigator provideConfirmationNavigator(@NotNull PlanningPaymentConfirmedBindingHelper bindingHelper) {
        Intrinsics.checkNotNullParameter(bindingHelper, "bindingHelper");
        return new PlanningPaymentConfirmationNavigationImpl(this.navigator, bindingHelper, this.reviewPassThroughData, this.analyticsData);
    }

    @NotNull
    public final OrionTermsAndConditionsNavigator provideTermsAndConditionsNavigator(@NotNull OrionTermsAndConditionsBindingHelper bindingHelper) {
        Intrinsics.checkNotNullParameter(bindingHelper, "bindingHelper");
        return new OrionTermsAndConditionsNavigatorImpl(this.navigator, bindingHelper);
    }
}
