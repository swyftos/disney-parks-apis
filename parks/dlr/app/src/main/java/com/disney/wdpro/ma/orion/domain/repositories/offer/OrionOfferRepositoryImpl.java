package com.disney.wdpro.ma.orion.domain.repositories.offer;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.flex.DeleteFlexOfferPayload;
import com.disney.wdpro.ma.orion.services.ea.client.flexv2.CreateFlexOfferPayload;
import com.disney.wdpro.ma.orion.services.ea.client.general.CreateBasketPayload;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.DeleteIndividualOfferPayload;
import com.disney.wdpro.ma.orion.services.ea.client.individualsv2.CreateIndividualOfferPayload;
import com.disney.wdpro.ma.orion.services.ea.client.individualsv2.IndividualsV2Resource;
import com.disney.wdpro.ma.orion.services.ea.models.CreateBasketRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexOfferRequestBodyV2;
import com.disney.wdpro.ma.orion.services.ea.models.CreateIndividualOfferRequestBodyV2;
import com.disney.wdpro.ma.orion.services.ea.models.IneligibleGuest;
import com.disney.wdpro.ma.orion.services.ea.models.response.BasketResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.IndividualOfferResponseV2;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJt\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0096@¢\u0006\u0002\u0010\u001dJ.\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u000bj\b\u0012\u0004\u0012\u00020\u001f`\r2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010!J&\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020#0\u000bj\b\u0012\u0004\u0012\u00020#`\r2\u0006\u0010$\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;", "apiClient", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "offerMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferMapper;", "basketMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasketMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasketMapper;)V", "createOffer", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "activeGuestId", "", EADetailsManagerImpl.GUEST_IDS, "", "ineligibleGuestIds", "Lcom/disney/wdpro/ma/orion/services/ea/models/IneligibleGuest;", "parkId", "experienceId", "availabilityTime", "Ljava/time/LocalTime;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "shouldIncludeGuests", "", "productId", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteOffer", "", "offerSetId", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBasket", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "offerId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOfferRepositoryImpl implements OrionOfferRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final OrionBasketMapper basketMapper;

    @NotNull
    private final OrionOfferMapper offerMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$createBasket$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$createBasket$2", f = "OrionOfferRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionOfferRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOfferRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepositoryImpl$createBasket$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,278:1\n92#2,3:279\n*S KotlinDebug\n*F\n+ 1 OrionOfferRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepositoryImpl$createBasket$2\n*L\n265#1:279,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionBasket>>, Object> {
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$offerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionOfferRepositoryImpl.this.new AnonymousClass2(this.$offerId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionOfferRepositoryImpl.this.apiClient.generalResource().createBasket(new CreateBasketPayload(new CreateBasketRequestBody(this.$offerId))));
                OrionOfferRepositoryImpl orionOfferRepositoryImpl = OrionOfferRepositoryImpl.this;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionOfferRepositoryImpl.basketMapper.invoke((BasketResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                return e.getStatusCode() == 410 ? new Result.Failure(new BasketNotFoundException("Not Found")) : new Result.Failure(e);
            } catch (Exception e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionBasket>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$createOffer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$createOffer$2", f = "OrionOfferRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {199, 214}, m = "invokeSuspend", n = {"$this$map$iv", "it", "$i$f$map", "$i$a$-map-OrionOfferRepositoryImpl$createOffer$2$1", "$this$map$iv", "it", "$i$f$map", "$i$a$-map-OrionOfferRepositoryImpl$createOffer$2$2"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionOfferRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOfferRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepositoryImpl$createOffer$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,278:1\n92#2,3:279\n92#2,3:282\n*S KotlinDebug\n*F\n+ 1 OrionOfferRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepositoryImpl$createOffer$2\n*L\n199#1:279,3\n214#1:282,3\n*E\n"})
    static final class C00832 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionOffer>>, Object> {
        final /* synthetic */ String $activeGuestId;
        final /* synthetic */ LocalTime $availabilityTime;
        final /* synthetic */ String $experienceId;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ List<IneligibleGuest> $ineligibleGuestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ String $productId;
        final /* synthetic */ OrionProductType $productType;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ OrionOfferRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$createOffer$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OrionProductType.values().length];
                try {
                    iArr[OrionProductType.INDIVIDUAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OrionProductType.FLEX.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00832(OrionProductType orionProductType, OrionOfferRepositoryImpl orionOfferRepositoryImpl, String str, String str2, String str3, List<String> list, LocalTime localTime, List<IneligibleGuest> list2, String str4, Continuation<? super C00832> continuation) {
            super(2, continuation);
            this.$productType = orionProductType;
            this.this$0 = orionOfferRepositoryImpl;
            this.$productId = str;
            this.$parkId = str2;
            this.$activeGuestId = str3;
            this.$guestIds = list;
            this.$availabilityTime = localTime;
            this.$ineligibleGuestIds = list2;
            this.$experienceId = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00832(this.$productType, this.this$0, this.$productId, this.$parkId, this.$activeGuestId, this.$guestIds, this.$availabilityTime, this.$ineligibleGuestIds, this.$experienceId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0116, code lost:
        
            if (r13 == r0) goto L39;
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
                        return new Result.Success((OrionOffer) obj);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return new Result.Success((OrionOffer) obj);
                }
                ResultKt.throwOnFailure(obj);
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.$productType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("Only INDIVIDUAL and FLEX are supported for create");
                    }
                    Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.this$0.apiClient.flexV2Resource().createFlexOffer(new CreateFlexOfferPayload(new CreateFlexOfferRequestBodyV2(this.$experienceId, this.$parkId, this.$activeGuestId, this.$guestIds, this.$availabilityTime, this.$ineligibleGuestIds, (LocalDate) null))));
                    OrionOfferRepositoryImpl orionOfferRepositoryImpl = this.this$0;
                    OrionProductType orionProductType = this.$productType;
                    if (!(result instanceof Result.Success)) {
                        if (result instanceof Result.Failure) {
                            return new Result.Failure(((Result.Failure) result).getException());
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    IndividualOfferResponseV2 individualOfferResponseV2 = (IndividualOfferResponseV2) result.getData();
                    OrionOfferMapper orionOfferMapper = orionOfferRepositoryImpl.offerMapper;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(individualOfferResponseV2);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 2;
                    obj = orionOfferMapper.invoke(individualOfferResponseV2, orionProductType, this);
                    if (obj == coroutine_suspended) {
                    }
                    return new Result.Success((OrionOffer) obj);
                }
                IndividualsV2Resource individualsV2Resource = this.this$0.apiClient.individualsV2Resource();
                String str = this.$productId;
                if (str == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Result.Success result2 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(individualsV2Resource.createIndividualOffer(new CreateIndividualOfferPayload(new CreateIndividualOfferRequestBodyV2(str, this.$parkId, this.$activeGuestId, this.$guestIds, this.$availabilityTime, this.$ineligibleGuestIds, (LocalDate) null))));
                OrionOfferRepositoryImpl orionOfferRepositoryImpl2 = this.this$0;
                OrionProductType orionProductType2 = this.$productType;
                if (!(result2 instanceof Result.Success)) {
                    if (result2 instanceof Result.Failure) {
                        return new Result.Failure(((Result.Failure) result2).getException());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                IndividualOfferResponseV2 individualOfferResponseV3 = (IndividualOfferResponseV2) result2.getData();
                OrionOfferMapper orionOfferMapper2 = orionOfferRepositoryImpl2.offerMapper;
                this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(individualOfferResponseV3);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                obj = orionOfferMapper2.invoke(individualOfferResponseV3, orionProductType2, this);
                return coroutine_suspended;
            } catch (Exception e) {
                return new Result.Failure(e);
            } catch (j0 e2) {
                return e2.getStatusCode() == 410 ? new Result.Failure(new OfferNotFoundException("Offer for this product not found")) : new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends OrionOffer>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$deleteOffer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$deleteOffer$2", f = "OrionOfferRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00842 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ String $offerSetId;
        final /* synthetic */ OrionProductType $productType;
        int label;
        final /* synthetic */ OrionOfferRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl$deleteOffer$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OrionProductType.values().length];
                try {
                    iArr[OrionProductType.INDIVIDUAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OrionProductType.FLEX.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00842(OrionProductType orionProductType, OrionOfferRepositoryImpl orionOfferRepositoryImpl, String str, Continuation<? super C00842> continuation) {
            super(2, continuation);
            this.$productType = orionProductType;
            this.this$0 = orionOfferRepositoryImpl;
            this.$offerSetId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00842(this.$productType, this.this$0, this.$offerSetId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                int i = WhenMappings.$EnumSwitchMapping$0[this.$productType.ordinal()];
                if (i == 1) {
                    return com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.this$0.apiClient.individualsResource().deleteIndividualOffer(new DeleteIndividualOfferPayload(new DeleteIndividualOfferPayload.PathParameters(this.$offerSetId))));
                }
                if (i == 2) {
                    return com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.this$0.apiClient.flexResource().deleteFlexOffer(new DeleteFlexOfferPayload(new DeleteFlexOfferPayload.PathParameters(this.$offerSetId))));
                }
                throw new IllegalStateException("Only INDIVIDUAL and FLEX are supported for delete");
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionOfferRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull OrionOfferMapper orionOfferMapper, @NotNull OrionBasketMapper orionBasketMapper) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(orionOfferMapper, "offerMapper");
        Intrinsics.checkNotNullParameter(orionBasketMapper, "basketMapper");
        this.apiClient = orionVASEaApiClient;
        this.offerMapper = orionOfferMapper;
        this.basketMapper = orionBasketMapper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository
    @Nullable
    public Object createBasket(@NotNull String str, @NotNull Continuation<? super Result<OrionBasket>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository
    @Nullable
    public Object createOffer(@NotNull String str, @NotNull List<String> list, @NotNull List<IneligibleGuest> list2, @NotNull String str2, @NotNull String str3, @NotNull LocalTime localTime, @NotNull OrionProductType orionProductType, boolean z, @Nullable String str4, @NotNull Continuation<? super Result<? extends OrionOffer>> continuation) {
        return i.g(g1.b(), new C00832(orionProductType, this, str4, str2, str, list, localTime, list2, str3, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository
    @Nullable
    public Object deleteOffer(@NotNull OrionProductType orionProductType, @NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return i.g(g1.b(), new C00842(orionProductType, this, str, null), continuation);
    }
}
