package com.disney.wdpro.ma.das.api;

import com.disney.wdpro.ma.das.api.config.DasApiConfig;
import com.disney.wdpro.ma.das.api.config.DasApiConfigProviderImpl;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasLocalizedErrorBody;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.asset.DasContentType;
import com.disney.wdpro.ma.das.api.model.response.DasAvailabilityResponse;
import com.disney.wdpro.ma.das.api.model.response.DasEligibilityResponse;
import com.disney.wdpro.ma.das.api.usecases.FdsCachedGetUserEligibilityUseCase;
import com.disney.wdpro.ma.das.api.usecases.FdsGetAvailableFacilitiesUseCase;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderErrorScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContentRepository;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.google.ar.core.ImageMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0096@¢\u0006\u0002\u0010\u0012J6\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/api/DasApiImpl;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "configProviderImpl", "Lcom/disney/wdpro/ma/das/api/config/DasApiConfigProviderImpl;", "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContentRepository;", "getUserEligibilityUseCase", "Lcom/disney/wdpro/ma/das/api/usecases/FdsCachedGetUserEligibilityUseCase;", "getAvailableFacilitiesUseCase", "Lcom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase;", "userEligibilityCache", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "<init>", "(Lcom/disney/wdpro/ma/das/api/config/DasApiConfigProviderImpl;Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContentRepository;Lcom/disney/wdpro/ma/das/api/usecases/FdsCachedGetUserEligibilityUseCase;Lcom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;)V", "getEligibility", "Lcom/disney/wdpro/ma/das/api/model/DasResult;", "Lcom/disney/wdpro/ma/das/api/model/response/DasEligibilityResponse;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFacilities", "Lcom/disney/wdpro/ma/das/api/model/response/DasAvailabilityResponse;", "facilityId", "", "withAssetType", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;", "parkId", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateEligibilityCache", "", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class DasApiImpl implements DasApi {

    @NotNull
    private final DasApiConfigProviderImpl configProviderImpl;

    @NotNull
    private final FdsGetAvailableFacilitiesUseCase getAvailableFacilitiesUseCase;

    @NotNull
    private final FdsCachedGetUserEligibilityUseCase getUserEligibilityUseCase;

    @NotNull
    private final FdsFinderScreenContentRepository screenContent;

    @NotNull
    private final FdsUserEligibilityCache userEligibilityCache;

    @Inject
    public DasApiImpl(@NotNull DasApiConfigProviderImpl dasApiConfigProviderImpl, @NotNull FdsFinderScreenContentRepository fdsFinderScreenContentRepository, @NotNull FdsCachedGetUserEligibilityUseCase fdsCachedGetUserEligibilityUseCase, @NotNull FdsGetAvailableFacilitiesUseCase fdsGetAvailableFacilitiesUseCase, @NotNull FdsUserEligibilityCache fdsUserEligibilityCache) {
        Intrinsics.checkNotNullParameter(dasApiConfigProviderImpl, "configProviderImpl");
        Intrinsics.checkNotNullParameter(fdsFinderScreenContentRepository, "screenContent");
        Intrinsics.checkNotNullParameter(fdsCachedGetUserEligibilityUseCase, "getUserEligibilityUseCase");
        Intrinsics.checkNotNullParameter(fdsGetAvailableFacilitiesUseCase, "getAvailableFacilitiesUseCase");
        Intrinsics.checkNotNullParameter(fdsUserEligibilityCache, "userEligibilityCache");
        this.configProviderImpl = dasApiConfigProviderImpl;
        this.screenContent = fdsFinderScreenContentRepository;
        this.getUserEligibilityUseCase = fdsCachedGetUserEligibilityUseCase;
        this.getAvailableFacilitiesUseCase = fdsGetAvailableFacilitiesUseCase;
        this.userEligibilityCache = fdsUserEligibilityCache;
    }

    @Override // com.disney.wdpro.ma.das.api.DasApi
    @Nullable
    public Object getEligibility(@NotNull Continuation<? super DasResult<DasEligibilityResponse, DasError>> continuation) {
        return !((DasApiConfig) ResultKt.successOr(this.configProviderImpl.getConfig(), new DasApiConfig(false))).isEnabled() ? new DasResult.Success(new DasEligibilityResponse(false)) : this.getUserEligibilityUseCase.invoke(continuation);
    }

    @Override // com.disney.wdpro.ma.das.api.DasApi
    @Nullable
    public Object getFacilities(@Nullable String str, @NotNull DasContentType dasContentType, @Nullable String str2, @NotNull Continuation<? super DasResult<DasAvailabilityResponse, DasError>> continuation) {
        FdsFinderErrorScreenContent defaultErrorMessage;
        FdsFinderScreenContent fdsFinderScreenContent;
        if (((DasApiConfig) ResultKt.successOr(this.configProviderImpl.getConfig(), new DasApiConfig(false))).isEnabled()) {
            return this.getAvailableFacilitiesUseCase.invoke(str, dasContentType, str2, continuation);
        }
        Result.Success screenContent = this.screenContent.getScreenContent();
        Result.Success success = screenContent instanceof Result.Success ? screenContent : null;
        if (success == null || (fdsFinderScreenContent = (FdsFinderScreenContent) success.getData()) == null || (defaultErrorMessage = fdsFinderScreenContent.getError()) == null) {
            defaultErrorMessage = FdsFinderErrorScreenContent.Companion.getDefaultErrorMessage();
        }
        return new DasResult.Failure(new DasError.NotEligible(new DasLocalizedErrorBody(defaultErrorMessage.getPrimaryMessage(), defaultErrorMessage.getSecondaryMessage())));
    }

    @Override // com.disney.wdpro.ma.das.api.DasApi
    public void invalidateEligibilityCache() {
        this.userEligibilityCache.invalidate();
    }
}
