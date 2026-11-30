package com.disney.wdpro.ma.orion.ui.review.purchase.individual.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0086\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/navigation/OrionTimerExpiredNavOutputs;", "", "expiredTimerDialog", "", "activeGuestId", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "isOnboarded", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionTimerExpiredNavOutputs {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void expiredTimerDialog$default(OrionTimerExpiredNavOutputs orionTimerExpiredNavOutputs, String str, OrionProductType orionProductType, String str2, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, OrionFacilityInfo orionFacilityInfo, LocalTime localTime2, String str6, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expiredTimerDialog");
        }
        orionTimerExpiredNavOutputs.expiredTimerDialog(str, orionProductType, str2, str3, set, set2, (i & 64) != 0 ? null : localTime, str4, str5, orionFacilityInfo, localTime2, str6, z);
    }

    void expiredTimerDialog(@NotNull String activeGuestId, @NotNull OrionProductType productType, @NotNull String productId, @NotNull String attractionName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @Nullable LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @Nullable OrionFacilityInfo facilityInfo, @Nullable LocalTime availTime, @Nullable String completionDeepLink, boolean isOnboarded);
}
