package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.analytics.BottomNavigationAnalytics;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.AtHomeFoundationViewState;
import com.go.disney.flutter.listeners.AuthTokenListener;
import javax.inject.Inject;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeFoundationActivityViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0016\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001c\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeFoundationActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "bottomNavigationAnalytics", "Lcom/go/disney/disneycruise/athome/analytics/BottomNavigationAnalytics;", "authTokenStore", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/athome/analytics/BottomNavigationAnalytics;Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;Lkotlinx/coroutines/CoroutineDispatcher;)V", "atHomeFoundationState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomeFoundationViewState;", "getAtHomeFoundationState", "()Landroidx/lifecycle/MutableLiveData;", "currentTabId", "", "authTokenListener", "Lcom/go/disney/flutter/listeners/AuthTokenListener;", "onTabItemTapped", "", "tabId", "navButtonTapped", "", "getTabValueFromTabId", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "getAccessToken", AnalyticsConstants.LOW_TRUST_NAME, "setAccessTokenReady", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeFoundationActivityViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<AtHomeFoundationViewState> atHomeFoundationState;
    private AuthTokenListener authTokenListener;
    private final AuthTokenStore authTokenStore;
    private final BottomNavigationAnalytics bottomNavigationAnalytics;
    private int currentTabId;
    private final CoroutineDispatcher dispatcher;

    /* JADX INFO: compiled from: AtHomeFoundationActivityViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TabValue.values().length];
            try {
                iArr[TabValue.DASHBOARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TabValue.MY_PLANS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TabValue.EXPLORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TabValue.MORE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ AtHomeFoundationActivityViewModel(BottomNavigationAnalytics bottomNavigationAnalytics, AuthTokenStore authTokenStore, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bottomNavigationAnalytics, authTokenStore, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    @Inject
    public AtHomeFoundationActivityViewModel(BottomNavigationAnalytics bottomNavigationAnalytics, AuthTokenStore authTokenStore, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(bottomNavigationAnalytics, "bottomNavigationAnalytics");
        Intrinsics.checkNotNullParameter(authTokenStore, "authTokenStore");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.bottomNavigationAnalytics = bottomNavigationAnalytics;
        this.authTokenStore = authTokenStore;
        this.dispatcher = coroutineDispatcher;
        this.atHomeFoundationState = new MutableLiveData<>();
    }

    public final MutableLiveData<AtHomeFoundationViewState> getAtHomeFoundationState() {
        return this.atHomeFoundationState;
    }

    public final void onTabItemTapped(int tabId, boolean navButtonTapped) {
        this.currentTabId = tabId;
        TabValue tabValueFromTabId = getTabValueFromTabId(tabId);
        if (tabValueFromTabId != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[tabValueFromTabId.ordinal()];
            if (i == 1) {
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavDashboardAction();
                }
                this.atHomeFoundationState.setValue(new AtHomeFoundationViewState.DashboardTabState(tabId));
                return;
            }
            if (i == 2) {
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavMyPlansAction();
                }
                this.atHomeFoundationState.setValue(new AtHomeFoundationViewState.MyPlansTabState(tabId));
            } else if (i == 3) {
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavExploreAction();
                }
                this.atHomeFoundationState.setValue(new AtHomeFoundationViewState.ExploreTabState(tabId));
            } else {
                if (i != 4) {
                    return;
                }
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavMoreAction();
                }
                this.atHomeFoundationState.setValue(new AtHomeFoundationViewState.MoreTabState(tabId));
            }
        }
    }

    private final TabValue getTabValueFromTabId(int tabId) {
        for (TabValue tabValue : TabValue.values()) {
            if (tabValue.getTabId() == tabId) {
                return tabValue;
            }
        }
        return null;
    }

    public final void getAccessToken(boolean isLowTrust, AuthTokenListener authTokenListener) {
        Intrinsics.checkNotNullParameter(authTokenListener, "authTokenListener");
        this.authTokenListener = authTokenListener;
        if (isLowTrust) {
            return;
        }
        setAccessTokenReady();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationActivityViewModel$setAccessTokenReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeFoundationActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationActivityViewModel$setAccessTokenReady$1", f = "AtHomeFoundationActivityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeFoundationActivityViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String accessToken = AtHomeFoundationActivityViewModel.this.authTokenStore.getAccessToken();
                AuthTokenListener authTokenListener = AtHomeFoundationActivityViewModel.this.authTokenListener;
                if (authTokenListener != null) {
                    authTokenListener.onAuthTokenReady(accessToken);
                }
                AtHomeFoundationActivityViewModel.this.authTokenListener = null;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void setAccessTokenReady() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }
}
