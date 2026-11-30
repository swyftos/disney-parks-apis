package com.disney.wdpro.ma.support.itinerary.cache;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCachePlanParams;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.MALineEntitlementToEntitlementDetailsMapper;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementItineraryRepositoryImpl;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;", "responseMapper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/analytics/o;)V", "", "planId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getEntitlementDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "invalidateCache", "()V", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/analytics/o;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMADetailsEntitlementRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADetailsEntitlementRepository.kt\ncom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementItineraryRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,54:1\n27#2,5:55\n*S KotlinDebug\n*F\n+ 1 MADetailsEntitlementRepository.kt\ncom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementItineraryRepositoryImpl\n*L\n48#1:55,5\n*E\n"})
public final class MADetailsEntitlementItineraryRepositoryImpl implements MADetailsEntitlementRepository {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final MALineEntitlementToEntitlementDetailsMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementItineraryRepositoryImpl$getEntitlementDetails$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementItineraryRepositoryImpl", f = "MADetailsEntitlementRepository.kt", i = {0}, l = {33}, m = "getEntitlementDetails", n = {"planId"}, s = {"L$0"}, v = 1)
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
            return MADetailsEntitlementItineraryRepositoryImpl.this.getEntitlementDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementItineraryRepositoryImpl$getEntitlementDetails$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "Lcom/disney/wdpro/ma/support/core/result/MASuccess;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result$Success;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementItineraryRepositoryImpl$getEntitlementDetails$2", f = "MADetailsEntitlementRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result.Success<? extends MAEntitlementDetails>>, Object> {
        final /* synthetic */ String $planId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$planId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MADetailsEntitlementItineraryRepositoryImpl.this.new AnonymousClass2(this.$planId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ItineraryCacheApiClient itineraryCacheApiClient = MADetailsEntitlementItineraryRepositoryImpl.this.itineraryCacheApiClient;
            ItineraryCachePlanParams.Builder builderWithServiceCallSource = new ItineraryCachePlanParams.Builder(this.$planId).withServiceCallSource(ItineraryServiceCallSource.FASTPASS);
            String strH = MADetailsEntitlementItineraryRepositoryImpl.this.parkAppConfiguration.h();
            Intrinsics.checkNotNullExpressionValue(strH, "getDestinationCode(...)");
            LineEntitlementDetailContract lineEntitlementDetailContractRetrieveLineEntitlementDetailContract = itineraryCacheApiClient.retrieveLineEntitlementDetailContract(builderWithServiceCallSource.withDestinationCode(DestinationCode.valueOf(strH)).build());
            MALineEntitlementToEntitlementDetailsMapper mALineEntitlementToEntitlementDetailsMapper = MADetailsEntitlementItineraryRepositoryImpl.this.responseMapper;
            Intrinsics.checkNotNull(lineEntitlementDetailContractRetrieveLineEntitlementDetailContract);
            return new Result.Success(mALineEntitlementToEntitlementDetailsMapper.invoke(lineEntitlementDetailContractRetrieveLineEntitlementDetailContract));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result.Success<MAEntitlementDetails>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MADetailsEntitlementItineraryRepositoryImpl(@NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull MALineEntitlementToEntitlementDetailsMapper mALineEntitlementToEntitlementDetailsMapper, @NotNull n nVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(mALineEntitlementToEntitlementDetailsMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.responseMapper = mALineEntitlementToEntitlementDetailsMapper;
        this.parkAppConfiguration = nVar;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository
    @Nullable
    public Object getEntitlementDetails(@NotNull String str, @NotNull Continuation<? super Result<MAEntitlementDetails>> continuation) {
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

    @Override // com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository
    public void invalidateCache() {
        o oVar = this.crashHelper;
        try {
            this.itineraryCacheApiClient.invalidateCache();
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }
}
