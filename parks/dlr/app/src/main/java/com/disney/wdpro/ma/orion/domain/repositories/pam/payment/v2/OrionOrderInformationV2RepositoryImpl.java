package com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.order.OrderExpiredException;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.geniev2.UpsertOrderPayload;
import com.disney.wdpro.ma.orion.services.ea.models.UpsertOrderRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse;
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
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ8\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010JJ\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderInformationV2RepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderInformationV2Repository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "clientVASEaApiClient", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemInformationFromOrderWithItemResponseMapper;", "mapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemInformationFromOrderWithItemResponseMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItemsResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orderResponseResult", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;", "processOrderResponse", "(Lcom/disney/wdpro/ma/support/core/result/Result;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", EADetailsManagerImpl.ORDER_ID, "generalProductId", "", EADetailsManagerImpl.GUEST_IDS, "Ljava/time/LocalDate;", "date", "createGeniePlusOrder", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemInformationFromOrderWithItemResponseMapper;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOrderInformationV2RepositoryImpl implements OrionOrderInformationV2Repository {

    @NotNull
    private final OrionVASEaApiClient clientVASEaApiClient;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionOrderWithItemInformationFromOrderWithItemResponseMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderInformationV2RepositoryImpl$createGeniePlusOrder$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderInformationV2RepositoryImpl$createGeniePlusOrder$2", f = "OrionOrderInformationV2Repository.kt", i = {0}, l = {53}, m = "invokeSuspend", n = {"response"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionOrderWithItemsInformation>>, Object> {
        final /* synthetic */ LocalDate $date;
        final /* synthetic */ String $generalProductId;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $orderId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, List<String> list, LocalDate localDate, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$orderId = str;
            this.$generalProductId = str2;
            this.$guestIds = list;
            this.$date = localDate;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOrderInformationV2RepositoryImpl.this.new AnonymousClass2(this.$orderId, this.$generalProductId, this.$guestIds, this.$date, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result.Failure failure;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Result result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionOrderInformationV2RepositoryImpl.this.clientVASEaApiClient.genieV2Resource().upsertOrder(new UpsertOrderPayload(new UpsertOrderRequestBody(this.$orderId, this.$generalProductId, this.$guestIds, this.$date))));
                    OrionOrderInformationV2RepositoryImpl orionOrderInformationV2RepositoryImpl = OrionOrderInformationV2RepositoryImpl.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.label = 1;
                    obj = orionOrderInformationV2RepositoryImpl.processOrderResponse(result, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Result) obj;
            } catch (Exception e) {
                if (e instanceof j0) {
                    j0 j0Var = e;
                    if (j0Var.getStatusCode() == 404) {
                        return new Result.Failure(new OrderExpiredException(j0Var.getStatusCode(), null, 2, null));
                    }
                    failure = new Result.Failure(e);
                } else {
                    failure = new Result.Failure(e);
                }
                return failure;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionOrderWithItemsInformation>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderInformationV2RepositoryImpl$processOrderResponse$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderInformationV2RepositoryImpl", f = "OrionOrderInformationV2Repository.kt", i = {0}, l = {72}, m = "processOrderResponse", n = {"orderResponseResult"}, s = {"L$0"}, v = 1)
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
            return OrionOrderInformationV2RepositoryImpl.this.processOrderResponse(null, this);
        }
    }

    @Inject
    public OrionOrderInformationV2RepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull OrionOrderWithItemInformationFromOrderWithItemResponseMapper orionOrderWithItemInformationFromOrderWithItemResponseMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "clientVASEaApiClient");
        Intrinsics.checkNotNullParameter(orionOrderWithItemInformationFromOrderWithItemResponseMapper, "mapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.clientVASEaApiClient = orionVASEaApiClient;
        this.mapper = orionOrderWithItemInformationFromOrderWithItemResponseMapper;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processOrderResponse(Result<OrderWithItemsResponse> result, Continuation<? super Result<OrionOrderWithItemsInformation>> continuation) throws NoWhenBranchMatchedException {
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
        Object map = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(map);
                if (!(result instanceof Result.Success)) {
                    if (result instanceof Result.Failure) {
                        return result;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                OrionOrderWithItemInformationFromOrderWithItemResponseMapper orionOrderWithItemInformationFromOrderWithItemResponseMapper = this.mapper;
                OrderWithItemsResponse orderWithItemsResponse = (OrderWithItemsResponse) ((Result.Success) result).getData();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(result);
                anonymousClass1.label = 1;
                map = orionOrderWithItemInformationFromOrderWithItemResponseMapper.map(orderWithItemsResponse, (Continuation<? super OrionOrderWithItemsInformation>) anonymousClass1);
                if (map == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(map);
            }
            return new Result.Success((OrionOrderWithItemsInformation) map);
        } catch (IllegalArgumentException unused) {
            return new Result.Failure(new IllegalArgumentException("Missing fields were found when mapping the response"));
        }
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderInformationV2Repository
    @Nullable
    public Object createGeniePlusOrder(@Nullable String str, @NotNull String str2, @NotNull List<String> list, @Nullable LocalDate localDate, @NotNull Continuation<? super Result<OrionOrderWithItemsInformation>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, str2, list, localDate, null), continuation);
    }
}
