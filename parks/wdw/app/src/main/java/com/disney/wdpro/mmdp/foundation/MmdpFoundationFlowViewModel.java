package com.disney.wdpro.mmdp.foundation;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.ext.passes.PassesCollectionsExtensionsKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPasses;
import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCase;
import com.disney.wdpro.mmdp.errors.DigitalPassContentValidationException;
import com.disney.wdpro.mmdp.errors.DigitalPassDisabledException;
import com.disney.wdpro.mmdp.errors.DigitalPassNoContentException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\"B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u001e\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPassesUseCase;", "checkEligibilityAndPassesUseCase", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "getDigitalPassEnabledForAppVersion", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "cmsDynamicData", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPassesUseCase;Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPasses;", "validatePreconditions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "loadDigitalPassData", "()V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPassesUseCase;", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "foundationFlowActionsLiveData", "Landroidx/lifecycle/r0;", "getFoundationFlowActionsLiveData", "()Landroidx/lifecycle/r0;", "FoundationFlowState", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpFoundationFlowViewModel extends r1 {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MmdpCheckEligibilityAndPassesUseCase checkEligibilityAndPassesUseCase;

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> cmsDynamicData;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final r0<FoundationFlowState> foundationFlowActionsLiveData;

    @NotNull
    private final MmdpIsDigitalPassEnabledForAppVersionUseCase getDigitalPassEnabledForAppVersion;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "", "<init>", "()V", "EnrollmentIneligibleState", "DigitalPassDisabled", "ExistingPassesState", "NoPassesState", "ErrorLoadingDataState", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$DigitalPassDisabled;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$EnrollmentIneligibleState;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$ErrorLoadingDataState;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$ExistingPassesState;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$NoPassesState;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class FoundationFlowState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$DigitalPassDisabled;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class DigitalPassDisabled extends FoundationFlowState {

            @NotNull
            public static final DigitalPassDisabled INSTANCE = new DigitalPassDisabled();

            private DigitalPassDisabled() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$EnrollmentIneligibleState;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class EnrollmentIneligibleState extends FoundationFlowState {

            @NotNull
            public static final EnrollmentIneligibleState INSTANCE = new EnrollmentIneligibleState();

            private EnrollmentIneligibleState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$ErrorLoadingDataState;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorLoadingDataState extends FoundationFlowState {

            @NotNull
            public static final ErrorLoadingDataState INSTANCE = new ErrorLoadingDataState();

            private ErrorLoadingDataState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$ExistingPassesState;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "guestPassesDetail", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;)V", "getGuestPassesDetail", "()Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExistingPassesState extends FoundationFlowState {

            @NotNull
            private final MmdpGuestPassesDetail guestPassesDetail;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExistingPassesState(@NotNull MmdpGuestPassesDetail mmdpGuestPassesDetail) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpGuestPassesDetail, "guestPassesDetail");
                this.guestPassesDetail = mmdpGuestPassesDetail;
            }

            public static /* synthetic */ ExistingPassesState copy$default(ExistingPassesState existingPassesState, MmdpGuestPassesDetail mmdpGuestPassesDetail, int i, Object obj) {
                if ((i & 1) != 0) {
                    mmdpGuestPassesDetail = existingPassesState.guestPassesDetail;
                }
                return existingPassesState.copy(mmdpGuestPassesDetail);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MmdpGuestPassesDetail getGuestPassesDetail() {
                return this.guestPassesDetail;
            }

            @NotNull
            public final ExistingPassesState copy(@NotNull MmdpGuestPassesDetail guestPassesDetail) {
                Intrinsics.checkNotNullParameter(guestPassesDetail, "guestPassesDetail");
                return new ExistingPassesState(guestPassesDetail);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ExistingPassesState) && Intrinsics.areEqual(this.guestPassesDetail, ((ExistingPassesState) other).guestPassesDetail);
            }

            @NotNull
            public final MmdpGuestPassesDetail getGuestPassesDetail() {
                return this.guestPassesDetail;
            }

            public int hashCode() {
                return this.guestPassesDetail.hashCode();
            }

            @NotNull
            public String toString() {
                return "ExistingPassesState(guestPassesDetail=" + this.guestPassesDetail + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState$NoPassesState;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class NoPassesState extends FoundationFlowState {

            @NotNull
            public static final NoPassesState INSTANCE = new NoPassesState();

            private NoPassesState() {
                super(null);
            }
        }

        public /* synthetic */ FoundationFlowState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private FoundationFlowState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.foundation.MmdpFoundationFlowViewModel$loadDigitalPassData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.foundation.MmdpFoundationFlowViewModel$loadDigitalPassData$1", f = "MmdpFoundationFlowViewModel.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpFoundationFlowViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object existingPassesState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MmdpFoundationFlowViewModel mmdpFoundationFlowViewModel = MmdpFoundationFlowViewModel.this;
                this.label = 1;
                obj = mmdpFoundationFlowViewModel.validatePreconditions(this);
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
            r0<FoundationFlowState> foundationFlowActionsLiveData = MmdpFoundationFlowViewModel.this.getFoundationFlowActionsLiveData();
            if (success instanceof Result.Success) {
                MmdpCheckEligibilityAndPasses mmdpCheckEligibilityAndPasses = (MmdpCheckEligibilityAndPasses) success.getData();
                if (PassesCollectionsExtensionsKt.anyActivePass(mmdpCheckEligibilityAndPasses.getGuestPassesDetail().getGuestPasses())) {
                    existingPassesState = new FoundationFlowState.ExistingPassesState(mmdpCheckEligibilityAndPasses.getGuestPassesDetail());
                } else {
                    existingPassesState = mmdpCheckEligibilityAndPasses.getAllowedForDigitalPass() ? FoundationFlowState.NoPassesState.INSTANCE : FoundationFlowState.EnrollmentIneligibleState.INSTANCE;
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) success;
                MmdpFoundationFlowViewModel.this.crashHelper.recordHandledException(failure.getException());
                existingPassesState = failure.getException() instanceof DigitalPassDisabledException ? FoundationFlowState.DigitalPassDisabled.INSTANCE : FoundationFlowState.ErrorLoadingDataState.INSTANCE;
            }
            foundationFlowActionsLiveData.setValue(existingPassesState);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.foundation.MmdpFoundationFlowViewModel$validatePreconditions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.foundation.MmdpFoundationFlowViewModel", f = "MmdpFoundationFlowViewModel.kt", i = {0, 0, 0}, l = {70}, m = "validatePreconditions", n = {"documentValidationResult", "it", "$i$a$-let-MmdpFoundationFlowViewModel$validatePreconditions$2"}, s = {"L$0", "L$1", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C00081 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00081(Continuation<? super C00081> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpFoundationFlowViewModel.this.validatePreconditions(this);
        }
    }

    @Inject
    public MmdpFoundationFlowViewModel(@NotNull AuthenticationManager authenticationManager, @NotNull MmdpCheckEligibilityAndPassesUseCase mmdpCheckEligibilityAndPassesUseCase, @NotNull MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase, @NotNull o oVar, @NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mmdpCheckEligibilityAndPassesUseCase, "checkEligibilityAndPassesUseCase");
        Intrinsics.checkNotNullParameter(mmdpIsDigitalPassEnabledForAppVersionUseCase, "getDigitalPassEnabledForAppVersion");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "cmsDynamicData");
        this.authenticationManager = authenticationManager;
        this.checkEligibilityAndPassesUseCase = mmdpCheckEligibilityAndPassesUseCase;
        this.getDigitalPassEnabledForAppVersion = mmdpIsDigitalPassEnabledForAppVersionUseCase;
        this.crashHelper = oVar;
        this.cmsDynamicData = mmdpDynamicData;
        this.foundationFlowActionsLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object validatePreconditions(Continuation<? super Result<MmdpCheckEligibilityAndPasses>> continuation) {
        C00081 c00081;
        MmdpDocumentValidation.ValidationResult validationResultIsValid;
        if (continuation instanceof C00081) {
            c00081 = (C00081) continuation;
            int i = c00081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00081.label = i - Integer.MIN_VALUE;
            } else {
                c00081 = new C00081(continuation);
            }
        } else {
            c00081 = new C00081(continuation);
        }
        Object objInvoke = c00081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00081.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            if (!this.getDigitalPassEnabledForAppVersion.invoke()) {
                return new Result.Failure(new DigitalPassDisabledException());
            }
            MmdpCMSDocument document = this.cmsDynamicData.getDocument();
            if (document == null || (validationResultIsValid = document.isValid()) == null) {
                return new Result.Failure(new DigitalPassNoContentException());
            }
            if (validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed) {
                return new Result.Failure(new DigitalPassContentValidationException(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields().toString()));
            }
            String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(this.authenticationManager);
            if (loggedInUserSwid != null) {
                MmdpCheckEligibilityAndPassesUseCase mmdpCheckEligibilityAndPassesUseCase = this.checkEligibilityAndPassesUseCase;
                c00081.L$0 = SpillingKt.nullOutSpilledVariable(validationResultIsValid);
                c00081.L$1 = SpillingKt.nullOutSpilledVariable(loggedInUserSwid);
                c00081.I$0 = 0;
                c00081.label = 1;
                objInvoke = mmdpCheckEligibilityAndPassesUseCase.invoke(loggedInUserSwid, c00081);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new Result.Failure(new IllegalStateException("Guest must be logged in"));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objInvoke);
        Result result = (Result) objInvoke;
        if (result != null) {
            return result;
        }
        return new Result.Failure(new IllegalStateException("Guest must be logged in"));
    }

    @NotNull
    public final r0<FoundationFlowState> getFoundationFlowActionsLiveData() {
        return this.foundationFlowActionsLiveData;
    }

    public final void loadDigitalPassData() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
