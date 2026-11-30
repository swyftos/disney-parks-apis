package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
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
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zt.HawkeyeDeviceWithTokenExpirationDate;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/l;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/b;", "mbpTokensRepository", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;", "mbpConfigRepo", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lbt/b;", "reporter", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;Lcom/disney/wdpro/analytics/o;Lbt/b;)V", "Lju/a;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "magicBandsWithTokenStatusesResult", "", "f", "(Lju/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;", "Lcom/disney/wdpro/analytics/o;", "Lbt/b;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeUpdateTokenCacheUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUpdateTokenCacheUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeUpdateTokenDatabaseUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,84:1\n1617#2,9:85\n1869#2:94\n1870#2:96\n1626#2:97\n1#3:95\n62#4,2:98\n71#4,2:100\n*S KotlinDebug\n*F\n+ 1 HawkeyeUpdateTokenCacheUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeUpdateTokenDatabaseUseCase\n*L\n58#1:85,9\n58#1:94\n58#1:96\n58#1:97\n58#1:95\n62#1:98,2\n63#1:100,2\n*E\n"})
public final class l implements k {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headless;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.repository.a mbpConfigRepo;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.repository.b mbpTokensRepository;

    @NotNull
    private final bt.b reporter;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeUpdateTokenDatabaseUseCase$fetchAndUpdateCache$2", f = "HawkeyeUpdateTokenCacheUseCase.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {hu.a.MULC_PAGE_COUNT_ALT, 43}, m = "invokeSuspend", n = {"crashHelper$iv", "ttlResult", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeUpdateTokenDatabaseUseCase$fetchAndUpdateCache$2$1", "expiringByTimestamp", "crashHelper$iv", "ttlResult", "magicBandsWithTokenStatusesResult", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeUpdateTokenDatabaseUseCase$fetchAndUpdateCache$2$1", "expiringByTimestamp"}, s = {"L$0", "L$2", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeUpdateTokenCacheUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUpdateTokenCacheUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeUpdateTokenDatabaseUseCase$fetchAndUpdateCache$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,84:1\n27#2,5:85\n*S KotlinDebug\n*F\n+ 1 HawkeyeUpdateTokenCacheUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeUpdateTokenDatabaseUseCase$fetchAndUpdateCache$2\n*L\n37#1:85,5\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return l.this.new a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            o oVar;
            l lVar;
            Exception e;
            o oVar2;
            Result<Integer> resultA;
            int i;
            Object objR;
            long j;
            int i2;
            ju.a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                oVar = l.this.crashHelper;
                lVar = l.this;
                try {
                    resultA = lVar.mbpConfigRepo.a();
                    if (!(resultA instanceof Result.Success)) {
                        if (!(resultA instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Objects.toString(((Result.Failure) resultA).getException());
                        throw ((Result.Failure) resultA).getException();
                    }
                    long epochMilli = Instant.now().plusSeconds(((Number) ((Result.Success) resultA).getData()).intValue()).toEpochMilli();
                    com.disney.wdpro.hawkeye.headless.api.c cVar = lVar.headless;
                    this.L$0 = oVar;
                    this.L$1 = lVar;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resultA);
                    i = 0;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.J$0 = epochMilli;
                    this.label = 1;
                    objR = cVar.r(epochMilli, this);
                    if (objR != coroutine_suspended) {
                        j = epochMilli;
                        i2 = 0;
                        aVar = (ju.a) objR;
                        this.L$0 = oVar;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(resultA);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                        this.I$0 = i2;
                        this.I$1 = i;
                        this.J$0 = j;
                        this.label = 2;
                        if (lVar.f(aVar, this) != coroutine_suspended) {
                            oVar2 = oVar;
                            new Result.Success(Unit.INSTANCE);
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e2) {
                    e = e2;
                    oVar2 = oVar;
                    oVar2.recordHandledException(e);
                    new Result.Failure(e);
                }
            } else if (i3 == 1) {
                j = this.J$0;
                int i4 = this.I$1;
                i2 = this.I$0;
                resultA = (Result) this.L$2;
                lVar = (l) this.L$1;
                o oVar3 = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objR = obj;
                    oVar = oVar3;
                    i = i4;
                    aVar = (ju.a) objR;
                    this.L$0 = oVar;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(resultA);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.I$0 = i2;
                    this.I$1 = i;
                    this.J$0 = j;
                    this.label = 2;
                    if (lVar.f(aVar, this) != coroutine_suspended) {
                        oVar2 = oVar;
                        new Result.Success(Unit.INSTANCE);
                    }
                    return coroutine_suspended;
                } catch (Exception e3) {
                    e = e3;
                    oVar2 = oVar3;
                    oVar2.recordHandledException(e);
                    new Result.Failure(e);
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar2 = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    new Result.Success(Unit.INSTANCE);
                } catch (Exception e4) {
                    e = e4;
                    oVar2.recordHandledException(e);
                    new Result.Failure(e);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeUpdateTokenDatabaseUseCase", f = "HawkeyeUpdateTokenCacheUseCase.kt", i = {0, 0, 0, 0}, l = {61}, m = "fetchTokensForMbps", n = {"magicBandsWithTokenStatusesResult", "tokenStateResult", "vids", "devicesCount"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return l.this.f(null, this);
        }
    }

    public l(@NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.repository.b bVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.repository.a aVar, @NotNull o oVar, @NotNull bt.b bVar2) {
        Intrinsics.checkNotNullParameter(cVar, "headless");
        Intrinsics.checkNotNullParameter(bVar, "mbpTokensRepository");
        Intrinsics.checkNotNullParameter(aVar, "mbpConfigRepo");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar2, "reporter");
        this.headless = cVar;
        this.mbpTokensRepository = bVar;
        this.mbpConfigRepo = aVar;
        this.crashHelper = oVar;
        this.reporter = bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ju.a<? extends com.disney.wdpro.hawkeye.headless.api.usecases.d> aVar, Continuation<? super Unit> continuation) throws Exception {
        b bVar;
        int i;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.label = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objA = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!(aVar instanceof ju.a.Success)) {
                if (!(aVar instanceof ju.a.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                ju.a.Failure failure = (ju.a.Failure) aVar;
                Objects.toString(failure.getException());
                throw failure.getException();
            }
            com.disney.wdpro.hawkeye.headless.api.usecases.d dVar = (com.disney.wdpro.hawkeye.headless.api.usecases.d) ((ju.a.Success) aVar).a();
            if (!(dVar instanceof com.disney.wdpro.hawkeye.headless.api.usecases.d.DevicesWithTokensExpiring)) {
                if (Intrinsics.areEqual(dVar, com.disney.wdpro.hawkeye.headless.api.usecases.d.b.INSTANCE)) {
                    return Unit.INSTANCE;
                }
                throw new NoWhenBranchMatchedException();
            }
            List<HawkeyeDeviceWithTokenExpirationDate> listA = ((com.disney.wdpro.hawkeye.headless.api.usecases.d.DevicesWithTokensExpiring) dVar).a();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                String vid = ((HawkeyeDeviceWithTokenExpirationDate) it.next()).getDevice().getVid();
                if (vid != null) {
                    arrayList.add(vid);
                }
            }
            int size = arrayList.size();
            this.reporter.e(size);
            com.disney.wdpro.hawkeye.domain.media.mbp.repository.b bVar2 = this.mbpTokensRepository;
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            bVar.L$1 = SpillingKt.nullOutSpilledVariable(dVar);
            bVar.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
            bVar.I$0 = size;
            bVar.label = 1;
            objA = bVar2.a(arrayList, bVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = size;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = bVar.I$0;
            ResultKt.throwOnFailure(objA);
        }
        Result.Success success = (Result) objA;
        if (success instanceof Result.Success) {
            this.reporter.c(i);
        }
        if (success instanceof Result.Failure) {
            Exception exception = ((Result.Failure) success).getException();
            bt.b bVar3 = this.reporter;
            String message = exception.getMessage();
            if (message == null) {
                message = "";
            }
            bVar3.b(i, message);
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k
    @Nullable
    public Object a(@NotNull Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new a(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
