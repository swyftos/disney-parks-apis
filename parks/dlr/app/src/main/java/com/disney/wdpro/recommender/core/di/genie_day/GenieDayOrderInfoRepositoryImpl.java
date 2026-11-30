package com.disney.wdpro.recommender.core.di.genie_day;

import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepositoryImpl;", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "<init>", "()V", "guestOrderMap", "", "", "", "Lcom/disney/wdpro/recommender/core/di/genie_day/PamPartyOrderInfo;", "getGenieDayOrderInfo", "itineraryItemId", "addGenieDayOrderInfo", "", "pamOrderInfo", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenieDayOrderInfoRepositoryImpl implements GenieDayOrderInfoRepository {
    public static final int $stable = 8;

    @NotNull
    private Map<String, ? extends List<PamPartyOrderInfo>> guestOrderMap = MapsKt.emptyMap();

    @Inject
    public GenieDayOrderInfoRepositoryImpl() {
    }

    @Override // com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository
    public void addGenieDayOrderInfo(@NotNull String itineraryItemId, @NotNull List<PamPartyOrderInfo> pamOrderInfo) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        Intrinsics.checkNotNullParameter(pamOrderInfo, "pamOrderInfo");
        if (pamOrderInfo.isEmpty()) {
            return;
        }
        Map<String, ? extends List<PamPartyOrderInfo>> mutableMap = MapsKt.toMutableMap(this.guestOrderMap);
        mutableMap.put(itineraryItemId, pamOrderInfo);
        this.guestOrderMap = mutableMap;
    }

    @Override // com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository
    @NotNull
    public List<PamPartyOrderInfo> getGenieDayOrderInfo(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        List<PamPartyOrderInfo> list = this.guestOrderMap.get(itineraryItemId);
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
