package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestLocationsData;
import com.google.android.gms.maps.model.PinConfig;
import java.util.Date;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0016\u0010\u001b\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManagerImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "dateTimeHelper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;", "dataAccess", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestLocationsData;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsDataMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsDataMapper;)V", "isCacheExpiredForGuest", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createGPSPointsForGuest", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestLocationsDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "getGuestLocation", "limit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGPSPointsForGuest", "removeAllGPSPoints", "deleteLocationsByIds", "ids", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "deleteAllLocationsOlderThanDate", "date", "Ljava/util/Date;", "deleteOldestItemsThatExceedRowLimit", "rowLimit", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GPSPointsCacheManagerImpl implements GPSPointsCacheManager {

    @NotNull
    private final DataAccess<GuestLocationsData, GPSPointsQuery> dataAccess;

    @NotNull
    private final DateTimeHelper dateTimeHelper;

    @NotNull
    private final GPSPointsDataMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManagerImpl$getGuestLocation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManagerImpl", f = "GPSPointsCacheManagerImpl.kt", i = {0, 1}, l = {PinConfig.BITMAP_LENGTH_DP, 39}, m = "getGuestLocation", n = {"limit", "limit"}, s = {"L$0", "L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GPSPointsCacheManagerImpl.this.getGuestLocation(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManagerImpl$isCacheExpiredForGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManagerImpl", f = "GPSPointsCacheManagerImpl.kt", i = {0}, l = {23}, m = "isCacheExpiredForGuest", n = {"guestId"}, s = {"L$0"}, v = 1)
    static final class C00411 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00411(Continuation<? super C00411> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GPSPointsCacheManagerImpl.this.isCacheExpiredForGuest(null, this);
        }
    }

    @Inject
    public GPSPointsCacheManagerImpl(@NotNull DateTimeHelper dateTimeHelper, @NotNull DataAccess<GuestLocationsData, GPSPointsQuery> dataAccess, @NotNull GPSPointsDataMapper gPSPointsDataMapper) {
        Intrinsics.checkNotNullParameter(dateTimeHelper, "dateTimeHelper");
        Intrinsics.checkNotNullParameter(dataAccess, "dataAccess");
        Intrinsics.checkNotNullParameter(gPSPointsDataMapper, "mapper");
        this.dateTimeHelper = dateTimeHelper;
        this.dataAccess = dataAccess;
        this.mapper = gPSPointsDataMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    public void createGPSPointsForGuest(@NotNull GuestLocationsDTO guestLocationsDTO) {
        Intrinsics.checkNotNullParameter(guestLocationsDTO, "guestLocationsDTO");
        DataAccess.create$default(this.dataAccess, this.mapper.mapToData(guestLocationsDTO), null, 2, null);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    public void deleteAllLocationsOlderThanDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.dataAccess.delete(new GPSPointsQuery.DeleteOlderThanDate(date));
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    public void deleteLocationsByIds(@NotNull Set<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.dataAccess.delete(new GPSPointsQuery.DeleteIds(ids));
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    public void deleteOldestItemsThatExceedRowLimit(int rowLimit) {
        this.dataAccess.delete(new GPSPointsQuery.DeleteOldestItemsThatExceedLimit(rowLimit));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r7 == r1) goto L24;
     */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getGuestLocation(@Nullable Integer num, @NotNull Continuation<? super GuestLocationsDTO> continuation) {
        AnonymousClass1 anonymousClass1;
        GuestLocationsData guestLocationsData;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (num != null) {
                DataAccess<GuestLocationsData, GPSPointsQuery> dataAccess = this.dataAccess;
                GPSPointsQuery.LimitBy limitBy = new GPSPointsQuery.LimitBy(num.intValue());
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(num);
                anonymousClass1.label = 1;
                obj = dataAccess.read(limitBy, anonymousClass1);
            } else {
                DataAccess<GuestLocationsData, GPSPointsQuery> dataAccess2 = this.dataAccess;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(num);
                anonymousClass1.label = 2;
                obj = DataAccess.read$default(dataAccess2, null, anonymousClass1, 1, null);
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            guestLocationsData = (GuestLocationsData) obj;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            guestLocationsData = (GuestLocationsData) obj;
        }
        return guestLocationsData == null ? guestLocationsData : this.mapper.mapFrom(guestLocationsData);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    @Nullable
    public Object isCacheExpiredForGuest(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C00411 c00411;
        List<GPSPointDTO> listEmptyList;
        if (continuation instanceof C00411) {
            c00411 = (C00411) continuation;
            int i = c00411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00411.label = i - Integer.MIN_VALUE;
            } else {
                c00411 = new C00411(continuation);
            }
        } else {
            c00411 = new C00411(continuation);
        }
        Object guestLocation$default = c00411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00411.label;
        Object obj = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(guestLocation$default);
            c00411.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00411.label = 1;
            guestLocation$default = GPSPointsCacheManager.getGuestLocation$default(this, null, c00411, 1, null);
            if (guestLocation$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(guestLocation$default);
        }
        GuestLocationsDTO guestLocationsDTO = (GuestLocationsDTO) guestLocation$default;
        if (guestLocationsDTO == null || (listEmptyList = guestLocationsDTO.getGpsPoints()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        for (Object obj2 : listEmptyList) {
            if (this.dateTimeHelper.isOverTimeLimit(((GPSPointDTO) obj2).getEventTimestamp())) {
                obj = obj2;
                break;
            }
        }
        return Boxing.boxBoolean(((GPSPointDTO) obj) != null);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    public void removeAllGPSPoints() {
        DataAccess.delete$default(this.dataAccess, null, 1, null);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager
    public void updateGPSPointsForGuest(@NotNull GuestLocationsDTO guestLocationsDTO) {
        Intrinsics.checkNotNullParameter(guestLocationsDTO, "guestLocationsDTO");
        DataAccess.update$default(this.dataAccess, this.mapper.mapToData(guestLocationsDTO), null, 2, null);
    }
}
