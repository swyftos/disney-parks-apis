package com.disney.wdpro.locationservices.location_regions.domain.use_case.region_resource;

import com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsRequestParams;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/region_resource/GetAvailableRegionsUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "repo", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/AvailableRegionsRepository;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/AvailableRegionsRepository;)V", "execute", "parameters", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetAvailableRegionsUseCase extends BaseIOUseCase<AvailableRegionsRequestParams, AvailableRegionsDTO> {

    @NotNull
    private final AvailableRegionsRepository repo;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.domain.use_case.region_resource.GetAvailableRegionsUseCase$execute$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.domain.use_case.region_resource.GetAvailableRegionsUseCase", f = "GetAvailableRegionsUseCase.kt", i = {0, 1}, l = {OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED}, m = "execute", n = {"parameters", "parameters"}, s = {"L$0", "L$0"}, v = 1)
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
            return GetAvailableRegionsUseCase.this.execute((AvailableRegionsRequestParams) null, (Continuation<? super AvailableRegionsDTO>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GetAvailableRegionsUseCase(@NotNull AvailableRegionsRepository availableRegionsRepository) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(availableRegionsRepository, "repo");
        this.repo = availableRegionsRepository;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase
    @Nullable
    public Object execute(@NotNull AvailableRegionsRequestParams availableRegionsRequestParams, @NotNull Continuation<? super AvailableRegionsDTO> continuation) {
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
        Object objRequest = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequest);
            AvailableRegionsRepository availableRegionsRepository = this.repo;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegionsRequestParams);
            anonymousClass1.label = 1;
            objRequest = availableRegionsRepository.request(availableRegionsRequestParams, anonymousClass1);
            if (objRequest != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequest);
            return objRequest;
        }
        availableRegionsRequestParams = (AvailableRegionsRequestParams) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objRequest);
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegionsRequestParams);
        anonymousClass1.label = 2;
        Object objFetch = ((BaseRepository.FetchOperation) objRequest).fetch(anonymousClass1);
        return objFetch == coroutine_suspended ? coroutine_suspended : objFetch;
    }
}
