package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelper;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.AvailableRegionsData;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.region_resource.GetAvailableRegionsUseCase;
import com.google.android.gms.maps.model.PinConfig;
import com.google.android.gms.vision.barcode.Barcode;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tj\u0002`\n0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0013H\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0013H\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tj\u0002`\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManagerImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "dateTimeHelper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;", "getAvailableRegionsUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/region_resource/GetAvailableRegionsUseCase;", "dataAccess", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/AvailableRegionsData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/NoQuery;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/region_resource/GetAvailableRegionsUseCase;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper;)V", "isCacheExpired", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllRegions", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "getRegionsAtLevel", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncRegions", "parentRegionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrReplaceStoredRegions", "availableRegions", "updateStoredRegions", "removeAllStoredRegions", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAvailableRegionsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvailableRegionsManagerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n774#2:89\n865#2,2:90\n*S KotlinDebug\n*F\n+ 1 AvailableRegionsManagerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManagerImpl\n*L\n38#1:89\n38#1:90,2\n*E\n"})
public final class AvailableRegionsManagerImpl implements AvailableRegionsManager {

    @NotNull
    private final DataAccess<AvailableRegionsData, Unit> dataAccess;

    @NotNull
    private final DateTimeHelper dateTimeHelper;

    @NotNull
    private final GetAvailableRegionsUseCase getAvailableRegionsUseCase;

