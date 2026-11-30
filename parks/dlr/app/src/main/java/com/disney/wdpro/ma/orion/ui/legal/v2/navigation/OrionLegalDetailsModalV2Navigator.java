package com.disney.wdpro.ma.orion.ui.legal.v2.navigation;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2Activity;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsModalV2Navigator;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "context", "Landroid/content/Context;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "navigateToLegalDetails", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "", OrionDeepLinkConstants.POLICY_TYPE_KEY, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "purchasedProductType", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLegalDetailsModalV2Navigator implements OrionLegalDetailsScreenV2Navigator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper helper;

    public OrionLegalDetailsModalV2Navigator(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "helper");
        this.context = context;
        this.helper = screenNavigationHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator
    public void navigateToLegalDetails(@Nullable String productName, @Nullable String policyType, @NotNull OrionAnalyticsProductType productType, @Nullable PlanningOrderProductDomainModel.ProductType purchasedProductType) {
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionLegalDetailsModalV2Activity.INSTANCE.createIntent(this.context, productName, policyType, productType, purchasedProductType)).w(d.STACK).o().q().m();
        c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }
}
