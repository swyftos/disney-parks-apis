package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.IsGuestOnPropertyUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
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
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import oq.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "useCases", "Loq/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;Loq/b;)V", "Lkotlinx/coroutines/f2;", "recenterMap", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "Loq/b;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel$MobileOrderHomeMapWidgetEvents;", "mapWidgetEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getMapWidgetEvents", "()Landroidx/lifecycle/m0;", "mapWidgetEvents", "MobileOrderHomeMapWidgetEvents", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeMapWidgetViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderHomeMapWidgetEvents> mapWidgetEventsMutableLiveData;

    @NotNull
    private final MobileOrderHomeUseCases useCases;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel$MobileOrderHomeMapWidgetEvents;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "RecenterMap", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel$MobileOrderHomeMapWidgetEvents$RecenterMap;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderHomeMapWidgetEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel$MobileOrderHomeMapWidgetEvents$RecenterMap;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel$MobileOrderHomeMapWidgetEvents;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class RecenterMap extends MobileOrderHomeMapWidgetEvents {
            public static final int $stable = 0;

            @NotNull
            public static final RecenterMap INSTANCE = new RecenterMap();

            private RecenterMap() {
                super(null);
            }
        }

        public /* synthetic */ MobileOrderHomeMapWidgetEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderHomeMapWidgetEvents() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetViewModel$recenterMap$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetViewModel$recenterMap$1", f = "MobileOrderHomeMapWidgetViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeMapWidgetViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarMain = MobileOrderHomeMapWidgetViewModel.this.dispatcherProvider.main();
                MobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1 mobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1 = new MobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1(MobileOrderHomeMapWidgetViewModel.this, null);
                this.label = 1;
                obj = i.g(l0VarMain, mobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((IsGuestOnPropertyUseCase.OnPropertyResult) obj).isOnProperty()) {
                MobileOrderHomeMapWidgetViewModel.this.mapWidgetEventsMutableLiveData.postValue(MobileOrderHomeMapWidgetEvents.RecenterMap.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderHomeMapWidgetViewModel(@NotNull MobileOrderHomeUseCases mobileOrderHomeUseCases, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(mobileOrderHomeUseCases, "useCases");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.useCases = mobileOrderHomeUseCases;
        this.dispatcherProvider = bVar;
        this.mapWidgetEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    @NotNull
    public final m0<MobileOrderHomeMapWidgetEvents> getMapWidgetEvents() {
        return this.mapWidgetEventsMutableLiveData;
    }

    @NotNull
    public final f2 recenterMap() {
        return i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(null), 2, (Object) null);
    }
}
