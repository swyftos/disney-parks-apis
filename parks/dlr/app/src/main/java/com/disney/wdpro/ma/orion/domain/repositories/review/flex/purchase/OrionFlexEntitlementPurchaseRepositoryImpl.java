package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasketMapper;
import com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.model.OrionFlexProductDetails;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.CreateGeniePlusOrderPayload;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GetProductDetailsPayload;
import com.disney.wdpro.ma.orion.services.ea.models.CreateGeniePlusOrderRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.response.Basket;
import com.disney.wdpro.ma.orion.services.ea.models.response.BasketResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u000fj\b\u0012\u0004\u0012\u00020\u0016`\u00112\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepository;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authManager", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexProductDetailsMapper;", "productDetailsMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasketMapper;", "basketMapper", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexProductDetailsMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasketMapper;)V", "", "", EADetailsManagerImpl.GUEST_IDS, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/model/OrionFlexProductDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getProductDetails", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "createOrder", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexProductDetailsMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasketMapper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexEntitlementPurchaseRepositoryImpl implements OrionFlexEntitlementPurchaseRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final f authManager;

    @NotNull
    private final OrionBasketMapper basketMapper;

    @NotNull
    private final OrionFlexProductDetailsMapper productDetailsMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepositoryImpl$createOrder$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepositoryImpl$createOrder$2", f = "OrionFlexEntitlementPurchaseRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexEntitlementPurchaseRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexEntitlementPurchaseRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepositoryImpl$createOrder$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,77:1\n92#2,3:78\n*S KotlinDebug\n*F\n+ 1 OrionFlexEntitlementPurchaseRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepositoryImpl$createOrder$2\n*L\n72#1:78,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionBasket>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexEntitlementPurchaseRepositoryImpl.this.new AnonymousClass2(this.$guestIds, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String userSwid = OrionFlexEntitlementPurchaseRepositoryImpl.this.authManager.getUserSwid();
            if (userSwid == null) {
                throw new IllegalStateException("User is not logged-in");
            }
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionFlexEntitlementPurchaseRepositoryImpl.this.apiClient.genieResource().createGeniePlusOrder(new CreateGeniePlusOrderPayload(new CreateGeniePlusOrderRequestBody(userSwid, this.$guestIds, (LocalDate) null))));
                OrionFlexEntitlementPurchaseRepositoryImpl orionFlexEntitlementPurchaseRepositoryImpl = OrionFlexEntitlementPurchaseRepositoryImpl.this;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionFlexEntitlementPurchaseRepositoryImpl.basketMapper.invoke(new BasketResponse((Basket) null, ((OrderResponse) result.getData()).getCommerceInput())));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionBasket>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepositoryImpl$getProductDetails$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/model/OrionFlexProductDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepositoryImpl$getProductDetails$2", f = "OrionFlexEntitlementPurchaseRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexEntitlementPurchaseRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexEntitlementPurchaseRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepositoryImpl$getProductDetails$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,77:1\n92#2,3:78\n*S KotlinDebug\n*F\n+ 1 OrionFlexEntitlementPurchaseRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepositoryImpl$getProductDetails$2\n*L\n55#1:78,3\n*E\n"})
    static final class C00942 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionFlexProductDetails>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00942(List<String> list, Continuation<? super C00942> continuation) {
            super(2, continuation);
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexEntitlementPurchaseRepositoryImpl.this.new C00942(this.$guestIds, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionFlexEntitlementPurchaseRepositoryImpl.this.apiClient.genieResource().getProductDetails(new GetProductDetailsPayload(new GetProductDetailsPayload.QueryParameters(this.$guestIds, (LocalDate) null))));
                OrionFlexEntitlementPurchaseRepositoryImpl orionFlexEntitlementPurchaseRepositoryImpl = OrionFlexEntitlementPurchaseRepositoryImpl.this;
                List<String> list = this.$guestIds;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionFlexEntitlementPurchaseRepositoryImpl.productDetailsMapper.invoke((ProductResponse) result.getData(), CollectionsKt.toSet(list)));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionFlexProductDetails>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionFlexEntitlementPurchaseRepositoryImpl(@NotNull f fVar, @NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull OrionFlexProductDetailsMapper orionFlexProductDetailsMapper, @NotNull OrionBasketMapper orionBasketMapper) {
        Intrinsics.checkNotNullParameter(fVar, "authManager");
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(orionFlexProductDetailsMapper, "productDetailsMapper");
        Intrinsics.checkNotNullParameter(orionBasketMapper, "basketMapper");
        this.authManager = fVar;
        this.apiClient = orionVASEaApiClient;
        this.productDetailsMapper = orionFlexProductDetailsMapper;
        this.basketMapper = orionBasketMapper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepository
    @Nullable
    public Object createOrder(@NotNull OrionProductType orionProductType, @NotNull List<String> list, @NotNull Continuation<? super Result<OrionBasket>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(list, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepository
    @Nullable
    public Object getProductDetails(@NotNull List<String> list, @NotNull Continuation<? super Result<OrionFlexProductDetails>> continuation) {
        return i.g(g1.b(), new C00942(list, null), continuation);
    }
}
