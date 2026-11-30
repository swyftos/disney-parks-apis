package com.disney.wdpro.hawkeye.ui.token_refresh;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k;
import com.disney.wdpro.hawkeye.headless.api.c;
import com.disney.wdpro.hawkeye.ui.di.l;
import com.looksery.sdk.touch.Gestures;
import java.util.Collection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/token_refresh/HawkeyeTokenRefreshWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/z$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "updateTokenCacheUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "c", "()Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "setUpdateTokenCacheUseCase$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;)V", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "b", "()Lcom/disney/wdpro/hawkeye/headless/api/c;", "setHeadless$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/headless/api/c;)V", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HawkeyeTokenRefreshWorker extends CoroutineWorker {

    @NotNull
    public static final String WORKER_TAG = "TOKEN_SERVICE_REFRESH_TAG";

    @Inject
    public c headless;

    @Inject
    public k updateTokenCacheUseCase;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.token_refresh.HawkeyeTokenRefreshWorker", f = "HawkeyeTokenRefreshWorker.kt", i = {0, 1}, l = {29, Gestures.TYPE_SWIPE}, m = "doWork", n = {"subcomponentProvider", "subcomponentProvider"}, s = {"L$0", "L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeTokenRefreshWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HawkeyeTokenRefreshWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParams");
    }

    @NotNull
    public final c b() {
        c cVar = this.headless;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headless");
        return null;
    }

    @NotNull
    public final k c() {
        k kVar = this.updateTokenCacheUseCase;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updateTokenCacheUseCase");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        if (r7.a(r0) == r1) goto L34;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object doWork(@NotNull Continuation<? super z.a> continuation) {
        b bVar;
        l lVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objJ = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 != 0) {
            if (i2 == 1) {
                lVar = (l) bVar.L$0;
                ResultKt.throwOnFailure(objJ);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objJ);
            }
            z.a aVarD = z.a.d();
            Intrinsics.checkNotNullExpressionValue(aVarD, "success(...)");
            return aVarD;
        }
        ResultKt.throwOnFailure(objJ);
        l applicationContext = getApplicationContext();
        lVar = applicationContext instanceof l ? applicationContext : null;
        if (lVar == null) {
            z.a aVarA = z.a.a();
            Intrinsics.checkNotNullExpressionValue(aVarA, "failure(...)");
            return aVarA;
        }
        lVar.i().m().a(this);
        c cVarB = b();
        bVar.L$0 = SpillingKt.nullOutSpilledVariable(lVar);
        bVar.label = 1;
        objJ = cVarB.j(bVar);
        if (objJ != coroutine_suspended) {
        }
        return coroutine_suspended;
        Collection collection = (Collection) ju.b.a((ju.a) objJ);
        if (collection == null || collection.isEmpty()) {
            z.a aVarA2 = z.a.a();
            Intrinsics.checkNotNullExpressionValue(aVarA2, "failure(...)");
            return aVarA2;
        }
        k kVarC = c();
        bVar.L$0 = SpillingKt.nullOutSpilledVariable(lVar);
        bVar.label = 2;
    }
}
