package com.disney.wdpro.opp.dine.mvvm.router.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.router.domain.use_case.ActiveOrdersUseCase;
import com.disney.wdpro.opp.dine.mvvm.router.domain.use_case.entity.ActiveOrderResultWrapper;
import com.disney.wdpro.opp.dine.mvvm.router.presentation.di.MobileOrderRouterActivityModule;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel;", "Landroidx/lifecycle/r1;", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/ActiveOrdersUseCase;", "activeOrdersUseCase", "<init>", "(Lyp/b;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/ActiveOrdersUseCase;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigateToOrdersList", "()V", "navigateToLocationsList", "init", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/ActiveOrdersUseCase;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents;", "routerEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getRouterEvents", "()Landroidx/lifecycle/m0;", "routerEvents", "MobileOrderRouterEvents", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderRouterViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final ActiveOrdersUseCase activeOrdersUseCase;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderRouterEvents> routerEventMutableLiveData;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "NavigateToLocationsList", "NavigateToOrdersList", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents$NavigateToLocationsList;", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents$NavigateToOrdersList;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderRouterEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents$NavigateToLocationsList;", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToLocationsList extends MobileOrderRouterEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToLocationsList INSTANCE = new NavigateToLocationsList();

            private NavigateToLocationsList() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents$NavigateToOrdersList;", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToOrdersList extends MobileOrderRouterEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToOrdersList INSTANCE = new NavigateToOrdersList();

            private NavigateToOrdersList() {
                super(null);
            }
        }

        public /* synthetic */ MobileOrderRouterEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderRouterEvents() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterViewModel$init$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterViewModel$init$1", f = "MobileOrderRouterViewModel.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderRouterViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (MobileOrderRouterViewModel.this.liveConfigurations.isOrderHistoryNavigationEnabled()) {
                    ActiveOrdersUseCase activeOrdersUseCase = MobileOrderRouterViewModel.this.activeOrdersUseCase;
                    this.label = 1;
                    obj = activeOrdersUseCase.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    MobileOrderRouterViewModel.this.navigateToLocationsList();
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ActiveOrderResultWrapper activeOrderResultWrapper = (ActiveOrderResultWrapper) obj;
            if (activeOrderResultWrapper.getError() == null && activeOrderResultWrapper.getHasActiveOrder()) {
                MobileOrderRouterViewModel.this.navigateToOrdersList();
            } else {
                MobileOrderRouterViewModel.this.navigateToLocationsList();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderRouterViewModel(@Named(MobileOrderRouterActivityModule.MO_ROUTER_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull ActiveOrdersUseCase activeOrdersUseCase) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(activeOrdersUseCase, "activeOrdersUseCase");
        this.dispatcherProvider = bVar;
        this.liveConfigurations = mobileOrderLiveConfigurations;
        this.activeOrdersUseCase = activeOrdersUseCase;
        this.routerEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToLocationsList() {
        this.routerEventMutableLiveData.postValue(MobileOrderRouterEvents.NavigateToLocationsList.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToOrdersList() {
        this.routerEventMutableLiveData.postValue(MobileOrderRouterEvents.NavigateToOrdersList.INSTANCE);
    }

    @NotNull
    public final m0<MobileOrderRouterEvents> getRouterEvents() {
        return this.routerEventMutableLiveData;
    }

    public final void init() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(null), 2, (Object) null);
    }
}
