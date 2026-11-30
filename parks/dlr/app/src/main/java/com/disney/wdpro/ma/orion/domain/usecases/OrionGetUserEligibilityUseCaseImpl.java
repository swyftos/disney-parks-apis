package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0096B¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;", "eligibilityRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGetUserEligibilityUseCaseImpl implements OrionGetUserEligibilityUseCase {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionEligibilityRepository eligibilityRepository;

    @NotNull
    private final ProfileManager profileManager;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCaseImpl$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCaseImpl$invoke$2", f = "OrionGetUserEligibilityUseCase.kt", i = {0, 0, 0}, l = {36, 43}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGetUserEligibilityUseCaseImpl$invoke$2$1"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGetUserEligibilityUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGetUserEligibilityUseCase.kt\ncom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCaseImpl$invoke$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,47:1\n27#2,5:48\n*S KotlinDebug\n*F\n+ 1 OrionGetUserEligibilityUseCase.kt\ncom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCaseImpl$invoke$2\n*L\n35#1:48,5\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionUserEligibility>>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGetUserEligibilityUseCaseImpl.this.new AnonymousClass2(continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.disney.wdpro.analytics.o, int] */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    o oVar = OrionGetUserEligibilityUseCaseImpl.this.crashHelper;
                    ProfileManager profileManager = OrionGetUserEligibilityUseCaseImpl.this.profileManager;
                    this.L$0 = oVar;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = profileManager.getProfileAsync(this);
                    if (obj == coroutine_suspended) {
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                if (!((Profile) obj).isAdult()) {
                    return new Result.Success(new OrionUserEligibility(OrionUserEligibility.Type.UNDERAGE));
                }
                new Result.Success(Unit.INSTANCE);
                OrionEligibilityRepository orionEligibilityRepository = OrionGetUserEligibilityUseCaseImpl.this.eligibilityRepository;
                this.L$0 = null;
                this.label = 2;
                Object activeUserEligibility = orionEligibilityRepository.getActiveUserEligibility(this);
                return activeUserEligibility == coroutine_suspended ? coroutine_suspended : activeUserEligibility;
            } catch (Exception e) {
                r1.recordHandledException(e);
                new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionUserEligibility>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGetUserEligibilityUseCaseImpl(@NotNull ProfileManager profileManager, @NotNull OrionEligibilityRepository orionEligibilityRepository, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(orionEligibilityRepository, "eligibilityRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.profileManager = profileManager;
        this.eligibilityRepository = orionEligibilityRepository;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase
    @Nullable
    public Object invoke(@NotNull Continuation<? super Result<OrionUserEligibility>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }
}
