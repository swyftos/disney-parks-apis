package com.disney.wdpro.ma.detail.domain.repositories.details;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCachePlanParams;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.itinerary.LineEntitlementToEntitlementDetailsMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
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
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementItineraryRepositoryImpl;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/itinerary/LineEntitlementToEntitlementDetailsMapper;", "responseMapper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/itinerary/LineEntitlementToEntitlementDetailsMapper;Lcom/disney/wdpro/commons/n;)V", "", "entitlementId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "getEntitlementDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/itinerary/LineEntitlementToEntitlementDetailsMapper;", "Lcom/disney/wdpro/commons/n;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class DetailsEntitlementItineraryRepositoryImpl implements DetailsEntitlementRepository {

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final LineEntitlementToEntitlementDetailsMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementItineraryRepositoryImpl$getEntitlementDetails$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementItineraryRepositoryImpl", f = "DetailsEntitlementRepository.kt", i = {o0.UNKNOWN_PREFIX_VALUE}, l = {44}, m = "getEntitlementDetails", n = {"entitlementId"}, s = {"L$0"}, v = 1)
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
            return DetailsEntitlementItineraryRepositoryImpl.this.getEntitlementDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementItineraryRepositoryImpl$getEntitlementDetails$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "Lcom/disney/wdpro/ma/support/core/result/MASuccess;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result$Success;"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementItineraryRepositoryImpl$getEntitlementDetails$2", f = "DetailsEntitlementRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result.Success<? extends EntitlementDetails>>, Object> {
        final /* synthetic */ String $entitlementId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DetailsEntitlementItineraryRepositoryImpl.this.new AnonymousClass2(this.$entitlementId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ItineraryCacheApiClient itineraryCacheApiClient = DetailsEntitlementItineraryRepositoryImpl.this.itineraryCacheApiClient;
            ItineraryCachePlanParams.Builder builderWithServiceCallSource = new ItineraryCachePlanParams.Builder(this.$entitlementId).withServiceCallSource(ItineraryServiceCallSource.FASTPASS);
            String strH = DetailsEntitlementItineraryRepositoryImpl.this.parkAppConfiguration.h();
            Intrinsics.checkNotNullExpressionValue(strH, "getDestinationCode(...)");
            LineEntitlementDetailContract lineEntitlementDetailContractRetrieveLineEntitlementDetailContract = itineraryCacheApiClient.retrieveLineEntitlementDetailContract(builderWithServiceCallSource.withDestinationCode(DestinationCode.valueOf(strH)).build());
            LineEntitlementToEntitlementDetailsMapper lineEntitlementToEntitlementDetailsMapper = DetailsEntitlementItineraryRepositoryImpl.this.responseMapper;
            Intrinsics.checkNotNull(lineEntitlementDetailContractRetrieveLineEntitlementDetailContract);
            return new Result.Success(lineEntitlementToEntitlementDetailsMapper.invoke(lineEntitlementDetailContractRetrieveLineEntitlementDetailContract));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result.Success<EntitlementDetails>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DetailsEntitlementItineraryRepositoryImpl(@NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull LineEntitlementToEntitlementDetailsMapper lineEntitlementToEntitlementDetailsMapper, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(lineEntitlementToEntitlementDetailsMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.responseMapper = lineEntitlementToEntitlementDetailsMapper;
        this.parkAppConfiguration = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository
    @Nullable
    public Object getEntitlementDetails(@NotNull String str, @NotNull Continuation<? super Result<EntitlementDetails>> continuation) {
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
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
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
