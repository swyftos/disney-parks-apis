package com.disney.wdpro.ma.orion.ui.intro.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001Jh\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/navigation/OrionSelectionIntroNavOutputs;", "", "introScreenSeen", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "onboardedIds", "", "productId", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "bookingWindow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionSelectionIntroNavOutputs {
    void introScreenSeen(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @NotNull OrionProductType productType, @NotNull List<String> onboardedIds, @NotNull String productId, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @NotNull String bookingWindow);
}
