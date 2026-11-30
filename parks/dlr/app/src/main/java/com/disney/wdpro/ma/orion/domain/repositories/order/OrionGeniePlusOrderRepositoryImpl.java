package com.disney.wdpro.ma.orion.domain.repositories.order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.order.mapper.OrionGeniePlusOrderDetailsMapper;
import com.disney.wdpro.ma.orion.domain.repositories.order.mapper.OrionGeniePlusV2CheckoutResponseMapper;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.ordersv2.CreateCheckoutV2Payload;
import com.disney.wdpro.ma.orion.services.ea.client.ordersv2.DeleteOrderItemV2Payload;
import com.disney.wdpro.ma.orion.services.ea.client.ordersv2.DeleteOrderV2Payload;
import com.disney.wdpro.ma.orion.services.ea.client.ordersv2.GetOrderV2Payload;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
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

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u000ej\b\u0012\u0004\u0012\u00020\u0016`\u00102\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0012J(\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u000ej\b\u0012\u0004\u0012\u00020\u0018`\u00102\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0019\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusV2CheckoutResponseMapper;", "checkoutMapper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusV2CheckoutResponseMapper;)V", "", EADetailsManagerImpl.ORDER_ID, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "genieGetOrderDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", EADetailsManagerImpl.ORDER_ITEM_ID, "genieDeleteOrderItem", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "genieDeleteOrder", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "genieCheckout", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusV2CheckoutResponseMapper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusOrderRepositoryImpl implements OrionGeniePlusOrderRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final OrionGeniePlusV2CheckoutResponseMapper checkoutMapper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionGeniePlusOrderDetailsMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieCheckout$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieCheckout$2", f = "OrionGeniePlusOrderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusOrderRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusOrderRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl$genieCheckout$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,167:1\n92#2,3:168\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusOrderRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl$genieCheckout$2\n*L\n146#1:168,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionOrderInformation>>, Object> {
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$orderId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusOrderRepositoryImpl.this.new AnonymousClass2(this.$orderId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionGeniePlusOrderRepositoryImpl.this.apiClient.ordersV2Resource().createCheckoutV2(new CreateCheckoutV2Payload(new CreateCheckoutV2Payload.PathParameters(this.$orderId))));
                OrionGeniePlusV2CheckoutResponseMapper orionGeniePlusV2CheckoutResponseMapper = OrionGeniePlusOrderRepositoryImpl.this.checkoutMapper;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionGeniePlusV2CheckoutResponseMapper.invoke((OrderCheckoutResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                OrionGeniePlusOrderRepositoryImpl.this.crashHelper.recordHandledException(e);
                return e.getStatusCode() == 404 ? new Result.Failure(new OrderExpiredException(e.getStatusCode(), null, 2, null)) : new Result.Failure(e);
            } catch (IllegalArgumentException unused) {
                return new Result.Failure(new IllegalArgumentException("Missing fields were found when mapping the response"));
            } catch (Exception e2) {
                OrionGeniePlusOrderRepositoryImpl.this.crashHelper.recordHandledException(e2);
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionOrderInformation>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieDeleteOrder$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieDeleteOrder$2", f = "OrionGeniePlusOrderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00852 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00852(String str, Continuation<? super C00852> continuation) {
            super(2, continuation);
            this.$orderId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusOrderRepositoryImpl.this.new C00852(this.$orderId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionGeniePlusOrderRepositoryImpl.this.apiClient.ordersV2Resource().deleteOrderV2(new DeleteOrderV2Payload(new DeleteOrderV2Payload.PathParameters(this.$orderId))));
            } catch (Exception e) {
                OrionGeniePlusOrderRepositoryImpl.this.crashHelper.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieDeleteOrderItem$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieDeleteOrderItem$2", f = "OrionGeniePlusOrderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusOrderRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusOrderRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl$genieDeleteOrderItem$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,167:1\n92#2,3:168\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusOrderRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl$genieDeleteOrderItem$2\n*L\n93#1:168,3\n*E\n"})
    static final class C00862 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusOrderDetails>>, Object> {
        final /* synthetic */ String $orderId;
        final /* synthetic */ String $orderItemId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00862(String str, String str2, Continuation<? super C00862> continuation) {
            super(2, continuation);
            this.$orderId = str;
            this.$orderItemId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusOrderRepositoryImpl.this.new C00862(this.$orderId, this.$orderItemId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionGeniePlusOrderRepositoryImpl.this.apiClient.ordersV2Resource().deleteOrderItemV2(new DeleteOrderItemV2Payload(new DeleteOrderItemV2Payload.PathParameters(this.$orderId, this.$orderItemId))));
                OrionGeniePlusOrderDetailsMapper orionGeniePlusOrderDetailsMapper = OrionGeniePlusOrderRepositoryImpl.this.mapper;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionGeniePlusOrderDetailsMapper.invoke((OrderWithItemsResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                OrionGeniePlusOrderRepositoryImpl.this.crashHelper.recordHandledException(e);
                int statusCode = e.getStatusCode();
                if (statusCode == 404) {
                    return new Result.Failure(new OrderExpiredException(e.getStatusCode(), null, 2, null));
                }
                if (statusCode != 410) {
                    return statusCode != 500 ? new Result.Failure(e) : new Result.Failure(new OrderRepositoryInternalServerException(null, 1, null));
                }
                return new Result.Failure(new LastOrderItemDeletedException(null, 1, null));
            } catch (Exception e2) {
                OrionGeniePlusOrderRepositoryImpl.this.crashHelper.recordHandledException(e2);
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGeniePlusOrderDetails>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieGetOrderDetails$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl$genieGetOrderDetails$2", f = "OrionGeniePlusOrderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusOrderRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusOrderRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl$genieGetOrderDetails$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,167:1\n92#2,3:168\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusOrderRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl$genieGetOrderDetails$2\n*L\n64#1:168,3\n*E\n"})
    static final class C00872 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusOrderDetails>>, Object> {
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00872(String str, Continuation<? super C00872> continuation) {
            super(2, continuation);
            this.$orderId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusOrderRepositoryImpl.this.new C00872(this.$orderId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionGeniePlusOrderRepositoryImpl.this.apiClient.ordersV2Resource().getOrderV2(new GetOrderV2Payload(new GetOrderV2Payload.PathParameters(this.$orderId))));
                OrionGeniePlusOrderDetailsMapper orionGeniePlusOrderDetailsMapper = OrionGeniePlusOrderRepositoryImpl.this.mapper;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionGeniePlusOrderDetailsMapper.invoke((OrderWithItemsResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                OrionGeniePlusOrderRepositoryImpl.this.crashHelper.recordHandledException(e);
                return new Result.Failure(e);
            } catch (j0 e2) {
                OrionGeniePlusOrderRepositoryImpl.this.crashHelper.recordHandledException(e2);
                return e2.getStatusCode() == 404 ? new Result.Failure(new OrderExpiredException(e2.getStatusCode(), null, 2, null)) : new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGeniePlusOrderDetails>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OrionGeniePlusOrderRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull o oVar, @NotNull OrionGeniePlusOrderDetailsMapper orionGeniePlusOrderDetailsMapper, @NotNull OrionGeniePlusV2CheckoutResponseMapper orionGeniePlusV2CheckoutResponseMapper) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionGeniePlusOrderDetailsMapper, "mapper");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2CheckoutResponseMapper, "checkoutMapper");
        this.apiClient = orionVASEaApiClient;
        this.crashHelper = oVar;
        this.mapper = orionGeniePlusOrderDetailsMapper;
        this.checkoutMapper = orionGeniePlusV2CheckoutResponseMapper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository
    @Nullable
    public Object genieCheckout(@NotNull String str, @NotNull Continuation<? super Result<OrionOrderInformation>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository
    @Nullable
    public Object genieDeleteOrder(@NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return i.g(g1.b(), new C00852(str, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository
    @Nullable
    public Object genieDeleteOrderItem(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<OrionGeniePlusOrderDetails>> continuation) {
        return i.g(g1.b(), new C00862(str, str2, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository
    @Nullable
    public Object genieGetOrderDetails(@NotNull String str, @NotNull Continuation<? super Result<OrionGeniePlusOrderDetails>> continuation) {
        return i.g(g1.b(), new C00872(str, null), continuation);
    }
}
