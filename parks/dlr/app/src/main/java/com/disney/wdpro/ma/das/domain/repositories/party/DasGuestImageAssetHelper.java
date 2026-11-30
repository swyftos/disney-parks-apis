package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getGuestAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "characterId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasGuestImageAssetHelper {
    @NotNull
    MAAssetType getGuestAssetType(@Nullable String characterId, @Nullable DasGuestModel.AdmissionType admissionType);
}
