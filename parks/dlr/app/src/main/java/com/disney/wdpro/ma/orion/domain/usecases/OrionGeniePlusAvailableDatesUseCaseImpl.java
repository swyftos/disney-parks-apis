package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailableDates;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096B¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailableDatesUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailableDatesUseCase;", "repository", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepository;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepository;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "dateToSelect", "Ljava/time/LocalDate;", EADetailsManagerImpl.ORDER_ID, "", "(Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusAvailableDatesUseCaseImpl implements OrionGeniePlusAvailableDatesUseCase {

    @NotNull
    private final OrionGeniePlusAvailabilityRepository repository;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCaseImpl$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCaseImpl", f = "OrionGeniePlusAvailableDatesUseCase.kt", i = {0, 0}, l = {23}, m = "invoke", n = {"dateToSelect", EADetailsManagerImpl.ORDER_ID}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGeniePlusAvailableDatesUseCaseImpl.this.invoke(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCaseImpl$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCaseImpl$invoke$2", f = "OrionGeniePlusAvailableDatesUseCase.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusAvailableDates>>, Object> {
        final /* synthetic */ LocalDate $dateToSelect;
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LocalDate localDate, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$dateToSelect = localDate;
            this.$orderId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusAvailableDatesUseCaseImpl.this.new AnonymousClass2(this.$dateToSelect, this.$orderId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            OrionGeniePlusAvailabilityRepository orionGeniePlusAvailabilityRepository = OrionGeniePlusAvailableDatesUseCaseImpl.this.repository;
            LocalDate localDate = this.$dateToSelect;
            String str = this.$orderId;
            this.label = 1;
            Object geniePlusAvailableDates = orionGeniePlusAvailabilityRepository.getGeniePlusAvailableDates(localDate, str, this);
            return geniePlusAvailableDates == coroutine_suspended ? coroutine_suspended : geniePlusAvailableDates;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGeniePlusAvailableDates>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGeniePlusAvailableDatesUseCaseImpl(@NotNull OrionGeniePlusAvailabilityRepository orionGeniePlusAvailabilityRepository) {
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailabilityRepository, "repository");
        this.repository = orionGeniePlusAvailabilityRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCase
    @Nullable
    public Object invoke(@Nullable LocalDate localDate, @Nullable String str, @NotNull Continuation<? super Result<OrionGeniePlusAvailableDates>> continuation) {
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
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(localDate, str, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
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
