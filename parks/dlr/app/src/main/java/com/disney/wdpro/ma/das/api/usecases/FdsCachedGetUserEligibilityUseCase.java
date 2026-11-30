package com.disney.wdpro.ma.das.api.usecases;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasLocalizedErrorBody;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.response.DasEligibilityResponse;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderErrorScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContentRepository;
import com.disney.wdpro.ma.das.domain.model.FdsUserEligibilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepository;
import com.disney.wdpro.ma.support.core.result.Result;
import com.google.ar.core.ImageMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/das/api/usecases/FdsCachedGetUserEligibilityUseCase;", "", "eligibilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;", "screenContentRepository", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContentRepository;", "<init>", "(Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContentRepository;)V", "invoke", "Lcom/disney/wdpro/ma/das/api/model/DasResult;", "Lcom/disney/wdpro/ma/das/api/model/response/DasEligibilityResponse;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class FdsCachedGetUserEligibilityUseCase {

    @NotNull
    private final DasUserEligibilityRepository eligibilityRepository;

    @NotNull
    private final FdsFinderScreenContentRepository screenContentRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.api.usecases.FdsCachedGetUserEligibilityUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.api.usecases.FdsCachedGetUserEligibilityUseCase", f = "FdsCachedGetUserEligibilityUseCase.kt", i = {}, l = {28}, m = "invoke", n = {}, s = {}, v = ImageMetadata.COLOR_CORRECTION_TRANSFORM)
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
            return FdsCachedGetUserEligibilityUseCase.this.invoke(this);
        }
    }

    @Inject
    public FdsCachedGetUserEligibilityUseCase(@NotNull DasUserEligibilityRepository dasUserEligibilityRepository, @NotNull FdsFinderScreenContentRepository fdsFinderScreenContentRepository) {
        Intrinsics.checkNotNullParameter(dasUserEligibilityRepository, "eligibilityRepository");
        Intrinsics.checkNotNullParameter(fdsFinderScreenContentRepository, "screenContentRepository");
        this.eligibilityRepository = dasUserEligibilityRepository;
        this.screenContentRepository = fdsFinderScreenContentRepository;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super DasResult<DasEligibilityResponse, DasError>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        FdsFinderErrorScreenContent defaultErrorMessage;
        FdsFinderScreenContent fdsFinderScreenContent;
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
        Object userEligibility = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(userEligibility);
            DasUserEligibilityRepository dasUserEligibilityRepository = this.eligibilityRepository;
            anonymousClass1.label = 1;
            userEligibility = dasUserEligibilityRepository.getUserEligibility(anonymousClass1);
            if (userEligibility == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(userEligibility);
        }
        Result.Success success = (Result) userEligibility;
        Result.Success screenContent = this.screenContentRepository.getScreenContent();
        Result.Success success2 = screenContent instanceof Result.Success ? screenContent : null;
        if (success2 == null || (fdsFinderScreenContent = (FdsFinderScreenContent) success2.getData()) == null || (defaultErrorMessage = fdsFinderScreenContent.getError()) == null) {
            defaultErrorMessage = FdsFinderErrorScreenContent.Companion.getDefaultErrorMessage();
        }
        if (success instanceof Result.Success) {
            return new DasResult.Success(new DasEligibilityResponse(((FdsUserEligibilityResponse) success.getData()).getEligible()));
        }
        if (!(success instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        Result.Failure failure = (Result.Failure) success;
        j0 exception = failure.getException();
        return exception instanceof j0 ? new DasResult.Failure(new DasError.ServiceError(new DasLocalizedErrorBody(defaultErrorMessage.getPrimaryMessage(), defaultErrorMessage.getSecondaryMessage()), exception.getStatusCode())) : new DasResult.Failure(new DasError.UnknownError(new DasLocalizedErrorBody(defaultErrorMessage.getPrimaryMessage(), defaultErrorMessage.getSecondaryMessage()), failure.getException()));
    }
}
