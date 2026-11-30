package com.disney.wdpro.ma.das.domain.repositories.cancel;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.client.entitlement.DeleteEntitlementsPayload;
import com.disney.wdpro.ma.support.core.result.NetworkStatusException;
import com.disney.wdpro.ma.support.core.result.Result;
import com.google.android.gms.maps.model.PinConfig;
import java.util.List;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00070\bj\b\u0012\u0004\u0012\u00020\u0007`\t*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\bj\b\u0012\u0004\u0012\u00020\u0007`\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/cancel/CancelPlansRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/cancel/CancelPlansRepository;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "apiClient", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;)V", "Lcom/disney/wdpro/httpclient/f0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "toResult", "(Lcom/disney/wdpro/httpclient/f0;)Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "planIds", "cancelPlans", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelPlansRepositoryImpl implements CancelPlansRepository {

    @NotNull
    private final DasVasApiClient apiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepositoryImpl$cancelPlans$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepositoryImpl", f = "CancelPlansRepository.kt", i = {0}, l = {PinConfig.BITMAP_WIDTH_DP}, m = "cancelPlans", n = {"planIds"}, s = {"L$0"}, v = 1)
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
            return CancelPlansRepositoryImpl.this.cancelPlans(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepositoryImpl$cancelPlans$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepositoryImpl$cancelPlans$2", f = "CancelPlansRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ List<String> $planIds;
        int label;
        final /* synthetic */ CancelPlansRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, CancelPlansRepositoryImpl cancelPlansRepositoryImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$planIds = list;
            this.this$0 = cancelPlansRepositoryImpl;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$planIds, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeleteEntitlementsPayload deleteEntitlementsPayload = new DeleteEntitlementsPayload(new DeleteEntitlementsPayload.PathParameters(this.$planIds));
            CancelPlansRepositoryImpl cancelPlansRepositoryImpl = this.this$0;
            return cancelPlansRepositoryImpl.toResult(cancelPlansRepositoryImpl.apiClient.entitlementResource().deleteEntitlements(deleteEntitlementsPayload));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CancelPlansRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        this.apiClient = dasVasApiClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result<Unit> toResult(f0<Unit> f0Var) {
        return com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(f0Var.d()) ? new Result.Success(Unit.INSTANCE) : new Result.Failure(new NetworkStatusException(f0Var.d(), (String) null, 2, (DefaultConstructorMarker) null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepository
    @Nullable
    public Object cancelPlans(@NotNull List<String> list, @NotNull Continuation<? super Result<Unit>> continuation) {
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
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(list, this, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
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