    @NotNull
    private final AvailableRegionsDataMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$getAllRegions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {}, l = {Barcode.EAN_13}, m = "getAllRegions", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.getAllRegions(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$getRegionsAtLevel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {0}, l = {PinConfig.BITMAP_LENGTH_DP}, m = "getRegionsAtLevel", n = {"regionLevel"}, s = {"L$0"}, v = 1)
    static final class C00421 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00421(Continuation<? super C00421> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.getRegionsAtLevel(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$isCacheExpired$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {}, l = {PinConfig.BITMAP_WIDTH_DP}, m = "isCacheExpired", n = {}, s = {}, v = 1)
    static final class C00431 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00431(Continuation<? super C00431> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.isCacheExpired(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$syncRegions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {0, 0}, l = {43}, m = "syncRegions", n = {"parentRegionId", "regionLevel"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00441(Continuation<? super C00441> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.syncRegions(null, null, this);
        }
    }

    @Inject
    public AvailableRegionsManagerImpl(@NotNull DateTimeHelper dateTimeHelper, @NotNull GetAvailableRegionsUseCase getAvailableRegionsUseCase, @NotNull DataAccess<AvailableRegionsData, Unit> dataAccess, @NotNull AvailableRegionsDataMapper availableRegionsDataMapper) {
        Intrinsics.checkNotNullParameter(dateTimeHelper, "dateTimeHelper");
        Intrinsics.checkNotNullParameter(getAvailableRegionsUseCase, "getAvailableRegionsUseCase");
        Intrinsics.checkNotNullParameter(dataAccess, "dataAccess");
        Intrinsics.checkNotNullParameter(availableRegionsDataMapper, "mapper");
        this.dateTimeHelper = dateTimeHelper;
        this.getAvailableRegionsUseCase = getAvailableRegionsUseCase;
        this.dataAccess = dataAccess;
        this.mapper = availableRegionsDataMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    public void createOrReplaceStoredRegions(@NotNull AvailableRegionsDTO availableRegions) {
        Intrinsics.checkNotNullParameter(availableRegions, "availableRegions");
        DataAccess.create$default(this.dataAccess, this.mapper.mapToData(availableRegions), null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    @Nullable
    public Object getAllRegions(@NotNull Continuation<? super AvailableRegionsDTO> continuation) {
        AnonymousClass1 anonymousClass1;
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
            DataAccess<AvailableRegionsData, Unit> dataAccess = this.dataAccess;
            anonymousClass1.label = 1;
            obj = DataAccess.read$default(dataAccess, null, anonymousClass1, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AvailableRegionsData availableRegionsData = (AvailableRegionsData) obj;
        if (availableRegionsData == null) {
            return null;
        }
        return this.mapper.mapFrom(availableRegionsData);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    @Nullable
    public Object getRegionsAtLevel(@NotNull RegionLevelDTO regionLevelDTO, @NotNull Continuation<? super AvailableRegionsDTO> continuation) {
        C00421 c00421;
        if (continuation instanceof C00421) {
            c00421 = (C00421) continuation;
            int i = c00421.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00421.label = i - Integer.MIN_VALUE;
            } else {
                c00421 = new C00421(continuation);
            }
        } else {
            c00421 = new C00421(continuation);
        }
        Object allRegions = c00421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00421.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(allRegions);
            c00421.L$0 = regionLevelDTO;
            c00421.label = 1;
            allRegions = getAllRegions(c00421);
            if (allRegions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            regionLevelDTO = (RegionLevelDTO) c00421.L$0;
            ResultKt.throwOnFailure(allRegions);
        }
        AvailableRegionsDTO availableRegionsDTO = (AvailableRegionsDTO) allRegions;
        if (availableRegionsDTO == null) {
            return null;
        }
        List<RegionDTO> availableRegions = availableRegionsDTO.getAvailableRegions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : availableRegions) {
            if (((RegionDTO) obj).getRegionLevel() == regionLevelDTO) {
                arrayList.add(obj);
            }
        }
        return new AvailableRegionsDTO(availableRegionsDTO.getRegionsTimestamp(), arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    @Nullable
    public Object isCacheExpired(@NotNull Continuation<? super Boolean> continuation) {
        C00431 c00431;
        if (continuation instanceof C00431) {
            c00431 = (C00431) continuation;
            int i = c00431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00431.label = i - Integer.MIN_VALUE;
            } else {
                c00431 = new C00431(continuation);
            }
        } else {
            c00431 = new C00431(continuation);
        }
        Object obj = c00431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00431.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DataAccess<AvailableRegionsData, Unit> dataAccess = this.dataAccess;
            c00431.label = 1;
            obj = DataAccess.read$default(dataAccess, null, c00431, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AvailableRegionsData availableRegionsData = (AvailableRegionsData) obj;
        if (availableRegionsData == null) {
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(this.dateTimeHelper.isOverTimeLimit(availableRegionsData.getServiceTimeStamp()) && !availableRegionsData.getAvailableRegionsData().isEmpty());
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    public void removeAllStoredRegions() {
        DataAccess.delete$default(this.dataAccess, null, 1, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    @Nullable
    public Object syncRegions(@Nullable String str, @Nullable RegionLevelDTO regionLevelDTO, @NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00441 c00441;
        if (continuation instanceof C00441) {
            c00441 = (C00441) continuation;
            int i = c00441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00441.label = i - Integer.MIN_VALUE;
            } else {
                c00441 = new C00441(continuation);
            }
        } else {
            c00441 = new C00441(continuation);
        }
        Object objInvoke = c00441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00441.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetAvailableRegionsUseCase getAvailableRegionsUseCase = this.getAvailableRegionsUseCase;
            AvailableRegionsRequestParams availableRegionsRequestParams = new AvailableRegionsRequestParams(regionLevelDTO, str, false, 4, null);
            c00441.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00441.L$1 = SpillingKt.nullOutSpilledVariable(regionLevelDTO);
            c00441.label = 1;
            objInvoke = getAvailableRegionsUseCase.invoke(availableRegionsRequestParams, c00441);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        Result result = (Result) objInvoke;
        if (result instanceof Result.Success) {
            Result.Success success = (Result.Success) result;
            LogInstrumentation.d("DLEventLogger", "Synced Regions: " + success.getData());
            createOrReplaceStoredRegions((AvailableRegionsDTO) success.getData());
        } else {
            if (!(result instanceof Result.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            Boxing.boxInt(LogInstrumentation.d("DLEventLogger", "Failed to sync regions", (Throwable) ((Result.Error) result).getError()));
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    public void updateStoredRegions(@NotNull AvailableRegionsDTO availableRegions) {
        Intrinsics.checkNotNullParameter(availableRegions, "availableRegions");
        DataAccess.update$default(this.dataAccess, this.mapper.mapToData(availableRegions), null, 2, null);
    }
}
