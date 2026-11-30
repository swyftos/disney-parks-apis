package com.disney.wdpro.ma.das.domain.repositories.active;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.repositories.active.mapper.DasBookedEntitlementsResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.di.DasGuestAuth;
import com.disney.wdpro.ma.das.services.models.response.DasBookedEntitlementsResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepository;", "apiClient", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "guestSwidProvider", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "responseMapper", "Lcom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;Lcom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper;)V", "getActiveDasEntitlements", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasActiveEntitlementsRepositoryImpl implements DasActiveEntitlementsRepository {

    @NotNull
    private final DasVasApiClient apiClient;

    @NotNull
    private final DisneyMagicAccessAuthProvider guestSwidProvider;

    @NotNull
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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasActiveEntitlementsRepositoryImpl.this.getActiveDasEntitlements(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepositoryImpl$getActiveDasEntitlements$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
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
    public DasActiveEntitlementsRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient, @DasGuestAuth @NotNull DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, @NotNull DasBookedEntitlementsResponseMapper dasBookedEntitlementsResponseMapper) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuthProvider, "guestSwidProvider");
        Intrinsics.checkNotNullParameter(dasBookedEntitlementsResponseMapper, "responseMapper");
        this.apiClient = dasVasApiClient;
        this.guestSwidProvider = disneyMagicAccessAuthProvider;
        this.responseMapper = dasBookedEntitlementsResponseMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepository
    @Nullable
    public Object getActiveDasEntitlements(@NotNull Continuation<? super Result<? extends List<DasEntitlementDetail>>> continuation) {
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
