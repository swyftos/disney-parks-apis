package com.disney.wdpro.mmdp.data.endpoints;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import com.disney.wdpro.mmdp.services.MmdpApiClient;
import com.disney.wdpro.mmdp.services.models.check_for_passes.MmdpEligibilityResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096B¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/endpoints/MmdpOverrideableEligibilityInformationService;", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpEnrollmentInformationService;", "mmdpApiClient", "Lcom/disney/wdpro/mmdp/services/MmdpApiClient;", "mmdpSecretConfig", "Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "<init>", "(Lcom/disney/wdpro/mmdp/services/MmdpApiClient;Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/services/models/check_for_passes/MmdpEligibilityResponse;", "guestIds", "", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpOverrideableEligibilityInformationService implements MmdpEnrollmentInformationService {

    @NotNull
    private final MmdpApiClient mmdpApiClient;

    @NotNull
    private final MmdpSecretConfig mmdpSecretConfig;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.endpoints.MmdpOverrideableEligibilityInformationService$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/services/models/check_for_passes/MmdpEligibilityResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.endpoints.MmdpOverrideableEligibilityInformationService$invoke$2", f = "MmdpEnrollmentInformationService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nMmdpEnrollmentInformationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpEnrollmentInformationService.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpOverrideableEligibilityInformationService$invoke$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,58:1\n92#2,3:59\n*S KotlinDebug\n*F\n+ 1 MmdpEnrollmentInformationService.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpOverrideableEligibilityInformationService$invoke$2\n*L\n46#1:59,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends MmdpEligibilityResponse>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpOverrideableEligibilityInformationService.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                boolean overrideEligibility = MmdpOverrideableEligibilityInformationService.this.mmdpSecretConfig.getOverrideEligibility();
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(MmdpOverrideableEligibilityInformationService.this.mmdpApiClient.checkGuestForPasses());
                if (!overrideEligibility) {
                    return result;
                }
                if (result instanceof Result.Success) {
                    return new Result.Success(new MmdpEligibilityResponse(((MmdpEligibilityResponse) result.getData()).getHasDigitalPass(), overrideEligibility));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                return new Result.Failure(e);
            } catch (Exception e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<MmdpEligibilityResponse>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MmdpOverrideableEligibilityInformationService(@NotNull MmdpApiClient mmdpApiClient, @NotNull MmdpSecretConfig mmdpSecretConfig) {
        Intrinsics.checkNotNullParameter(mmdpApiClient, "mmdpApiClient");
        Intrinsics.checkNotNullParameter(mmdpSecretConfig, "mmdpSecretConfig");
        this.mmdpApiClient = mmdpApiClient;
        this.mmdpSecretConfig = mmdpSecretConfig;
    }

    @Override // com.disney.wdpro.mmdp.data.endpoints.MmdpEnrollmentInformationService
    @Nullable
    public Object invoke(@NotNull List<String> list, @NotNull Continuation<? super Result<MmdpEligibilityResponse>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }
}
