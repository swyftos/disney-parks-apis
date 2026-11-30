package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDTO;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/GetMyPlansTtlInteractorImpl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/GetMyPlansTtlInteractor;", "myPlansRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "defaultTtlInSeconds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;I)V", "execute", "ttlItemType", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/TtlItemType;", "TTLDefaultValues", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetMyPlansTtlInteractorImpl implements GetMyPlansTtlInteractor {

    @NotNull
    private static final TTLDefaultValues TTLDefaultValues = new TTLDefaultValues(null);

    @Deprecated
    public static final int VQ_TTL_VALUE = 300;
    private final int defaultTtlInSeconds;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/GetMyPlansTtlInteractorImpl$TTLDefaultValues;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "VQ_TTL_VALUE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class TTLDefaultValues {
        public /* synthetic */ TTLDefaultValues(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TTLDefaultValues() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TtlItemType.values().length];
            try {
                iArr[TtlItemType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TtlItemType.VIRTUAL_QUEUE_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GetMyPlansTtlInteractorImpl(@NotNull MyPlansRepository myPlansRepository, int i) {
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.myPlansRepository = myPlansRepository;
        this.defaultTtlInSeconds = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractor
    public int execute(@NotNull TtlItemType ttlItemType) throws NoWhenBranchMatchedException {
        List<MyPlansDTO.ServicesDTO.CacheExpirationTimes.ItemType> itemTypes;
        Intrinsics.checkNotNullParameter(ttlItemType, "ttlItemType");
        int i = WhenMappings.$EnumSwitchMapping$0[ttlItemType.ordinal()];
        if (i == 1) {
            MyPlansDTO.ServicesDTO.CacheExpirationTimes cacheExpirationTimes = this.myPlansRepository.getCacheExpirationTimes();
            return cacheExpirationTimes != null ? cacheExpirationTimes.getDefaultCacheExpirationTime() : this.defaultTtlInSeconds;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        MyPlansDTO.ServicesDTO.CacheExpirationTimes cacheExpirationTimes2 = this.myPlansRepository.getCacheExpirationTimes();
        MyPlansDTO.ServicesDTO.CacheExpirationTimes.ItemType itemType = null;
        Object obj = null;
        itemType = null;
        if (cacheExpirationTimes2 != null && (itemTypes = cacheExpirationTimes2.getItemTypes()) != null) {
            for (Object obj2 : itemTypes) {
                if (Intrinsics.areEqual(((MyPlansDTO.ServicesDTO.CacheExpirationTimes.ItemType) obj2).getType(), ttlItemType.getValue())) {
                    obj = obj2;
                    break;
                }
            }
            itemType = (MyPlansDTO.ServicesDTO.CacheExpirationTimes.ItemType) obj;
        }
        return itemType != null ? itemType.getTtl() : VQ_TTL_VALUE;
    }
}
