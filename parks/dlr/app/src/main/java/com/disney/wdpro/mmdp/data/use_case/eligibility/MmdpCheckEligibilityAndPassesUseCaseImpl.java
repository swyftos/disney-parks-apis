package com.disney.wdpro.mmdp.data.use_case.eligibility;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.ext.passes.PassesCollectionsExtensionsKt;
import com.disney.wdpro.mmdp.data.model.eligibility.MmdpGuestEligibilityInformation;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096B¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPassesUseCaseImpl;", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPassesUseCase;", "eligibilityInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository;", "digitalPassInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository;Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPasses;", "swid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEligibilityAndPassesWhenGuestHasPasses", "isEligibleToCreateDigitalPasses", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpCheckEligibilityAndPassesUseCaseImpl implements MmdpCheckEligibilityAndPassesUseCase {

    @NotNull
    private final MmdpGuestPassesDetailRepository digitalPassInformationRepository;

    @NotNull
    private final MmdpEligibilityInformationRepository eligibilityInformationRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCaseImpl$getEligibilityAndPassesWhenGuestHasPasses$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCaseImpl", f = "MmdpCheckEligibilityAndPassesUseCase.kt", i = {0, 0}, l = {63}, m = "getEligibilityAndPassesWhenGuestHasPasses", n = {"swid", "isEligibleToCreateDigitalPasses"}, s = {"L$0", "Z$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpCheckEligibilityAndPassesUseCaseImpl.this.getEligibilityAndPassesWhenGuestHasPasses(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCaseImpl$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPasses;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCaseImpl$invoke$2", f = "MmdpCheckEligibilityAndPassesUseCase.kt", i = {MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {37, 40}, m = "invokeSuspend", n = {"eligibilityResult"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends MmdpCheckEligibilityAndPasses>>, Object> {
        final /* synthetic */ String $swid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpCheckEligibilityAndPassesUseCaseImpl.this.new AnonymousClass2(this.$swid, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
        
            if (r6 == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (Result) obj;
                }
                ResultKt.throwOnFailure(obj);
                MmdpEligibilityInformationRepository mmdpEligibilityInformationRepository = MmdpCheckEligibilityAndPassesUseCaseImpl.this.eligibilityInformationRepository;
                String str = this.$swid;
                MmdpEligibilityInformationRepository.CacheBehavior.ForceCacheRefresh forceCacheRefresh = MmdpEligibilityInformationRepository.CacheBehavior.ForceCacheRefresh.INSTANCE;
                this.label = 1;
                obj = mmdpEligibilityInformationRepository.getGuestEligibilityInformation(str, forceCacheRefresh, this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
                Result.Success success = (Result) obj;
                if (!(success instanceof Result.Success)) {
                    if (success instanceof Result.Failure) {
                        return success;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (!((MmdpGuestEligibilityInformation) success.getData()).getHasDigitalPasses()) {
                    return new Result.Success(new MmdpCheckEligibilityAndPasses(((MmdpGuestEligibilityInformation) success.getData()).isEligibleToCreatePasses(), new MmdpGuestPassesDetail(CollectionsKt.emptyList(), CollectionsKt.emptyList())));
                }
                MmdpCheckEligibilityAndPassesUseCaseImpl mmdpCheckEligibilityAndPassesUseCaseImpl = MmdpCheckEligibilityAndPassesUseCaseImpl.this;
                String str2 = this.$swid;
                boolean zIsEligibleToCreatePasses = ((MmdpGuestEligibilityInformation) success.getData()).isEligibleToCreatePasses();
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.label = 2;
                obj = mmdpCheckEligibilityAndPassesUseCaseImpl.getEligibilityAndPassesWhenGuestHasPasses(str2, zIsEligibleToCreatePasses, this);
            } catch (Exception e) {
                return new Result.Failure(e);
            } catch (j0 e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<MmdpCheckEligibilityAndPasses>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpCheckEligibilityAndPassesUseCaseImpl(@NotNull MmdpEligibilityInformationRepository mmdpEligibilityInformationRepository, @NotNull MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository) {
        Intrinsics.checkNotNullParameter(mmdpEligibilityInformationRepository, "eligibilityInformationRepository");
        Intrinsics.checkNotNullParameter(mmdpGuestPassesDetailRepository, "digitalPassInformationRepository");
        this.eligibilityInformationRepository = mmdpEligibilityInformationRepository;
        this.digitalPassInformationRepository = mmdpGuestPassesDetailRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getEligibilityAndPassesWhenGuestHasPasses(String str, boolean z, Continuation<? super Result<MmdpCheckEligibilityAndPasses>> continuation) throws NoWhenBranchMatchedException {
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
        Object guestPassesDetail = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z2 = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(guestPassesDetail);
            MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository = this.digitalPassInformationRepository;
            List<String> listListOf = CollectionsKt.listOf(str);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            guestPassesDetail = mmdpGuestPassesDetailRepository.getGuestPassesDetail(listListOf, anonymousClass1);
            if (guestPassesDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = anonymousClass1.Z$0;
            ResultKt.throwOnFailure(guestPassesDetail);
        }
        Result.Success success = (Result) guestPassesDetail;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return success;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!z && !PassesCollectionsExtensionsKt.anyActivePass(((MmdpGuestPassesDetail) success.getData()).getGuestPasses())) {
            z2 = false;
        }
        return new Result.Success(new MmdpCheckEligibilityAndPasses(z2, (MmdpGuestPassesDetail) success.getData()));
    }

    @Override // com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCase
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<MmdpCheckEligibilityAndPasses>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }
}
