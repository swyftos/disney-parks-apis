package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.ProductHeaderDataRaw;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J:\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H&JL\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u0012H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusPurchaseRoutingNavOutputsV2;", "", "navigateUserNotEligible", "", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "navigateUserEligibleToProductSelection", "geniePlusAvailability", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "onboardedIds", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "cameFromIntroScreen", "", "navigateUserEligibleToPartyScreen", "productId", "productHeaderDataRaw", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "cameFromMultiProductScreen", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusPurchaseRoutingNavOutputsV2 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateUserEligibleToPartyScreen$default(OrionGeniePlusPurchaseRoutingNavOutputsV2 orionGeniePlusPurchaseRoutingNavOutputsV2, String str, String str2, Set set, String str3, ProductHeaderDataRaw productHeaderDataRaw, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateUserEligibleToPartyScreen");
        }
        orionGeniePlusPurchaseRoutingNavOutputsV2.navigateUserEligibleToPartyScreen(str, str2, set, str3, productHeaderDataRaw, z, (i & 64) != 0 ? false : z2);
    }

    void navigateUserEligibleToPartyScreen(@NotNull String productId, @Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable String completionDeepLink, @NotNull ProductHeaderDataRaw productHeaderDataRaw, boolean cameFromIntroScreen, boolean cameFromMultiProductScreen);

    void navigateUserEligibleToProductSelection(@NotNull OrionGeniePlusAvailability geniePlusAvailability, @Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable String completionDeepLink, boolean cameFromIntroScreen);

    void navigateUserNotEligible(@NotNull OrionUserEligibility.Type type, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests);
}
