package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import com.disney.wdpro.ma.support.core.result.Result;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086B¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;", "", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/c;)V", "Llt/a;", "mbpHub", "", "connectionTimeoutSeconds", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Llt/a;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.HawkeyeConnectToRetryUseCase", f = "HawkeyeConnectToRetryUseCase.kt", i = {0, 0, 0, 0}, l = {22}, m = "invoke", n = {"mbpHub", "connectionTimeoutSeconds", "bandConnectionTimeoutInMillis", "retries"}, s = {"L$0", "I$0", "J$0", "I$1"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.a(null, 0, this);
        }
    }

    @Inject
    public c(@NotNull com.disney.wdpro.hawkeye.headless.api.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        this.headlessApi = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object a(@NotNull lt.a aVar, int i, @NotNull Continuation<? super Result<Unit>> continuation) {
        a aVar2;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i2 = aVar2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar2.label = i2 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        } else {
            aVar2 = new a(continuation);
        }
        a aVar3 = aVar2;
        Object objB = aVar3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar3.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            long millis = TimeUnit.SECONDS.toMillis(i);
            int i4 = (((int) millis) / 30000) + 1;
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
            mt.a.b bVarA = mt.a.b.a(mt.a.b.b(i4));
            aVar3.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            aVar3.I$0 = i;
            aVar3.J$0 = millis;
            aVar3.I$1 = i4;
            aVar3.label = 1;
            objB = cVar.b(aVar, millis, bVarA, aVar3);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        return ps.a.a((wt.a) objB);
    }
}
