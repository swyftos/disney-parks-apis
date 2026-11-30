package com.disney.wdpro.hawkeye.domain.guest.usecase;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\u000e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b`\r2\u0006\u0010\t\u001a\u00020\bH\u0096B¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/usecase/j;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;", "hubGuestRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)V", StringUtils.EMPTY, "shouldIncludeProducts", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements i {

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.repository.g hubGuestRepository;

    @NotNull
    private final MADispatchers maDispatchers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\u0004*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.usecase.HawkeyeGetHubGuestsUseCaseImpl$invoke$2", f = "HawkeyeGetHubGuestsUseCaseImpl.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends HawkeyeHubGuest>>>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.domain.guest.repository.g gVar = j.this.hubGuestRepository;
            this.label = 1;
            Object all = gVar.getAll(this);
            return all == coroutine_suspended ? coroutine_suspended : all;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<HawkeyeHubGuest>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public j(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.g gVar, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(gVar, "hubGuestRepository");
        Intrinsics.checkNotNullParameter(mADispatchers, "maDispatchers");
        this.hubGuestRepository = gVar;
        this.maDispatchers = mADispatchers;
    }

    @Override // com.disney.wdpro.hawkeye.domain.guest.usecase.i
    @Nullable
    public Object a(boolean z, @NotNull Continuation<? super Result<? extends List<HawkeyeHubGuest>>> continuation) {
        return kotlinx.coroutines.i.g(this.maDispatchers.getIoDispatcher(), new a(null), continuation);
    }
}
