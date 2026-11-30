package com.disney.wdpro.ma.das.domain.repositories.eligibility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.domain.model.FdsUserEligibilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.client.eligibility.GetUserEligibilityPayload;
import com.disney.wdpro.ma.das.services.di.DasGuestAuth;
import com.disney.wdpro.ma.das.services.models.response.UserEligibility;
import com.disney.wdpro.ma.support.core.result.MAResultExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import gn0.g;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B+\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;", "Lcom/disney/wdpro/ma/support/core/result/MAResultExtensions;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "apiClient", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "guestSwidProvider", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "userEligibilityCache", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/FdsUserEligibilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getUserEligibility", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "Lcom/disney/wdpro/analytics/o;", "Lgn0/a;", "mutex", "Lgn0/a;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasUserEligibilityRepositoryImpl implements DasUserEligibilityRepository, MAResultExtensions {

    @NotNull
    private final DasVasApiClient apiClient;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DisneyMagicAccessAuthProvider guestSwidProvider;

    @NotNull
    private final gn0.a mutex;

    @NotNull
    private final FdsUserEligibilityCache userEligibilityCache;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepositoryImpl$getUserEligibility$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/FdsUserEligibilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepositoryImpl$getUserEligibility$2", f = "DasUserEligibilityRepository.kt", i = {0, 0, 0}, l = {75}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDasUserEligibilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasUserEligibilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepositoryImpl$getUserEligibility$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,69:1\n116#2,8:70\n125#2,2:82\n138#3,4:78\n*S KotlinDebug\n*F\n+ 1 DasUserEligibilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepositoryImpl$getUserEligibility$2\n*L\n36#1:70,8\n36#1:82,2\n40#1:78,4\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends FdsUserEligibilityResponse>>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final FdsUserEligibilityResponse invokeSuspend$lambda$0$1(DasUserEligibilityRepositoryImpl dasUserEligibilityRepositoryImpl, String str) {
            FdsUserEligibilityResponse cachedEligibility = dasUserEligibilityRepositoryImpl.userEligibilityCache.getCachedEligibility(str);
            if (cachedEligibility != null) {
                return cachedEligibility;
            }
            FdsUserEligibilityResponse fdsUserEligibilityResponse = (FdsUserEligibilityResponse) ResultKt.map(dasUserEligibilityRepositoryImpl.apiClient.eligibilityResource().getUserEligibility(new GetUserEligibilityPayload(new GetUserEligibilityPayload.PathParameters(str))), new Function1() { // from class: com.disney.wdpro.ma.das.domain.repositories.eligibility.a
                public final Object invoke(Object obj) {
                    return DasUserEligibilityRepositoryImpl.AnonymousClass2.invokeSuspend$lambda$0$1$0((UserEligibility) obj);
                }
            });
            dasUserEligibilityRepositoryImpl.userEligibilityCache.storeResponse(str, fdsUserEligibilityResponse);
            return fdsUserEligibilityResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final FdsUserEligibilityResponse invokeSuspend$lambda$0$1$0(UserEligibility userEligibility) {
            Boolean eligible = userEligibility.getEligible();
            if (eligible != null) {
                return new FdsUserEligibilityResponse(eligible.booleanValue(), userEligibility.getParkId());
            }
            throw new IllegalStateException("eligibility should not be null");
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DasUserEligibilityRepositoryImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            gn0.a aVar;
            final DasUserEligibilityRepositoryImpl dasUserEligibilityRepositoryImpl;
            Result.Success failure;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                gn0.a aVar2 = DasUserEligibilityRepositoryImpl.this.mutex;
                DasUserEligibilityRepositoryImpl dasUserEligibilityRepositoryImpl2 = DasUserEligibilityRepositoryImpl.this;
                this.L$0 = p0Var;
                this.L$1 = aVar2;
                this.L$2 = dasUserEligibilityRepositoryImpl2;
                this.I$0 = 0;
                this.label = 1;
                if (aVar2.q((Object) null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVar2;
                dasUserEligibilityRepositoryImpl = dasUserEligibilityRepositoryImpl2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dasUserEligibilityRepositoryImpl = (DasUserEligibilityRepositoryImpl) this.L$2;
                aVar = (gn0.a) this.L$1;
                kotlin.ResultKt.throwOnFailure(obj);
            }
            try {
                try {
                    failure = new Result.Success(dasUserEligibilityRepositoryImpl.guestSwidProvider.getGuestSwid());
                } catch (Exception e) {
                    failure = new Result.Failure(e);
                }
                final String str = (String) ResultKt.getData(failure);
                return str == null ? new Result.Failure(new IllegalArgumentException("User not logged in")) : dasUserEligibilityRepositoryImpl.runCatchingWith(dasUserEligibilityRepositoryImpl.crashHelper, new Function0() { // from class: com.disney.wdpro.ma.das.domain.repositories.eligibility.b
                    public final Object invoke() {
                        return DasUserEligibilityRepositoryImpl.AnonymousClass2.invokeSuspend$lambda$0$1(dasUserEligibilityRepositoryImpl, str);
                    }
                });
            } finally {
                aVar.u((Object) null);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<FdsUserEligibilityResponse>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasUserEligibilityRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient, @DasGuestAuth @NotNull DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, @NotNull FdsUserEligibilityCache fdsUserEligibilityCache, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuthProvider, "guestSwidProvider");
        Intrinsics.checkNotNullParameter(fdsUserEligibilityCache, "userEligibilityCache");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.apiClient = dasVasApiClient;
        this.guestSwidProvider = disneyMagicAccessAuthProvider;
        this.userEligibilityCache = fdsUserEligibilityCache;
        this.crashHelper = oVar;
        this.mutex = g.b(false, 1, (Object) null);
    }

    @Override // com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepository
    @Nullable
    public Object getUserEligibility(@NotNull Continuation<? super Result<FdsUserEligibilityResponse>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    @NotNull
    public /* bridge */ <R> Result<R> runCatchingWith(@NotNull o oVar, @NotNull Function0<? extends R> function0) {
        return super.runCatchingWith(oVar, function0);
    }
}
