package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.DTOToUploadSingleGuestGPSRequestMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.model.UploadSingleGuestGPSLocationsRequestParams;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseServiceResponse;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/UploadSingleGuestGPSLocationRepositoryImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/UploadSingleGuestGPSLocationsRepository;", "apiClient", "Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", "requestMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/DTOToUploadSingleGuestGPSRequestMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/DTOToUploadSingleGuestGPSRequestMapper;)V", "request", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository$FetchOperation;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseServiceResponse;", "input", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/model/UploadSingleGuestGPSLocationsRequestParams;", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/model/UploadSingleGuestGPSLocationsRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UploadSingleGuestGPSLocationRepositoryImpl implements UploadSingleGuestGPSLocationsRepository {

    @NotNull
    private final LocationRegionsApiClient apiClient;

    @NotNull
    private final DTOToUploadSingleGuestGPSRequestMapper requestMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationRepositoryImpl$request$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseServiceResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseServiceResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationRepositoryImpl$request$2", f = "UploadSingleGuestGPSLocationRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super BaseServiceResponse>, Object> {
        final /* synthetic */ UploadSingleGuestGPSLocationsRequestParams $input;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(UploadSingleGuestGPSLocationsRequestParams uploadSingleGuestGPSLocationsRequestParams, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$input = uploadSingleGuestGPSLocationsRequestParams;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UploadSingleGuestGPSLocationRepositoryImpl.this.new AnonymousClass2(this.$input, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f0<Unit> f0VarUploadSingleGuestGPSLocations = UploadSingleGuestGPSLocationRepositoryImpl.this.apiClient.inputResource().uploadSingleGuestGPSLocations(UploadSingleGuestGPSLocationRepositoryImpl.this.requestMapper.map(this.$input));
            return new BaseServiceResponse(com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.isSuccessful(f0VarUploadSingleGuestGPSLocations), com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.getErrorMessage(f0VarUploadSingleGuestGPSLocations));
        }

        public final Object invoke(p0 p0Var, Continuation<? super BaseServiceResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public UploadSingleGuestGPSLocationRepositoryImpl(@NotNull LocationRegionsApiClient locationRegionsApiClient, @NotNull DTOToUploadSingleGuestGPSRequestMapper dTOToUploadSingleGuestGPSRequestMapper) {
        Intrinsics.checkNotNullParameter(locationRegionsApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(dTOToUploadSingleGuestGPSRequestMapper, "requestMapper");
        this.apiClient = locationRegionsApiClient;
        this.requestMapper = dTOToUploadSingleGuestGPSRequestMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository
    @Nullable
    public Object request(@NotNull UploadSingleGuestGPSLocationsRequestParams uploadSingleGuestGPSLocationsRequestParams, @NotNull Continuation<? super BaseRepository.FetchOperation<BaseServiceResponse>> continuation) {
        return new BaseRepository.FetchOperation(null, new AnonymousClass2(uploadSingleGuestGPSLocationsRequestParams, null), 1, null);
    }
}
