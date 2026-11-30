package com.disney.wdpro.ma.orion.domain.repositories.pam.payment;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.offer.BasketNotFoundException;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.services.ea.client.genie.CreateGeniePlusOrderPayload;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.CreateIndividualOrderPayload;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import com.disney.wdpro.ma.orion.services.ea.models.CreateGeniePlusOrderRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.CreateIndividualOrderRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ4\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0096@¢\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0015J0\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u000bj\b\u0012\u0004\u0012\u00020\u0018`\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/OrionOrderInformationRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/OrionOrderInformationRepository;", "mapOrderInformationFromOrderResponse", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/OrionOrderInformationFromOrderResponseMapper;", "individualsResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "genieResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/OrionOrderInformationFromOrderResponseMapper;Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;)V", "createGeniePlusOrder", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "userId", "", EADetailsManagerImpl.GUEST_IDS, "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createIndividualOrder", "offerId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processOrderResponse", "orderResponseResult", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOrderInformationRepositoryImpl implements OrionOrderInformationRepository {

    @NotNull
    private final GenieResource genieResource;

    @NotNull
    private final IndividualsResource individualsResource;

    @NotNull
    private final OrionOrderInformationFromOrderResponseMapper mapOrderInformationFromOrderResponse;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl$createGeniePlusOrder$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl", f = "OrionOrderInformationRepository.kt", i = {0, 0}, l = {35}, m = "createGeniePlusOrder", n = {"userId", EADetailsManagerImpl.GUEST_IDS}, s = {"L$0", "L$1"}, v = 1)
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
            return OrionOrderInformationRepositoryImpl.this.createGeniePlusOrder(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl$createGeniePlusOrder$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl$createGeniePlusOrder$2", f = "OrionOrderInformationRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionOrderInformation>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOrderInformationRepositoryImpl.this.new AnonymousClass2(this.$userId, this.$guestIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionOrderInformationRepositoryImpl.this.processOrderResponse(com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionOrderInformationRepositoryImpl.this.genieResource.createGeniePlusOrder(new CreateGeniePlusOrderPayload(new CreateGeniePlusOrderRequestBody(this.$userId, this.$guestIds, (LocalDate) null)))));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionOrderInformation>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl$createIndividualOrder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl", f = "OrionOrderInformationRepository.kt", i = {0}, l = {60}, m = "createIndividualOrder", n = {"offerId"}, s = {"L$0"}, v = 1)
    static final class C00881 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00881(Continuation<? super C00881> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionOrderInformationRepositoryImpl.this.createIndividualOrder(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl$createIndividualOrder$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepositoryImpl$createIndividualOrder$2", f = "OrionOrderInformationRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00892 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionOrderInformation>>, Object> {
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00892(String str, Continuation<? super C00892> continuation) {
            super(2, continuation);
            this.$offerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOrderInformationRepositoryImpl.this.new C00892(this.$offerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionOrderInformationRepositoryImpl.this.processOrderResponse(com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionOrderInformationRepositoryImpl.this.individualsResource.createIndividualOrder(new CreateIndividualOrderPayload(new CreateIndividualOrderRequestBody(this.$offerId)))));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionOrderInformation>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionOrderInformationRepositoryImpl(@NotNull OrionOrderInformationFromOrderResponseMapper orionOrderInformationFromOrderResponseMapper, @NotNull IndividualsResource individualsResource, @NotNull GenieResource genieResource) {
        Intrinsics.checkNotNullParameter(orionOrderInformationFromOrderResponseMapper, "mapOrderInformationFromOrderResponse");
        Intrinsics.checkNotNullParameter(individualsResource, "individualsResource");
        Intrinsics.checkNotNullParameter(genieResource, "genieResource");
        this.mapOrderInformationFromOrderResponse = orionOrderInformationFromOrderResponseMapper;
        this.individualsResource = individualsResource;
        this.genieResource = genieResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Result<OrionOrderInformation> processOrderResponse(Result<OrderResponse> orderResponseResult) throws NoWhenBranchMatchedException {
        if (orderResponseResult instanceof Result.Success) {
            try {
                return new Result.Success(this.mapOrderInformationFromOrderResponse.invoke((OrderResponse) ((Result.Success) orderResponseResult).getData()));
            } catch (IllegalArgumentException unused) {
                return new Result.Failure(new IllegalArgumentException("Missing fields were found when mapping the response"));
            }
        }
        if (orderResponseResult instanceof Result.Failure) {
            return orderResponseResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepository
    @Nullable
    public Object createGeniePlusOrder(@NotNull String str, @NotNull List<String> list, @NotNull Continuation<? super Result<OrionOrderInformation>> continuation) {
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
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, list, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list);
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
        } catch (j0 e2) {
            return e2.getStatusCode() == 410 ? new Result.Failure(new BasketNotFoundException("Not Found")) : new Result.Failure(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.pam.payment.OrionOrderInformationRepository
    @Nullable
    public Object createIndividualOrder(@NotNull String str, @NotNull Continuation<? super Result<OrionOrderInformation>> continuation) {
        C00881 c00881;
        if (continuation instanceof C00881) {
            c00881 = (C00881) continuation;
            int i = c00881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00881.label = i - Integer.MIN_VALUE;
            } else {
                c00881 = new C00881(continuation);
            }
        } else {
            c00881 = new C00881(continuation);
        }
        Object objG = c00881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00881.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                C00892 c00892 = new C00892(str, null);
                c00881.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c00881.label = 1;
                objG = i.g(l0VarB, c00892, c00881);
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
        } catch (j0 e) {
            return e.getStatusCode() == 410 ? new Result.Failure(new BasketNotFoundException("Not Found")) : new Result.Failure(e);
        } catch (Exception e2) {
            return new Result.Failure(e2);
        }
    }
}
