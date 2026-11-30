package com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0096@¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityCheckerImpl;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityChecker;", "getUserEligibilityUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;)V", "getGetUserEligibilityUseCase", "()Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "verifyGuest", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGuestEligibilityCheckerImpl implements OrionGuestEligibilityChecker {
    public static final int $stable = 8;

    @NotNull
    private final OrionGetUserEligibilityUseCase getUserEligibilityUseCase;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityCheckerImpl$verifyGuest$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityCheckerImpl$verifyGuest$2", f = "OrionGuestEligibilityChecker.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionUserEligibility>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGuestEligibilityCheckerImpl.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGetUserEligibilityUseCase getUserEligibilityUseCase = OrionGuestEligibilityCheckerImpl.this.getGetUserEligibilityUseCase();
                this.label = 1;
                obj = getUserEligibilityUseCase.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                return new Result.Success(success.getData());
            }
            if (success instanceof Result.Failure) {
                return new Result.Failure(new OrionGuestEligibilityCheckerException(((Result.Failure) success).getException()));
            }
            throw new NoWhenBranchMatchedException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionUserEligibility>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OrionGuestEligibilityCheckerImpl(@NotNull OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase) {
        Intrinsics.checkNotNullParameter(orionGetUserEligibilityUseCase, "getUserEligibilityUseCase");
        this.getUserEligibilityUseCase = orionGetUserEligibilityUseCase;
    }

    @NotNull
    public final OrionGetUserEligibilityUseCase getGetUserEligibilityUseCase() {
        return this.getUserEligibilityUseCase;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker
    @Nullable
    public Object verifyGuest(@NotNull Continuation<? super Result<OrionUserEligibility>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }
}
