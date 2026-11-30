package com.disney.wdpro.ma.das.domain.repositories.active;

import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.repositories.active.mapper.DasBookedEntitlementsResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.di.DasGuestAuth;
import com.disney.wdpro.ma.das.services.models.response.DasBookedEntitlementsResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b`\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepository;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "apiClient", "Lnx/b;", "guestSwidProvider", "Lcom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper;", "responseMapper", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lnx/b;Lcom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getActiveDasEntitlements", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "Lnx/b;", "Lcom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasActiveEntitlementsRepositoryImpl implements DasActiveEntitlementsRepository {
    private final DasVasApiClient apiClient;
    private final b guestSwidProvider;
    private final DasBookedEntitlementsResponseMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepositoryImpl$getActiveDasEntitlements$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepositoryImpl", f = "DasActiveEntitlementsRepository.kt", i = {}, l = {38}, m = "getActiveDasEntitlements", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasActiveEntitlementsRepositoryImpl.this.getActiveDasEntitlements(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepositoryImpl$getActiveDasEntitlements$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepositoryImpl$getActiveDasEntitlements$2", f = "DasActiveEntitlementsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDasActiveEntitlementsRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasActiveEntitlementsRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepositoryImpl$getActiveDasEntitlements$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,61:1\n92#2,3:62\n*S KotlinDebug\n*F\n+ 1 DasActiveEntitlementsRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepositoryImpl$getActiveDasEntitlements$2\n*L\n50#1:62,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends DasEntitlementDetail>>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasActiveEntitlementsRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (DasActiveEntitlementsRepositoryImpl.this.guestSwidProvider.getGuestSwid() == null) {
                return new Result.Failure(new IllegalStateException("User is not logged-in"));
            }
            Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(DasActiveEntitlementsRepositoryImpl.this.apiClient.entitlementListResource().getActiveDasEntitlements());
            DasActiveEntitlementsRepositoryImpl dasActiveEntitlementsRepositoryImpl = DasActiveEntitlementsRepositoryImpl.this;
            if (result instanceof Result.Success) {
                return new Result.Success(dasActiveEntitlementsRepositoryImpl.responseMapper.invoke((DasBookedEntitlementsResponse) result.getData()));
            }
            if (result instanceof Result.Failure) {
                return new Result.Failure(((Result.Failure) result).getException());
            }
            throw new NoWhenBranchMatchedException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<DasEntitlementDetail>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasActiveEntitlementsRepositoryImpl(DasVasApiClient dasVasApiClient, @DasGuestAuth b bVar, DasBookedEntitlementsResponseMapper dasBookedEntitlementsResponseMapper) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(bVar, "guestSwidProvider");
        Intrinsics.checkNotNullParameter(dasBookedEntitlementsResponseMapper, "responseMapper");
        this.apiClient = dasVasApiClient;
        this.guestSwidProvider = bVar;
        this.responseMapper = dasBookedEntitlementsResponseMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepository
    public Object getActiveDasEntitlements(Continuation<? super Result<? extends List<DasEntitlementDetail>>> continuation) {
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
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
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
