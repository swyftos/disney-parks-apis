package com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time;

import com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesWithGuestStatus;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.model.OrionYourGuestsModel;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.model.OrionGuestsAndTimesModel;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JD\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/OrionGetGuestsEligibilityAndTimesUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/OrionGetGuestsEligibilityAndTimesUseCase;", "productAvailabilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepository;", "guestsRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;)V", "getGuestEligibilityAndAvailableTimes", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/model/OrionGuestsAndTimesModel;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "", EADetailsManagerImpl.GUEST_IDS, "", "parkId", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGetGuestsEligibilityAndTimesUseCaseImpl implements OrionGetGuestsEligibilityAndTimesUseCase {

    @NotNull
    private final OrionEligibilityRepository guestsRepository;

    @NotNull
    private final OrionAvailabilityRepository productAvailabilityRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCaseImpl", f = "OrionGetGuestsEligibilityAndTimesUseCase.kt", i = {0, 0, 0, 0}, l = {36}, m = "getGuestEligibilityAndAvailableTimes", n = {"productType", "productId", EADetailsManagerImpl.GUEST_IDS, "parkId"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGetGuestsEligibilityAndTimesUseCaseImpl.this.getGuestEligibilityAndAvailableTimes(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/model/OrionGuestsAndTimesModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2", f = "OrionGetGuestsEligibilityAndTimesUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {44, 45}, m = "invokeSuspend", n = {"$this$withContext", "productAvailabilityJob", "guestsEligibilityJob", "$this$withContext", "productAvailabilityJob", "guestsEligibilityJob", "productResult"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGetGuestsEligibilityAndTimesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGetGuestsEligibilityAndTimesUseCase.kt\ncom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,62:1\n105#2,6:63\n*S KotlinDebug\n*F\n+ 1 OrionGetGuestsEligibilityAndTimesUseCase.kt\ncom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2\n*L\n47#1:63,6\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGuestsAndTimesModel>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ String $productId;
        final /* synthetic */ OrionProductType $productType;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OrionProductType orionProductType, String str, List<String> list, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$productType = orionProductType;
            this.$productId = str;
            this.$guestIds = list;
            this.$parkId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OrionGetGuestsEligibilityAndTimesUseCaseImpl.this.new AnonymousClass2(this.$productType, this.$productId, this.$guestIds, this.$parkId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:19:0x00af  */
        /* JADX WARN: Code duplicated, block: B:21:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:23:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:25:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:31:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:33:0x0104  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            w0 w0VarB;
            w0 w0VarB2;
            Object objAwait;
            Object objAwait2;
            Result result;
            Result.Failure failure;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w0VarB = i.b(p0Var, g1.b(), (r0) null, new OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$productAvailabilityJob$1(OrionGetGuestsEligibilityAndTimesUseCaseImpl.this, this.$productType, this.$productId, this.$guestIds, this.$parkId, null), 2, (Object) null);
                w0VarB2 = i.b(p0Var, g1.b(), (r0) null, new OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$guestsEligibilityJob$1(OrionGetGuestsEligibilityAndTimesUseCaseImpl.this, this.$productType, null), 2, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
                this.L$2 = w0VarB2;
                this.label = 1;
                objAwait = w0VarB.await(this);
                if (objAwait != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                w0VarB2 = (w0) this.L$2;
                w0 w0Var = (w0) this.L$1;
                ResultKt.throwOnFailure(obj);
                w0VarB = w0Var;
                objAwait = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result = (Result) this.L$3;
                ResultKt.throwOnFailure(obj);
                objAwait2 = obj;
            }
            failure = (Result) objAwait2;
            if (result instanceof Result.Failure) {
                return new Result.Failure(((Result.Failure) result).getException());
            }
            if (result instanceof Result.Success) {
                throw new NoWhenBranchMatchedException();
            }
            if (failure instanceof Result.Failure) {
                return new Result.Failure(failure.getException());
            }
            if (failure instanceof Result.Success) {
                throw new NoWhenBranchMatchedException();
            }
            Object data = ((Result.Success) result).getData();
            OrionYourGuestsModel orionYourGuestsModel = (OrionYourGuestsModel) ((Result.Success) failure).getData();
            OrionAvailableTimesWithGuestStatus orionAvailableTimesWithGuestStatus = (OrionAvailableTimesWithGuestStatus) data;
            return new Result.Success(new OrionGuestsAndTimesModel(orionYourGuestsModel.getEligibleGuests(), orionYourGuestsModel.getIneligibleGuests(), orionAvailableTimesWithGuestStatus.getAvailableHours(), orionAvailableTimesWithGuestStatus.getStatus()));
            Result result2 = (Result) objAwait;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB2);
            this.L$3 = result2;
            this.label = 2;
            objAwait2 = w0VarB2.await(this);
            if (objAwait2 != coroutine_suspended) {
                result = result2;
                failure = (Result) objAwait2;
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                if (result instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                if (failure instanceof Result.Failure) {
                    return new Result.Failure(failure.getException());
                }
                if (failure instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                Object data2 = ((Result.Success) result).getData();
                OrionYourGuestsModel orionYourGuestsModel2 = (OrionYourGuestsModel) ((Result.Success) failure).getData();
                OrionAvailableTimesWithGuestStatus orionAvailableTimesWithGuestStatus2 = (OrionAvailableTimesWithGuestStatus) data2;
                return new Result.Success(new OrionGuestsAndTimesModel(orionYourGuestsModel2.getEligibleGuests(), orionYourGuestsModel2.getIneligibleGuests(), orionAvailableTimesWithGuestStatus2.getAvailableHours(), orionAvailableTimesWithGuestStatus2.getStatus()));
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGuestsAndTimesModel>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGetGuestsEligibilityAndTimesUseCaseImpl(@NotNull OrionAvailabilityRepository orionAvailabilityRepository, @NotNull OrionEligibilityRepository orionEligibilityRepository) {
        Intrinsics.checkNotNullParameter(orionAvailabilityRepository, "productAvailabilityRepository");
        Intrinsics.checkNotNullParameter(orionEligibilityRepository, "guestsRepository");
        this.productAvailabilityRepository = orionAvailabilityRepository;
        this.guestsRepository = orionEligibilityRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCase
    @Nullable
    public Object getGuestEligibilityAndAvailableTimes(@NotNull OrionProductType orionProductType, @NotNull String str, @NotNull List<String> list, @NotNull String str2, @NotNull Continuation<? super Result<OrionGuestsAndTimesModel>> continuation) {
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(orionProductType, str, list, str2, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(orionProductType);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, anonymousClass2, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return (Result) objG;
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
