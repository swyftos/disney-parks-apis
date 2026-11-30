package com.disney.wdpro.ma.das.domain.repositories.detail;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.repositories.detail.mapper.DasBookingDetailResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.client.entitlement_detail.GetBookingDetailPayload;
import com.disney.wdpro.ma.das.services.models.response.DasBookingDetailResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.concurrent.CancellationException;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepository;", "apiClient", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "responseMapper", "Lcom/disney/wdpro/ma/das/domain/repositories/detail/mapper/DasBookingDetailResponseMapper;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lcom/disney/wdpro/ma/das/domain/repositories/detail/mapper/DasBookingDetailResponseMapper;)V", "getEntitlementDetail", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "bookingId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasEntitlementDetailRepositoryImpl implements DasEntitlementDetailRepository {

    @NotNull
    private final DasVasApiClient apiClient;

    @NotNull
    private final DasBookingDetailResponseMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepositoryImpl$getEntitlementDetail$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepositoryImpl", f = "DasEntitlementDetailRepository.kt", i = {0}, l = {33}, m = "getEntitlementDetail", n = {"bookingId"}, s = {"L$0"}, v = 1)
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
            return DasEntitlementDetailRepositoryImpl.this.getEntitlementDetail(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepositoryImpl$getEntitlementDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepositoryImpl$getEntitlementDetail$2", f = "DasEntitlementDetailRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDasEntitlementDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasEntitlementDetailRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepositoryImpl$getEntitlementDetail$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,52:1\n92#2,3:53\n*S KotlinDebug\n*F\n+ 1 DasEntitlementDetailRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepositoryImpl$getEntitlementDetail$2\n*L\n41#1:53,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends DasEntitlementDetail>>, Object> {
        final /* synthetic */ String $bookingId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bookingId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasEntitlementDetailRepositoryImpl.this.new AnonymousClass2(this.$bookingId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(DasEntitlementDetailRepositoryImpl.this.apiClient.entitlementDetailResource().getBookingDetail(new GetBookingDetailPayload(new GetBookingDetailPayload.PathParameters(this.$bookingId))));
            DasEntitlementDetailRepositoryImpl dasEntitlementDetailRepositoryImpl = DasEntitlementDetailRepositoryImpl.this;
            if (result instanceof Result.Success) {
                return new Result.Success(dasEntitlementDetailRepositoryImpl.responseMapper.invoke((DasBookingDetailResponse) result.getData()));
            }
            if (result instanceof Result.Failure) {
                return new Result.Failure(((Result.Failure) result).getException());
            }
            throw new NoWhenBranchMatchedException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<DasEntitlementDetail>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasEntitlementDetailRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient, @NotNull DasBookingDetailResponseMapper dasBookingDetailResponseMapper) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(dasBookingDetailResponseMapper, "responseMapper");
        this.apiClient = dasVasApiClient;
        this.responseMapper = dasBookingDetailResponseMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepository
    @Nullable
    public Object getEntitlementDetail(@NotNull String str, @NotNull Continuation<? super Result<DasEntitlementDetail>> continuation) {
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
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new Result.Failure(e2);
        }
    }
}
