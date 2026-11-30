package com.disney.wdpro.recommender.services;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.recommender.services.model.GetHomeTileResponse;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J/\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000eJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.REGION_IDS, "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "getHomeTile", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", RecommenderServiceConstants.DATE, "facilityId", "Lcom/disney/wdpro/recommender/services/EmptyResponse;", "removeRecommendation", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "type", "removeReminder", "addMustDo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "", "cleanCache", "()V", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderServiceApi extends CacheContextModifier<RecommenderServiceApi> {
    @NotNull
    f0<EmptyResponse> addMustDo(@NotNull String date, @NotNull String facilityId, @NotNull String parkId) throws IOException;

    @CacheEvict(regions = {RecommenderServiceConstants.REGION_RECOMMENDER})
    void cleanCache();

    @NotNull
    f0<GetHomeTileResponse> getHomeTile(@Nullable String parkId, @Nullable List<String> regionIds) throws IOException;

    @NotNull
    f0<EmptyResponse> removeRecommendation(@NotNull String date, @NotNull String facilityId) throws IOException;

    @NotNull
    f0<EmptyResponse> removeReminder(@NotNull String type, @NotNull String date) throws IOException;
}
