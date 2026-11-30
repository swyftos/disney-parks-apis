package com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.time.LocalDate;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\f\u001a\u00020\rH&J(\u0010\u000e\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u000f\u001a\u00020\nH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionConfirmPartyGO2NavOutputs;", "", "navigateToReviewDetails", "", OrionDeepLinkConstants.ORDER_ID_KEY, "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "selectedGuests", "", "productDate", "Ljava/time/LocalDate;", "onboardedIds", "cameFromIntroScreen", "", "navigateToPurchaseFlow", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionConfirmPartyGO2NavOutputs {
    void navigateToPurchaseFlow(@Nullable String completionDeepLink, @NotNull Set<String> onboardedIds, @NotNull LocalDate dateToSelect);

    void navigateToReviewDetails(@NotNull String orderId, @Nullable String completionDeepLink, @NotNull Set<String> selectedGuests, @NotNull LocalDate productDate, @NotNull Set<String> onboardedIds, boolean cameFromIntroScreen);
}
