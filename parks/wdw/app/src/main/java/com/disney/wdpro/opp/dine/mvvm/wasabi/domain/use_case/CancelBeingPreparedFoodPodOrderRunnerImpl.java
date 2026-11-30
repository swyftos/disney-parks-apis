package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import oq.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderRunnerImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderRunner;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCase;", "useCase", "Loq/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCase;Loq/b;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_ID, "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderCallback;", "callback", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cancel", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderCallback;)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/CancelBeingPreparedFoodPodOrderUseCase;", "Loq/b;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelBeingPreparedFoodPodOrderRunnerImpl implements CancelBeingPreparedFoodPodOrderRunner {
    public static final int $stable = 8;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final p0 scope;

    @NotNull
    private final CancelBeingPreparedFoodPodOrderUseCase useCase;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1", f = "CancelBeingPreparedFoodPodOrderRunnerImpl.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CancelBeingPreparedFoodPodOrderCallback $callback;
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, CancelBeingPreparedFoodPodOrderCallback cancelBeingPreparedFoodPodOrderCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$orderId = str;
            this.$callback = cancelBeingPreparedFoodPodOrderCallback;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CancelBeingPreparedFoodPodOrderRunnerImpl.this.new AnonymousClass1(this.$orderId, this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarIo = CancelBeingPreparedFoodPodOrderRunnerImpl.this.dispatcherProvider.io();
                CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1 cancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1 = new CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1(CancelBeingPreparedFoodPodOrderRunnerImpl.this, this.$orderId, null);
                this.label = 1;
                obj = i.g(l0VarIo, cancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object obj2 = ((Result) obj).unbox-impl();
            CancelBeingPreparedFoodPodOrderCallback cancelBeingPreparedFoodPodOrderCallback = this.$callback;
            Throwable th = Result.exceptionOrNull-impl(obj2);
            if (th == null) {
                cancelBeingPreparedFoodPodOrderCallback.onResult(true, null);
            } else {
                cancelBeingPreparedFoodPodOrderCallback.onResult(false, th);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CancelBeingPreparedFoodPodOrderRunnerImpl(@NotNull CancelBeingPreparedFoodPodOrderUseCase cancelBeingPreparedFoodPodOrderUseCase, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(cancelBeingPreparedFoodPodOrderUseCase, "useCase");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.useCase = cancelBeingPreparedFoodPodOrderUseCase;
        this.dispatcherProvider = bVar;
        this.scope = q0.a(b3.b((f2) null, 1, (Object) null).plus(bVar.main()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunner
    public void cancel(@NotNull String orderId, @NotNull CancelBeingPreparedFoodPodOrderCallback callback) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(callback, "callback");
        i.d(this.scope, (CoroutineContext) null, (r0) null, new AnonymousClass1(orderId, callback, null), 3, (Object) null);
    }
}
