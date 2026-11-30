package com.disney.wdpro.ma.orion.ui.pam.confirmation.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/navigation/OrionPamPaymentConfirmationNavOutputs;", "", "navigateToCompletion", "", "deeplink", "", "isImplicit", "", "navigateToLegalDetails", OrionDeepLinkConstants.POLICY_TYPE_KEY, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "purchasedProductType", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamPaymentConfirmationNavOutputs {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateToCompletion$default(OrionPamPaymentConfirmationNavOutputs orionPamPaymentConfirmationNavOutputs, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToCompletion");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        orionPamPaymentConfirmationNavOutputs.navigateToCompletion(str, z);
    }

    void navigateToCompletion(@Nullable String deeplink, boolean isImplicit);

    void navigateToLegalDetails(@NotNull String policyType, @NotNull OrionAnalyticsProductType productType, @NotNull String productName, @NotNull PlanningOrderProductDomainModel.ProductType purchasedProductType);
}
