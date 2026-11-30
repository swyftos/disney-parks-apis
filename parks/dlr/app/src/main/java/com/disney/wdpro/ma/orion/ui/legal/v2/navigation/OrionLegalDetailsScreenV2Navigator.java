package com.disney.wdpro.ma.orion.ui.legal.v2.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "", "navigateToLegalDetails", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "", OrionDeepLinkConstants.POLICY_TYPE_KEY, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "purchasedProductType", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionLegalDetailsScreenV2Navigator {
    void navigateToLegalDetails(@Nullable String productName, @Nullable String policyType, @NotNull OrionAnalyticsProductType productType, @Nullable PlanningOrderProductDomainModel.ProductType purchasedProductType);
}
