package com.disney.wdpro.commercecheckout.ui;

import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/PaymentWidgetConfigHelper;", "", "reviewAndPurchaseConfiguration", "Lcom/disney/wdpro/commercecheckout/ui/fragments/ReviewAndPurchaseConfiguration;", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/fragments/ReviewAndPurchaseConfiguration;)V", "isAppWidgetEnabled", "", "()Z", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentWidgetConfigHelper {

    @NotNull
    private final ReviewAndPurchaseConfiguration reviewAndPurchaseConfiguration;

    public PaymentWidgetConfigHelper(@NotNull ReviewAndPurchaseConfiguration reviewAndPurchaseConfiguration) {
        Intrinsics.checkNotNullParameter(reviewAndPurchaseConfiguration, "reviewAndPurchaseConfiguration");
        this.reviewAndPurchaseConfiguration = reviewAndPurchaseConfiguration;
    }

    public final boolean isAppWidgetEnabled() {
        return this.reviewAndPurchaseConfiguration.getSections().contains(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
    }
}
