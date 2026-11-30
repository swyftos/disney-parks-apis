package com.disney.wdpro.mmdp.api;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.model.eligibility.MmdpGuestEligibilityInformation;
import com.disney.wdpro.mmdp.data.task.executor.MmdpAppStartupTaskExecutor;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsEnrollmentStatusApiEnabledUseCase;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/mmdp/api/DigitalPassImpl;", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;", "getGuestEligibilityInformation", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "enrollmentFlowCompletionCache", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/mmdp/data/task/executor/MmdpAppStartupTaskExecutor;", "appStartupTaskExecutor", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "getDigitalPassEnabledForAppVersion", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsEnrollmentStatusApiEnabledUseCase;", "isEnrollmentStatusApiEnabledUseCase", "<init>", "(Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/mmdp/data/task/executor/MmdpAppStartupTaskExecutor;Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsEnrollmentStatusApiEnabledUseCase;)V", "", "initialize", "()V", "Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatusRequest;", "request", "Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;", "getEnrollmentStatus", "(Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatusRequest;)Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/mmdp/data/task/executor/MmdpAppStartupTaskExecutor;", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsEnrollmentStatusApiEnabledUseCase;", "mmdp-api_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DigitalPassImpl implements DigitalPass {

    @NotNull
    private final MmdpAppStartupTaskExecutor appStartupTaskExecutor;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MmdpEnrollmentFlowCompletionCache enrollmentFlowCompletionCache;

    @NotNull
    private final MmdpIsDigitalPassEnabledForAppVersionUseCase getDigitalPassEnabledForAppVersion;

    @NotNull
    private final MmdpGetGuestEligibilityInformation getGuestEligibilityInformation;

    @NotNull
    private final MmdpIsEnrollmentStatusApiEnabledUseCase isEnrollmentStatusApiEnabledUseCase;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.api.DigitalPassImpl$getEnrollmentStatus$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.api.DigitalPassImpl$getEnrollmentStatus$1", f = "DigitalPassImpl.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super DigitalPass.EnrollmentStatus>, Object> {
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigitalPassImpl.this.new AnonymousClass1(this.$swid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (DigitalPassImpl.this.enrollmentFlowCompletionCache.isCompleted()) {
                    return DigitalPass.EnrollmentStatus.COMPLETED;
                }
                MmdpGetGuestEligibilityInformation mmdpGetGuestEligibilityInformation = DigitalPassImpl.this.getGuestEligibilityInformation;
                String str = this.$swid;
                this.label = 1;
                obj = mmdpGetGuestEligibilityInformation.invoke(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (!(success instanceof Result.Success)) {
                return DigitalPass.EnrollmentStatus.DISABLED;
            }
            Result.Success success2 = success;
            if (((MmdpGuestEligibilityInformation) success2.getData()).getHasDigitalPasses()) {
                return DigitalPass.EnrollmentStatus.COMPLETED;
            }
            return !((MmdpGuestEligibilityInformation) success2.getData()).isEligibleToCreatePasses() ? DigitalPass.EnrollmentStatus.DISABLED : DigitalPass.EnrollmentStatus.INCOMPLETE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super DigitalPass.EnrollmentStatus> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DigitalPassImpl(@NotNull MmdpGetGuestEligibilityInformation mmdpGetGuestEligibilityInformation, @NotNull MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, @NotNull f fVar, @NotNull MmdpAppStartupTaskExecutor mmdpAppStartupTaskExecutor, @NotNull MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase, @NotNull MmdpIsEnrollmentStatusApiEnabledUseCase mmdpIsEnrollmentStatusApiEnabledUseCase) {
        Intrinsics.checkNotNullParameter(mmdpGetGuestEligibilityInformation, "getGuestEligibilityInformation");
        Intrinsics.checkNotNullParameter(mmdpEnrollmentFlowCompletionCache, "enrollmentFlowCompletionCache");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mmdpAppStartupTaskExecutor, "appStartupTaskExecutor");
        Intrinsics.checkNotNullParameter(mmdpIsDigitalPassEnabledForAppVersionUseCase, "getDigitalPassEnabledForAppVersion");
        Intrinsics.checkNotNullParameter(mmdpIsEnrollmentStatusApiEnabledUseCase, "isEnrollmentStatusApiEnabledUseCase");
        this.getGuestEligibilityInformation = mmdpGetGuestEligibilityInformation;
        this.enrollmentFlowCompletionCache = mmdpEnrollmentFlowCompletionCache;
        this.authenticationManager = fVar;
        this.appStartupTaskExecutor = mmdpAppStartupTaskExecutor;
        this.getDigitalPassEnabledForAppVersion = mmdpIsDigitalPassEnabledForAppVersionUseCase;
        this.isEnrollmentStatusApiEnabledUseCase = mmdpIsEnrollmentStatusApiEnabledUseCase;
    }

    @Override // com.disney.wdpro.mmdp.api.DigitalPass
    @NotNull
    public DigitalPass.EnrollmentStatus getEnrollmentStatus(@NotNull DigitalPass.EnrollmentStatusRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(this.authenticationManager);
        return (this.isEnrollmentStatusApiEnabledUseCase.invoke() && this.getDigitalPassEnabledForAppVersion.invoke() && loggedInUserSwid != null) ? (DigitalPass.EnrollmentStatus) i.f((CoroutineContext) null, new AnonymousClass1(loggedInUserSwid, null), 1, (Object) null) : DigitalPass.EnrollmentStatus.DISABLED;
    }

    @Override // com.disney.wdpro.mmdp.api.DigitalPass
    public void initialize() {
        if (this.getDigitalPassEnabledForAppVersion.invoke()) {
            this.appStartupTaskExecutor.initialize();
        }
    }
}
