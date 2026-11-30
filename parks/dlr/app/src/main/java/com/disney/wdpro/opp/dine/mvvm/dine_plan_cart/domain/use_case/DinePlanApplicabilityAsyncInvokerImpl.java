package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DinePlanApplicabilityError;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DinePlanApplicabilityWrapper;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseDinePlanModule;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.squareup.otto.StickyEventBus;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityAsyncInvokerImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityAsyncInvoker;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;", "dinePlanApplicabilityUseCase", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/squareup/otto/StickyEventBus;", "bus", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "stickyListenerIds", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/squareup/otto/StickyEventBus;Ljava/util/Set;Lyp/b;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/squareup/otto/StickyEventBus;", "Ljava/util/Set;", "Lyp/b;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanApplicabilityAsyncInvokerImpl implements DinePlanApplicabilityAsyncInvoker {
    public static final int $stable = 8;

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final DinePlanApplicabilityUseCase dinePlanApplicabilityUseCase;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final p0 scope;

    @NotNull
    private final Set<String> stickyListenerIds;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvokerImpl$invoke$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvokerImpl$invoke$1", f = "DinePlanApplicabilityAsyncInvoker.kt", i = {1, 1}, l = {53, 65}, m = "invokeSuspend", n = {"wrapper", "event"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDinePlanApplicabilityAsyncInvoker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlanApplicabilityAsyncInvoker.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityAsyncInvokerImpl$invoke$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvokerImpl$invoke$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvokerImpl$invoke$1$1", f = "DinePlanApplicabilityAsyncInvoker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00001 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ DinePlanApplicabilityEvent $event;
            int label;
            final /* synthetic */ DinePlanApplicabilityAsyncInvokerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00001(DinePlanApplicabilityAsyncInvokerImpl dinePlanApplicabilityAsyncInvokerImpl, DinePlanApplicabilityEvent dinePlanApplicabilityEvent, Continuation<? super C00001> continuation) {
                super(2, continuation);
                this.this$0 = dinePlanApplicabilityAsyncInvokerImpl;
                this.$event = dinePlanApplicabilityEvent;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00001(this.this$0, this.$event, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.bus.postSticky(this.$event, this.this$0.stickyListenerIds);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DinePlanApplicabilityAsyncInvokerImpl.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x008a, code lost:
        
            if (kotlinx.coroutines.i.g(r3, r4, r7) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            DinePlanApplicabilityWrapper dinePlanApplicabilityWrapper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DinePlanApplicabilityUseCase dinePlanApplicabilityUseCase = DinePlanApplicabilityAsyncInvokerImpl.this.dinePlanApplicabilityUseCase;
                    this.label = 1;
                    obj = dinePlanApplicabilityUseCase.invoke(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                dinePlanApplicabilityWrapper = (DinePlanApplicabilityWrapper) obj;
            } catch (Exception e) {
                dinePlanApplicabilityWrapper = new DinePlanApplicabilityWrapper(false, new DinePlanApplicabilityError(DinePlanApplicabilityAsyncInvokerImpl.this.copyProvider.getCartDDPBannerErrorTitle(), DinePlanApplicabilityAsyncInvokerImpl.this.copyProvider.getCartDDPBannerErrorMessage()), e);
            }
            DinePlanApplicabilityEvent dinePlanApplicabilityEvent = new DinePlanApplicabilityEvent();
            dinePlanApplicabilityEvent.setResult(dinePlanApplicabilityWrapper);
            l0 l0VarMain = DinePlanApplicabilityAsyncInvokerImpl.this.dispatcherProvider.main();
            C00001 c00001 = new C00001(DinePlanApplicabilityAsyncInvokerImpl.this, dinePlanApplicabilityEvent, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(dinePlanApplicabilityWrapper);
            this.L$1 = SpillingKt.nullOutSpilledVariable(dinePlanApplicabilityEvent);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DinePlanApplicabilityAsyncInvokerImpl(@NotNull DinePlanApplicabilityUseCase dinePlanApplicabilityUseCase, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull StickyEventBus stickyEventBus, @Named(ReviewAndPurchaseDinePlanModule.REVIEW_AND_PURCHASE_STICKY_LISTENER_IDS) @NotNull Set<String> set, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(dinePlanApplicabilityUseCase, "dinePlanApplicabilityUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(set, "stickyListenerIds");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.dinePlanApplicabilityUseCase = dinePlanApplicabilityUseCase;
        this.copyProvider = mobileOrderCopyProvider;
        this.bus = stickyEventBus;
        this.stickyListenerIds = set;
        this.dispatcherProvider = bVar;
        this.scope = q0.a(b3.b((f2) null, 1, (Object) null).plus(bVar.io()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvoker
    public void invoke() {
        i.d(this.scope, (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
