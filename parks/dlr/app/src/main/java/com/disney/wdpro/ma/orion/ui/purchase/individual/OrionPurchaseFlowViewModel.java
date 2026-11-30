package com.disney.wdpro.ma.orion.ui.purchase.individual;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidator;", "introScreenNavigationValidator", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidator;)V", "", "startFlow", "()V", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidator;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPurchaseFlowViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final OrionIntroScreenNavigationValidator introScreenNavigationValidator;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState;", "", "<init>", "()V", "GoToIntro", "GoToEligibility", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState$GoToEligibility;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState$GoToIntro;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState$GoToEligibility;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GoToEligibility extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final GoToEligibility INSTANCE = new GoToEligibility();

            private GoToEligibility() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState$GoToIntro;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionPurchaseFlowViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GoToIntro extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final GoToIntro INSTANCE = new GoToIntro();

            private GoToIntro() {
                super(null);
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.individual.OrionPurchaseFlowViewModel$startFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.individual.OrionPurchaseFlowViewModel$startFlow$1", f = "OrionPurchaseFlowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPurchaseFlowViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (OrionPurchaseFlowViewModel.this.introScreenNavigationValidator.hasSeen()) {
                OrionPurchaseFlowViewModel.this._state.setValue(UiState.GoToEligibility.INSTANCE);
            } else {
                OrionPurchaseFlowViewModel.this.introScreenNavigationValidator.markAsSeen();
                OrionPurchaseFlowViewModel.this._state.setValue(UiState.GoToIntro.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPurchaseFlowViewModel(@NotNull OrionIntroScreenNavigationValidator orionIntroScreenNavigationValidator) {
        Intrinsics.checkNotNullParameter(orionIntroScreenNavigationValidator, "introScreenNavigationValidator");
        this.introScreenNavigationValidator = orionIntroScreenNavigationValidator;
        this._state = new r0<>();
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void startFlow() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
