package com.disney.wdpro.recommender.core.repository;

import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "", "getHomeTile", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "guestAffiliations", "", "", "getHomeTileDate", "regionIds", "maxCacheTimeout", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderGetHomeTileRepository {
    @NotNull
    V1ItineraryResponse getHomeTile(@NotNull List<String> guestAffiliations, @NotNull String getHomeTileDate, @Nullable List<String> regionIds, int maxCacheTimeout);
}
