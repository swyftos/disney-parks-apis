package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource;

import com.couchbase.lite.internal.core.C4Constants;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tj\u0002`\n0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0013H\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0013H\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tj\u0002`\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManagerImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "dateTimeHelper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;", "getAvailableRegionsUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/region_resource/GetAvailableRegionsUseCase;", "dataAccess", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/AvailableRegionsData;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/NoQuery;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/region_resource/GetAvailableRegionsUseCase;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper;)V", "isCacheExpired", C4Constants.LogDomain.DEFAULT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllRegions", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "getRegionsAtLevel", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncRegions", "parentRegionId", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrReplaceStoredRegions", "availableRegions", "updateStoredRegions", "removeAllStoredRegions", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nAvailableRegionsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvailableRegionsManagerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n774#2:89\n865#2,2:90\n*S KotlinDebug\n*F\n+ 1 AvailableRegionsManagerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManagerImpl\n*L\n38#1:89\n38#1:90,2\n*E\n"})
public final class AvailableRegionsManagerImpl implements AvailableRegionsManager {
    private final DataAccess<AvailableRegionsData, Unit> dataAccess;
    private final DateTimeHelper dateTimeHelper;
    private final GetAvailableRegionsUseCase getAvailableRegionsUseCase;
    private final AvailableRegionsDataMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$getAllRegions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {}, l = {32}, m = "getAllRegions", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.getAllRegions(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$getRegionsAtLevel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {0}, l = {PinConfig.BITMAP_LENGTH_DP}, m = "getRegionsAtLevel", n = {"regionLevel"}, s = {"L$0"}, v = 1)
    static final class C03541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03541(Continuation<? super C03541> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.getRegionsAtLevel(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$isCacheExpired$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {}, l = {26}, m = "isCacheExpired", n = {}, s = {}, v = 1)
    static final class C03551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03551(Continuation<? super C03551> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.isCacheExpired(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl$syncRegions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl", f = "AvailableRegionsManagerImpl.kt", i = {0, 0}, l = {43}, m = "syncRegions", n = {"parentRegionId", "regionLevel"}, s = {"L$0", "L$1"}, v = 1)
    static final class C03561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03561(Continuation<? super C03561> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AvailableRegionsManagerImpl.this.syncRegions(null, null, this);
        }
    }

    @Inject
    public AvailableRegionsManagerImpl(DateTimeHelper dateTimeHelper, GetAvailableRegionsUseCase getAvailableRegionsUseCase, DataAccess<AvailableRegionsData, Unit> dataAccess, AvailableRegionsDataMapper availableRegionsDataMapper) {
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
    public void createOrReplaceStoredRegions(AvailableRegionsDTO availableRegions) {
        Intrinsics.checkNotNullParameter(availableRegions, "availableRegions");
        DataAccess.create$default(this.dataAccess, this.mapper.mapToData(availableRegions), null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager
    public Object getAllRegions(Continuation<? super AvailableRegionsDTO> continuation) {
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
    public Object getRegionsAtLevel(RegionLevelDTO regionLevelDTO, Continuation<? super AvailableRegionsDTO> continuation) {
        C03541 c03541;
        if (continuation instanceof C03541) {
            c03541 = (C03541) continuation;
            int i = c03541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03541.label = i - Integer.MIN_VALUE;
            } else {
                c03541 = new C03541(continuation);
            }
        } else {
            c03541 = new C03541(continuation);
        }
        Object allRegions = c03541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(allRegions);
            c03541.L$0 = regionLevelDTO;
            c03541.label = 1;
            allRegions = getAllRegions(c03541);
            if (allRegions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            regionLevelDTO = (RegionLevelDTO) c03541.L$0;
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
    public Object isCacheExpired(Continuation<? super Boolean> continuation) {
        C03551 c03551;
        if (continuation instanceof C03551) {
            c03551 = (C03551) continuation;
            int i = c03551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03551.label = i - Integer.MIN_VALUE;
            } else {
                c03551 = new C03551(continuation);
            }
        } else {
            c03551 = new C03551(continuation);
        }
        Object obj = c03551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03551.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DataAccess<AvailableRegionsData, Unit> dataAccess = this.dataAccess;
            c03551.label = 1;
            obj = DataAccess.read$default(dataAccess, null, c03551, 1, null);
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
    public Object syncRegions(String str, RegionLevelDTO regionLevelDTO, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C03561 c03561;
        if (continuation instanceof C03561) {
            c03561 = (C03561) continuation;
            int i = c03561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03561.label = i - Integer.MIN_VALUE;
            } else {
                c03561 = new C03561(continuation);
            }
        } else {
            c03561 = new C03561(continuation);
        }
        Object objInvoke = c03561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03561.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetAvailableRegionsUseCase getAvailableRegionsUseCase = this.getAvailableRegionsUseCase;
            AvailableRegionsRequestParams availableRegionsRequestParams = new AvailableRegionsRequestParams(regionLevelDTO, str, false, 4, null);
            c03561.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c03561.L$1 = SpillingKt.nullOutSpilledVariable(regionLevelDTO);
            c03561.label = 1;
            objInvoke = getAvailableRegionsUseCase.invoke(availableRegionsRequestParams, c03561);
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
    public void updateStoredRegions(AvailableRegionsDTO availableRegions) {
        Intrinsics.checkNotNullParameter(availableRegions, "availableRegions");
        DataAccess.update$default(this.dataAccess, this.mapper.mapToData(availableRegions), null, 2, null);
    }
}
