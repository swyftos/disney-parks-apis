package com.disney.wdpro.hawkeye.ui.token_refresh;

import android.content.Context;
import androidx.work.k0;
import androidx.work.s0;
import androidx.work.t0;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
import com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundTask;
import com.disney.wdpro.ma.support.authentication.MAOnLoginListener;
import com.disney.wdpro.ma.support.core.result.Result;
import com.google.common.util.concurrent.p;
import com.squareup.otto.StickyEventBus;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010.R\u001c\u00100\u001a\n /*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/token_refresh/a;", "Lcom/disney/wdpro/ma/support/authentication/MAOnLoginListener;", "Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundTask;", "Lhr/b;", "Llr/a$b$a;", "mbpConfigurationRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "updateTokenCacheUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;", "uploadTokensToMbpsUseCase", "Liv/a;", "isEnabledForMinAppVersionUseCase", "Landroid/content/Context;", "context", "<init>", "(Lhr/b;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;Liv/a;Landroid/content/Context;)V", "", "k", "()V", "Landroidx/work/t0;", "workManager", "n", "(Landroidx/work/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mbpConfig", "o", "(Llr/a$b$a;Landroidx/work/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fetchingIntervalInSeconds", "m", "(JLandroidx/work/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(JLandroidx/work/t0;)V", "execute", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhr/b;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;", "Liv/a;", "kotlin.jvm.PlatformType", "appContext", "Landroid/content/Context;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMbpTokenUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpTokenUpdater.kt\ncom/disney/wdpro/hawkeye/ui/token_refresh/HawkeyeMbpTokenUpdater\n+ 2 ListenableFuture.kt\nandroidx/work/ListenableFutureKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 PeriodicWorkRequest.kt\nandroidx/work/PeriodicWorkRequestKt\n*L\n1#1,114:1\n40#2,8:115\n48#2:132\n60#2,7:133\n40#2,8:145\n48#2:162\n60#2,7:163\n314#3,9:123\n323#3,2:140\n314#3,9:153\n323#3,2:170\n1740#4,3:142\n1563#4:172\n1634#4,3:173\n1740#4,3:176\n284#5:179\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpTokenUpdater.kt\ncom/disney/wdpro/hawkeye/ui/token_refresh/HawkeyeMbpTokenUpdater\n*L\n68#1:115,8\n68#1:132\n68#1:133,7\n78#1:145,8\n78#1:162\n78#1:163,7\n68#1:123,9\n68#1:140,2\n78#1:153,9\n78#1:170,2\n69#1:142,3\n79#1:172\n79#1:173,3\n80#1:176,3\n107#1:179\n*E\n"})
public final class a implements MAOnLoginListener, MAForegroundTask {
    public static final int $stable = 8;
    private final Context appContext;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final iv.a isEnabledForMinAppVersionUseCase;

    @NotNull
    private final hr.b<lr.a.b.a> mbpConfigurationRepository;

    @NotNull
    private final k updateTokenCacheUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.token.e uploadTokensToMbpsUseCase;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.token_refresh.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.token_refresh.HawkeyeMbpTokenUpdater$execute$2", f = "HawkeyeMbpTokenUpdater.kt", i = {0, 0, 0, 0}, l = {52}, m = "invokeSuspend", n = {"$this$withContext", "configurationResult", "mbpConfig", "workManager"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C0101a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.token_refresh.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.token_refresh.HawkeyeMbpTokenUpdater$execute$2$1", f = "HawkeyeMbpTokenUpdater.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0102a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ t0 $workManager;
            int label;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0102a(a aVar, t0 t0Var, Continuation<? super C0102a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
                this.$workManager = t0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0102a(this.this$0, this.$workManager, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = this.this$0;
                    t0 t0Var = this.$workManager;
                    this.label = 1;
                    if (aVar.n(t0Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C0101a(Continuation<? super C0101a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0101a c0101a = a.this.new C0101a(continuation);
            c0101a.L$0 = obj;
            return c0101a;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            t0 t0Var;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Success content = a.this.mbpConfigurationRepository.getContent();
                if (content instanceof Result.Success) {
                    Result.Success success = content;
                    lr.a.b.a aVar = (lr.a.b.a) success.getData();
                    if (!a.this.isEnabledForMinAppVersionUseCase.a() || !aVar.f().c()) {
                        a.this.k();
                        return Unit.INSTANCE;
                    }
                    t0 t0VarK = t0.k(a.this.appContext);
                    Intrinsics.checkNotNullExpressionValue(t0VarK, "getInstance(...)");
                    a aVar2 = a.this;
                    lr.a.b.a aVar3 = (lr.a.b.a) success.getData();
                    this.L$0 = p0Var;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(content);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.L$3 = t0VarK;
                    this.label = 1;
                    if (aVar2.o(aVar3, t0VarK, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    t0Var = t0VarK;
                } else {
                    if (!(content instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    a.this.crashHelper.recordHandledException(((Result.Failure) content).getException());
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t0Var = (t0) this.L$3;
            ResultKt.throwOnFailure(obj);
            i.d(p0Var, (CoroutineContext) null, (r0) null, new C0102a(a.this, t0Var, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.token_refresh.HawkeyeMbpTokenUpdater$listenToLoginEvent$2", f = "HawkeyeMbpTokenUpdater.kt", i = {1}, l = {95, ResortMessagingViewModel.EMAIL_MAX_LENGTH}, m = "invokeSuspend", n = {"e"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        final /* synthetic */ long $fetchingIntervalInSeconds;
        final /* synthetic */ t0 $workManager;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j, t0 t0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$fetchingIntervalInSeconds = j;
            this.$workManager = t0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.$fetchingIntervalInSeconds, this.$workManager, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
        
            if (r1.m(r3, r5, r6) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = a.this;
                    StickyEventBus stickyEventBus = aVar.bus;
                    this.label = 1;
                    if (aVar.suspendUntilLogin(stickyEventBus, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                a.this.l(this.$fetchingIntervalInSeconds, this.$workManager);
                return Boxing.boxInt(yn.e.a("TokenRefresh: Login done, creating work request", new Object[0]));
            } catch (Exception e) {
                e.getMessage();
                a aVar2 = a.this;
                long j = this.$fetchingIntervalInSeconds;
                t0 t0Var = this.$workManager;
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 2;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "R", "run", "androidx/work/ListenableFutureKt$await$2$1"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListenableFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenableFuture.kt\nandroidx/work/ListenableFutureKt$await$2$1\n*L\n1#1,91:1\n*E\n"})
    public static final class c implements Runnable {
        final /* synthetic */ n $cancellableContinuation;
        final /* synthetic */ p $this_await;

        public c(n nVar, p pVar) {
            this.$cancellableContinuation = nVar;
            this.$this_await = pVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                n nVar = this.$cancellableContinuation;
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                nVar.resumeWith(kotlin.Result.constructor-impl(this.$this_await.get()));
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    cause = th;
                }
                if (th instanceof CancellationException) {
                    this.$cancellableContinuation.cancel(cause);
                    return;
                }
                n nVar2 = this.$cancellableContinuation;
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                nVar2.resumeWith(kotlin.Result.constructor-impl(ResultKt.createFailure(cause)));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", "it", "", "invoke", "androidx/work/ListenableFutureKt$await$2$2"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListenableFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenableFuture.kt\nandroidx/work/ListenableFutureKt$await$2$2\n*L\n1#1,91:1\n*E\n"})
    static final class d extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ p $this_await;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p pVar) {
            super(1);
            this.$this_await = pVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Throwable th) {
            this.$this_await.cancel(false);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.token_refresh.HawkeyeMbpTokenUpdater", f = "HawkeyeMbpTokenUpdater.kt", i = {0, 0, 0, 0, 1, 1, 2, 2}, l = {123, 72, 74}, m = "sendAvailableTokensToExpiringBands", n = {"workManager", "$this$await$iv", "$i$f$await", "$i$f$suspendCancellableCoroutine", "workManager", "workInfoList", "workManager", "workInfoList"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class e extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.n(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "R", "run", "androidx/work/ListenableFutureKt$await$2$1"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListenableFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenableFuture.kt\nandroidx/work/ListenableFutureKt$await$2$1\n*L\n1#1,91:1\n*E\n"})
    public static final class f implements Runnable {
        final /* synthetic */ n $cancellableContinuation;
        final /* synthetic */ p $this_await;

        public f(n nVar, p pVar) {
            this.$cancellableContinuation = nVar;
            this.$this_await = pVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                n nVar = this.$cancellableContinuation;
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                nVar.resumeWith(kotlin.Result.constructor-impl(this.$this_await.get()));
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    cause = th;
                }
                if (th instanceof CancellationException) {
                    this.$cancellableContinuation.cancel(cause);
                    return;
                }
                n nVar2 = this.$cancellableContinuation;
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                nVar2.resumeWith(kotlin.Result.constructor-impl(ResultKt.createFailure(cause)));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", "it", "", "invoke", "androidx/work/ListenableFutureKt$await$2$2"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListenableFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenableFuture.kt\nandroidx/work/ListenableFutureKt$await$2$2\n*L\n1#1,91:1\n*E\n"})
    static final class g extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ p $this_await;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p pVar) {
            super(1);
            this.$this_await = pVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Throwable th) {
            this.$this_await.cancel(false);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.token_refresh.HawkeyeMbpTokenUpdater", f = "HawkeyeMbpTokenUpdater.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {123, 86}, m = "startTokenFetchingJob", n = {"mbpConfig", "workManager", "$this$await$iv", "$i$f$await", "$i$f$suspendCancellableCoroutine", "mbpConfig", "workManager", "workInfoList", "fetchingIntervalInSeconds"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0"}, v = 1)
    static final class h extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.o(null, null, this);
        }
    }

    public a(@NotNull hr.b<lr.a.b.a> bVar, @NotNull o oVar, @NotNull AuthenticationManager authenticationManager, @NotNull StickyEventBus stickyEventBus, @NotNull k kVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.token.e eVar, @NotNull iv.a aVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(bVar, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(kVar, "updateTokenCacheUseCase");
        Intrinsics.checkNotNullParameter(eVar, "uploadTokensToMbpsUseCase");
        Intrinsics.checkNotNullParameter(aVar, "isEnabledForMinAppVersionUseCase");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mbpConfigurationRepository = bVar;
        this.crashHelper = oVar;
        this.authenticationManager = authenticationManager;
        this.bus = stickyEventBus;
        this.updateTokenCacheUseCase = kVar;
        this.uploadTokensToMbpsUseCase = eVar;
        this.isEnabledForMinAppVersionUseCase = aVar;
        this.appContext = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        t0.k(this.appContext).c(HawkeyeTokenRefreshWorker.WORKER_TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(long fetchingIntervalInSeconds, t0 workManager) {
        Duration durationOfSeconds = Duration.ofSeconds(fetchingIntervalInSeconds);
        Intrinsics.checkNotNull(durationOfSeconds);
        workManager.f(new k0.a(HawkeyeTokenRefreshWorker.class, durationOfSeconds).a(HawkeyeTokenRefreshWorker.WORKER_TAG).b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m(long j, t0 t0Var, Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.c(), new b(j, t0Var, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011d, code lost:
    
        if (r7.g(r0) == r1) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(t0 t0Var, Continuation<? super Unit> continuation) throws Throwable {
        e eVar;
        List list;
        t0 t0Var2;
        List list2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.label = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objU = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.label;
        if (i2 != 0) {
            if (i2 == 1) {
                t0Var = (t0) eVar.L$0;
                ResultKt.throwOnFailure(objU);
            } else if (i2 == 2) {
                list2 = (List) eVar.L$1;
                t0Var2 = (t0) eVar.L$0;
                ResultKt.throwOnFailure(objU);
                list = list2;
                t0Var = t0Var2;
                com.disney.wdpro.hawkeye.domain.media.mbp.token.e eVar2 = this.uploadTokensToMbpsUseCase;
                eVar.L$0 = SpillingKt.nullOutSpilledVariable(t0Var);
                eVar.L$1 = SpillingKt.nullOutSpilledVariable(list);
                eVar.label = 3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objU);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objU);
        p pVarN = t0Var.n(HawkeyeTokenRefreshWorker.WORKER_TAG);
        Intrinsics.checkNotNullExpressionValue(pVarN, "getWorkInfosByTag(...)");
        if (!pVarN.isDone()) {
            eVar.L$0 = SpillingKt.nullOutSpilledVariable(t0Var);
            eVar.L$1 = pVarN;
            eVar.I$0 = 0;
            eVar.I$1 = 0;
            eVar.label = 1;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(eVar), 1);
            pVar.C();
            pVarN.addListener(new c(pVar, pVarN), androidx.work.k.INSTANCE);
            pVar.v(new d(pVarN));
            objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(eVar);
            }
            if (objU != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        try {
            objU = pVarN.get();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                throw e2;
            }
            throw cause;
        }
        list = (List) objU;
        Intrinsics.checkNotNull(list);
        List list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((s0) it.next()).c() != s0.c.CANCELLED) {
                        if (!list.isEmpty()) {
                            com.disney.wdpro.hawkeye.domain.media.mbp.token.e eVar3 = this.uploadTokensToMbpsUseCase;
                            eVar.L$0 = SpillingKt.nullOutSpilledVariable(t0Var);
                            eVar.L$1 = SpillingKt.nullOutSpilledVariable(list);
                            eVar.label = 3;
                        }
                        return coroutine_suspended;
                    }
                }
            }
        }
        k kVar = this.updateTokenCacheUseCase;
        eVar.L$0 = SpillingKt.nullOutSpilledVariable(t0Var);
        eVar.L$1 = SpillingKt.nullOutSpilledVariable(list);
        eVar.label = 2;
        if (kVar.a(eVar) != coroutine_suspended) {
            t0Var2 = t0Var;
            list2 = list;
            list = list2;
            t0Var = t0Var2;
            com.disney.wdpro.hawkeye.domain.media.mbp.token.e eVar4 = this.uploadTokensToMbpsUseCase;
            eVar.L$0 = SpillingKt.nullOutSpilledVariable(t0Var);
            eVar.L$1 = SpillingKt.nullOutSpilledVariable(list);
            eVar.label = 3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x015c, code lost:
    
        if (m(r7, r1, r3) == r4) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(lr.a.b.a aVar, t0 t0Var, Continuation<? super Unit> continuation) throws Throwable {
        h hVar;
        lr.a.b.a aVar2;
        long jA;
        t0 t0Var2 = t0Var;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i = hVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                hVar.label = i - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objU = hVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = hVar.label;
        if (i2 != 0) {
            if (i2 == 1) {
                t0Var2 = (t0) hVar.L$1;
                aVar2 = (lr.a.b.a) hVar.L$0;
                ResultKt.throwOnFailure(objU);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objU);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objU);
        p pVarN = t0Var2.n(HawkeyeTokenRefreshWorker.WORKER_TAG);
        Intrinsics.checkNotNullExpressionValue(pVarN, "getWorkInfosByTag(...)");
        if (!pVarN.isDone()) {
            aVar2 = aVar;
            hVar.L$0 = aVar2;
            hVar.L$1 = t0Var2;
            hVar.L$2 = pVarN;
            hVar.I$0 = 0;
            hVar.I$1 = 0;
            hVar.label = 1;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(hVar), 1);
            pVar.C();
            pVarN.addListener(new f(pVar, pVarN), androidx.work.k.INSTANCE);
            pVar.v(new g(pVarN));
            objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(hVar);
            }
            if (objU != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        try {
            objU = pVarN.get();
            aVar2 = aVar;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                throw e2;
            }
            throw cause;
        }
        List list = (List) objU;
        Intrinsics.checkNotNull(list);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((s0) it.next()).c().name());
        }
        CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            jA = aVar2.f().a();
            if (this.authenticationManager.isUserAuthenticated()) {
            }
            hVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
            hVar.L$1 = SpillingKt.nullOutSpilledVariable(t0Var2);
            hVar.L$2 = SpillingKt.nullOutSpilledVariable(list);
            hVar.J$0 = jA;
            hVar.label = 2;
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((s0) it2.next()).c() != s0.c.CANCELLED) {
                    if (list.isEmpty()) {
                        break;
                    }
                }
            }
            jA = aVar2.f().a();
            if (this.authenticationManager.isUserAuthenticated() || this.authenticationManager.getUserSwid() == null) {
                hVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                hVar.L$1 = SpillingKt.nullOutSpilledVariable(t0Var2);
                hVar.L$2 = SpillingKt.nullOutSpilledVariable(list);
                hVar.J$0 = jA;
                hVar.label = 2;
            } else {
                l(jA, t0Var2);
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object execute(@NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.b(), new C0101a(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
