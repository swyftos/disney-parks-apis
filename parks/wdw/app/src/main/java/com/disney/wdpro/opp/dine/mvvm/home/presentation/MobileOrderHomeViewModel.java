package com.disney.wdpro.opp.dine.mvvm.home.presentation;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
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
import oq.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001-B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J!\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020$0)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "crashHelper", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "dao", "Loq/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;Loq/b;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cleanArrivalWindowsCache", "()V", "Landroidx/lifecycle/e0;", "owner", "onCreate", "(Landroidx/lifecycle/e0;)V", "onDestroy", "onResume", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isMapView", "isDeeplink", "initIfAuthorized", "(ZZ)V", "needToPopListFragment", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "Loq/b;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;", "homeEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "popHomeListFragmentFromStack", "Z", "Landroidx/lifecycle/m0;", "getHomeEvents", "()Landroidx/lifecycle/m0;", "homeEvents", "MobileOrderHomeEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeViewModel extends r1 implements DefaultLifecycleObserver {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final OppCrashHelper crashHelper;

    @NotNull
    private final HomeScreenDao dao;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderHomeEvent> homeEventMutableLiveData;
    private boolean popHomeListFragmentFromStack;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "FinishFlow", "StartList", "StartMap", "PopFragment", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$FinishFlow;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$PopFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$StartList;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$StartMap;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderHomeEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$FinishFlow;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class FinishFlow extends MobileOrderHomeEvent {
            public static final int $stable = 0;

            @NotNull
            public static final FinishFlow INSTANCE = new FinishFlow();

            private FinishFlow() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$PopFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PopFragment extends MobileOrderHomeEvent {
            public static final int $stable = 0;

            @NotNull
            public static final PopFragment INSTANCE = new PopFragment();

            private PopFragment() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$StartList;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class StartList extends MobileOrderHomeEvent {
            public static final int $stable = 0;

            @NotNull
            public static final StartList INSTANCE = new StartList();

            private StartList() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent$StartMap;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class StartMap extends MobileOrderHomeEvent {
            public static final int $stable = 0;

            @NotNull
            public static final StartMap INSTANCE = new StartMap();

            private StartMap() {
                super(null);
            }
        }

        public /* synthetic */ MobileOrderHomeEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderHomeEvent() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeViewModel$cleanArrivalWindowsCache$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeViewModel$cleanArrivalWindowsCache$1", f = "MobileOrderHomeViewModel.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HomeScreenDao homeScreenDao = MobileOrderHomeViewModel.this.dao;
                this.label = 1;
                if (homeScreenDao.cleanArrivalWindows(this) == coroutine_suspended) {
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

    @Inject
    public MobileOrderHomeViewModel(@NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository, @NotNull AuthenticationManager authenticationManager, @NotNull OppCrashHelper oppCrashHelper, @NotNull HomeScreenDao homeScreenDao, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(homeScreenDao, "dao");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.filtersRepository = mobileOrderFiltersRepository;
        this.authenticationManager = authenticationManager;
        this.crashHelper = oppCrashHelper;
        this.dao = homeScreenDao;
        this.dispatcherProvider = bVar;
        this.homeEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final void cleanArrivalWindowsCache() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    public static /* synthetic */ void initIfAuthorized$default(MobileOrderHomeViewModel mobileOrderHomeViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        mobileOrderHomeViewModel.initIfAuthorized(z, z2);
    }

    @NotNull
    public final m0<MobileOrderHomeEvent> getHomeEvents() {
        return this.homeEventMutableLiveData;
    }

    public final void initIfAuthorized(boolean isMapView, boolean isDeeplink) {
        if (!this.authenticationManager.isUserAuthenticated()) {
            if (isDeeplink) {
                this.crashHelper.recordDeepLinkRestaurantsListErrorEvent();
            }
            this.homeEventMutableLiveData.setValue(MobileOrderHomeEvent.FinishFlow.INSTANCE);
        } else if (isMapView) {
            this.homeEventMutableLiveData.setValue(MobileOrderHomeEvent.StartMap.INSTANCE);
        } else {
            this.homeEventMutableLiveData.setValue(MobileOrderHomeEvent.StartList.INSTANCE);
        }
    }

    public final void needToPopListFragment() {
        this.popHomeListFragmentFromStack = true;
    }

    public void onCreate(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        cleanArrivalWindowsCache();
        super.onCreate(owner);
    }

    public void onDestroy(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        MobileOrderFiltersRepository mobileOrderFiltersRepository = this.filtersRepository;
        mobileOrderFiltersRepository.toggleFilter(MobileOrderFilterId.AS_SOON_AS_POSSIBLE.getId());
        mobileOrderFiltersRepository.reset();
    }

    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.popHomeListFragmentFromStack) {
            this.popHomeListFragmentFromStack = false;
            this.homeEventMutableLiveData.setValue(MobileOrderHomeEvent.PopFragment.INSTANCE);
        }
        super.onResume(owner);
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
