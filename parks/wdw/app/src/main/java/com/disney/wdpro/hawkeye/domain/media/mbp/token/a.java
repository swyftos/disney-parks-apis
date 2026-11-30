package com.disney.wdpro.hawkeye.domain.media.mbp.token;

import com.disney.wdpro.ma.support.core.result.Result;
import java.time.Instant;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0086B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/a;", "", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;", "mbpConfigurationsRepository", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;Lcom/disney/wdpro/hawkeye/headless/api/c;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headless;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.repository.a mbpConfigurationsRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.media.mbp.token.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.token.HawkeyeGetMbpWithTokensExpiring", f = "HawkeyeGetMbpWithTokensExpiring.kt", i = {0, 0}, l = {27}, m = "invoke", n = {"tokensTtlResult", "tokensExpiringByTimestamp"}, s = {"L$0", "J$0"}, v = 1)
    static final class C0034a extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C0034a(Continuation<? super C0034a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.a(this);
        }
    }

    public a(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.repository.a aVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar) {
        Intrinsics.checkNotNullParameter(aVar, "mbpConfigurationsRepository");
        Intrinsics.checkNotNullParameter(cVar, "headless");
        this.mbpConfigurationsRepository = aVar;
        this.headless = cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull Continuation<? super Result<? extends com.disney.wdpro.hawkeye.headless.api.usecases.d>> continuation) throws NoWhenBranchMatchedException {
        C0034a c0034a;
        if (continuation instanceof C0034a) {
            c0034a = (C0034a) continuation;
            int i = c0034a.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0034a.label = i - Integer.MIN_VALUE;
            } else {
                c0034a = new C0034a(continuation);
            }
        } else {
            c0034a = new C0034a(continuation);
        }
        Object objR = c0034a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0034a.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objR);
            Result.Failure failureA = this.mbpConfigurationsRepository.a();
            if (failureA instanceof Result.Failure) {
                Objects.toString(failureA.getException());
                return failureA;
            }
            if (!(failureA instanceof Result.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            long epochMilli = Instant.now().plusSeconds(((Number) ((Result.Success) failureA).getData()).intValue()).toEpochMilli();
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headless;
            c0034a.L$0 = SpillingKt.nullOutSpilledVariable(failureA);
            c0034a.J$0 = epochMilli;
            c0034a.label = 1;
            objR = cVar.r(epochMilli, c0034a);
            if (objR == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objR);
        }
        return ct.a.a((ju.a) objR);
    }
}
