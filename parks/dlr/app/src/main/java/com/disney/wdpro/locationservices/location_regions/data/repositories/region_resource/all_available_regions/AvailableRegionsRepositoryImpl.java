package com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions;

import com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.AvailableRegionsDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.RegionLevelMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsRequestParams;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/AvailableRegionsRepositoryImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/AvailableRegionsRepository;", "apiClient", "Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", "availableRegionsDTOMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/AvailableRegionsDTOMapper;", "regionLevelMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/RegionLevelMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/AvailableRegionsDTOMapper;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/RegionLevelMapper;)V", "request", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository$FetchOperation;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "input", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsRequestParams;", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AvailableRegionsRepositoryImpl implements AvailableRegionsRepository {

    @NotNull
    private final LocationRegionsApiClient apiClient;

    @NotNull
    private final AvailableRegionsDTOMapper availableRegionsDTOMapper;

    @NotNull
    private final RegionLevelMapper regionLevelMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepositoryImpl$request$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepositoryImpl$request$2", f = "AvailableRegionsRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super AvailableRegionsDTO>, Object> {
        final /* synthetic */ AvailableRegionsRequestParams $input;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AvailableRegionsRequestParams availableRegionsRequestParams, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$input = availableRegionsRequestParams;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AvailableRegionsRepositoryImpl.this.new AnonymousClass2(this.$input, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return AvailableRegionsRepositoryImpl.this.availableRegionsDTOMapper.map(AvailableRegionsRepositoryImpl.this.apiClient.regionResource().getAvailableRegions(AvailableRegionsRepositoryImpl.this.regionLevelMapper.map(this.$input.getLevel()), this.$input.getParentRegionId(), this.$input.getIncludeParentRegion()));
        }

        public final Object invoke(p0 p0Var, Continuation<? super AvailableRegionsDTO> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public AvailableRegionsRepositoryImpl(@NotNull LocationRegionsApiClient locationRegionsApiClient, @NotNull AvailableRegionsDTOMapper availableRegionsDTOMapper, @NotNull RegionLevelMapper regionLevelMapper) {
        Intrinsics.checkNotNullParameter(locationRegionsApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(availableRegionsDTOMapper, "availableRegionsDTOMapper");
        Intrinsics.checkNotNullParameter(regionLevelMapper, "regionLevelMapper");
        this.apiClient = locationRegionsApiClient;
        this.availableRegionsDTOMapper = availableRegionsDTOMapper;
        this.regionLevelMapper = regionLevelMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository
    @Nullable
    public Object request(@NotNull AvailableRegionsRequestParams availableRegionsRequestParams, @NotNull Continuation<? super BaseRepository.FetchOperation<AvailableRegionsDTO>> continuation) {
        return new BaseRepository.FetchOperation(null, new AnonymousClass2(availableRegionsRequestParams, null), 1, null);
    }
}
