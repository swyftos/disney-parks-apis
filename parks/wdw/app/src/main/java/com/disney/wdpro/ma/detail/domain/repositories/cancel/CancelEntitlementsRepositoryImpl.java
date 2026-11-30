package com.disney.wdpro.ma.detail.domain.repositories.cancel;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.CancelEntitlementsPayload;
import com.disney.wdpro.ma.support.core.result.NetworkStatusException;
import com.disney.wdpro.ma.support.core.result.Result;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/cancel/CancelEntitlementsRepositoryImpl;", "Lcom/disney/wdpro/ma/detail/domain/repositories/cancel/CancelEntitlementsRepository;", "Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "<init>", "(Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/httpclient/e0;", "", "Lcom/disney/wdpro/ma/support/core/result/Result;", "toResult", "(Lcom/disney/wdpro/httpclient/e0;)Lcom/disney/wdpro/ma/support/core/result/Result;", "", "", "entitlementIds", "cancelEntitlements", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelEntitlementsRepositoryImpl implements CancelEntitlementsRepository {

    @NotNull
    private final MADetailVASApiClient apiClient;

    @NotNull
    private final AuthenticationManager authManager;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.domain.repositories.cancel.CancelEntitlementsRepositoryImpl$cancelEntitlements$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.domain.repositories.cancel.CancelEntitlementsRepositoryImpl", f = "CancelEntitlementsRepository.kt", i = {0}, l = {27}, m = "cancelEntitlements", n = {"entitlementIds"}, s = {"L$0"}, v = 1)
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
            return CancelEntitlementsRepositoryImpl.this.cancelEntitlements(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.domain.repositories.cancel.CancelEntitlementsRepositoryImpl$cancelEntitlements$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.domain.repositories.cancel.CancelEntitlementsRepositoryImpl$cancelEntitlements$2", f = "CancelEntitlementsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ List<String> $entitlementIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entitlementIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CancelEntitlementsRepositoryImpl.this.new AnonymousClass2(this.$entitlementIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String userSwid = CancelEntitlementsRepositoryImpl.this.authManager.getUserSwid();
            if (userSwid == null) {
                throw new IllegalStateException("User is not logged-in");
            }
            CancelEntitlementsPayload cancelEntitlementsPayload = new CancelEntitlementsPayload(new CancelEntitlementsPayload.PathParameters(userSwid, this.$entitlementIds));
            CancelEntitlementsRepositoryImpl cancelEntitlementsRepositoryImpl = CancelEntitlementsRepositoryImpl.this;
            return cancelEntitlementsRepositoryImpl.toResult(cancelEntitlementsRepositoryImpl.apiClient.entitlementResource().cancelEntitlements(cancelEntitlementsPayload));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CancelEntitlementsRepositoryImpl(@NotNull MADetailVASApiClient mADetailVASApiClient, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mADetailVASApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        this.apiClient = mADetailVASApiClient;
        this.authManager = authenticationManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result<Unit> toResult(e0<Unit> e0Var) {
        return com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(e0Var.d()) ? new Result.Success(Unit.INSTANCE) : new Result.Failure(new NetworkStatusException(e0Var.d(), (String) null, 2, (DefaultConstructorMarker) null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.detail.domain.repositories.cancel.CancelEntitlementsRepository
    @Nullable
    public Object cancelEntitlements(@NotNull List<String> list, @NotNull Continuation<? super Result<Unit>> continuation) {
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
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(list, null);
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
