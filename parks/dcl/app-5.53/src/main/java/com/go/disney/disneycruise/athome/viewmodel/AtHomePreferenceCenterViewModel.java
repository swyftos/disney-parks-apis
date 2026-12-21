package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManager;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.UMUtils;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.AtHomePreferenceCenterViewState;
import com.go.disney.disneycruise.braze.BrazeUserAttribute;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewRM;
import com.go.disney.disneycruise.common.adapter.ToggleViewRM;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001=B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0002J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u001a\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001fH\u0002J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001fH\u0002J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020+H\u0002J\u001e\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010/\u001a\u00020-H\u0002J\u000e\u00100\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020\u001b2\u0006\u00102\u001a\u000203H\u0002J\u000e\u00105\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u00106\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u001f2\u0006\u00102\u001a\u000203J\b\u00108\u001a\u00020\u001bH\u0014J\u0006\u00109\u001a\u00020\u001bJ\u0018\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u0002032\u0006\u0010<\u001a\u000203H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006>"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel;", "Landroidx/lifecycle/ViewModel;", "preferenceCenterDataManager", "Lcom/go/disney/disneycruise/athome/data/preferencecenter/PreferenceCenterDataManager;", "universalNotificationWrapper", "Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;", "umManager", "Lcom/go/disney/disneycruise/athome/um/UMManager;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/data/preferencecenter/PreferenceCenterDataManager;Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;Lcom/go/disney/disneycruise/athome/um/UMManager;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "umSubscriptionsList", "", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "atHomePreferenceCenterViewState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState;", "getAtHomePreferenceCenterViewState", "Landroidx/lifecycle/LiveData;", "getGetAtHomePreferenceCenterViewState", "()Landroidx/lifecycle/LiveData;", "updatePreferenceCenterUIState", "", "state", "setLoadingState", "showCloseButton", "", "setLoadedState", "toggleState", "setErrorState", "withRetry", "setUMSubscriptionState", "isEnabled", "isLoading", "getListForState", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "viewState", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State;", "findIndexByType", "", "list", "viewType", "getUMSubscriptionState", "disableSubscription", "toggleTitle", "", "enableSubscriptionList", "errorBannerRetry", "onToggleChange", "isChecked", "onCleared", "trackState", "trackToggleAction", "toggleName", OnBoardMetricsAnalyticsConstants.ACTION, "State", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomePreferenceCenterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomePreferenceCenterViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,236:1\n1872#2,3:237\n*S KotlinDebug\n*F\n+ 1 AtHomePreferenceCenterViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel\n*L\n120#1:237,3\n*E\n"})
public final class AtHomePreferenceCenterViewModel extends ViewModel {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;
    private MutableLiveData<AtHomePreferenceCenterViewState> atHomePreferenceCenterViewState;
    private final CoroutineScope coroutineScope;
    private final PreferenceCenterDataManager preferenceCenterDataManager;
    private final ResourceProvider resourceProvider;
    private final UMManager umManager;
    private Collection<SubscriptionList> umSubscriptionsList;
    private final UniversalNotificationWrapper universalNotificationWrapper;

    @Inject
    public AtHomePreferenceCenterViewModel(PreferenceCenterDataManager preferenceCenterDataManager, UniversalNotificationWrapper universalNotificationWrapper, UMManager uMManager, ResourceProvider resourceProvider, AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(preferenceCenterDataManager, "preferenceCenterDataManager");
        Intrinsics.checkNotNullParameter(universalNotificationWrapper, "universalNotificationWrapper");
        Intrinsics.checkNotNullParameter(uMManager, "umManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.preferenceCenterDataManager = preferenceCenterDataManager;
        this.universalNotificationWrapper = universalNotificationWrapper;
        this.umManager = uMManager;
        this.resourceProvider = resourceProvider;
        this.atHomeAnalytics = atHomeAnalytics;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.atHomePreferenceCenterViewState = new MutableLiveData<>();
    }

    public final LiveData<AtHomePreferenceCenterViewState> getGetAtHomePreferenceCenterViewState() {
        return this.atHomePreferenceCenterViewState;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updatePreferenceCenterUIState(AtHomePreferenceCenterViewState state) throws NoWhenBranchMatchedException {
        if (state instanceof AtHomePreferenceCenterViewState.ToggleStateError) {
            this.atHomePreferenceCenterViewState.setValue(state);
            return;
        }
        if (state instanceof AtHomePreferenceCenterViewState.UMSubscriptionStateIsLoading) {
            this.atHomePreferenceCenterViewState.setValue(state);
        } else if (state instanceof AtHomePreferenceCenterViewState.UMSubscriptionStateLoaded) {
            this.atHomePreferenceCenterViewState.setValue(state);
        } else {
            if (!(state instanceof AtHomePreferenceCenterViewState.UMSubscriptionStateChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            this.atHomePreferenceCenterViewState.setValue(state);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setLoadingState(boolean showCloseButton) throws NoWhenBranchMatchedException {
        updatePreferenceCenterUIState(new AtHomePreferenceCenterViewState.UMSubscriptionStateIsLoading(getListForState(new State.UMSubscriptionLoading(showCloseButton))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setLoadedState(boolean toggleState) throws NoWhenBranchMatchedException {
        updatePreferenceCenterUIState(new AtHomePreferenceCenterViewState.UMSubscriptionStateLoaded(getListForState(new State.UMSubscriptionLoaded(toggleState, false, 2, null))));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void setErrorState$default(AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel, boolean z, boolean z2, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z2 = false;
        }
        atHomePreferenceCenterViewModel.setErrorState(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setErrorState(boolean withRetry, boolean toggleState) throws NoWhenBranchMatchedException {
        updatePreferenceCenterUIState(new AtHomePreferenceCenterViewState.ToggleStateError(withRetry, getListForState(new State.Error(toggleState, withRetry))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setUMSubscriptionState(boolean isEnabled, boolean isLoading) throws NoWhenBranchMatchedException {
        updatePreferenceCenterUIState(new AtHomePreferenceCenterViewState.UMSubscriptionStateChanged(getListForState(new State.UMSubscriptionChanged(isEnabled, isLoading))));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<RecyclerViewType> getListForState(State viewState) throws NoWhenBranchMatchedException {
        List<RecyclerViewType> listBuildListOfRecyclerModels = this.preferenceCenterDataManager.buildListOfRecyclerModels();
        Intrinsics.checkNotNull(listBuildListOfRecyclerModels, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.commons.adapter.RecyclerViewType>");
        List<RecyclerViewType> listAsMutableList = TypeIntrinsics.asMutableList(listBuildListOfRecyclerModels);
        if (viewState instanceof State.UMSubscriptionLoading) {
            State.UMSubscriptionLoading uMSubscriptionLoading = (State.UMSubscriptionLoading) viewState;
            if (uMSubscriptionLoading.getShowCloseButton()) {
                RecyclerViewType recyclerViewType = listAsMutableList.get(findIndexByType(listAsMutableList, 106));
                Intrinsics.checkNotNull(recyclerViewType, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.CommonLottieViewRM");
                ((CommonLottieViewRM) recyclerViewType).setWithCloseButton(uMSubscriptionLoading.getShowCloseButton());
            }
            listAsMutableList.remove(findIndexByType(listAsMutableList, 107));
            return listAsMutableList;
        }
        if (viewState instanceof State.UMSubscriptionLoaded) {
            int iFindIndexByType = findIndexByType(listAsMutableList, 107);
            RecyclerViewType recyclerViewType2 = listAsMutableList.get(iFindIndexByType);
            Intrinsics.checkNotNull(recyclerViewType2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.ToggleViewRM");
            ToggleViewRM toggleViewRM = (ToggleViewRM) recyclerViewType2;
            toggleViewRM.setShowToggleFadeInAnimation(true);
            if (((State.UMSubscriptionLoaded) viewState).getToggleState()) {
                toggleViewRM.setState(true);
            }
            listAsMutableList.set(iFindIndexByType, toggleViewRM);
            listAsMutableList.remove(findIndexByType(listAsMutableList, 110));
            return listAsMutableList;
        }
        if (viewState instanceof State.Error) {
            State.Error error = (State.Error) viewState;
            if (error.getWithRetry()) {
                listAsMutableList.remove(findIndexByType(listAsMutableList, 107));
            } else {
                int iFindIndexByType2 = findIndexByType(listAsMutableList, 107);
                RecyclerViewType recyclerViewType3 = listAsMutableList.get(iFindIndexByType2);
                Intrinsics.checkNotNull(recyclerViewType3, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.ToggleViewRM");
                ToggleViewRM toggleViewRM2 = (ToggleViewRM) recyclerViewType3;
                toggleViewRM2.setState(error.getToggleState());
                listAsMutableList.set(iFindIndexByType2, toggleViewRM2);
            }
            listAsMutableList.remove(findIndexByType(listAsMutableList, 110));
            return listAsMutableList;
        }
        if (!(viewState instanceof State.UMSubscriptionChanged)) {
            throw new NoWhenBranchMatchedException();
        }
        listAsMutableList.remove(findIndexByType(listAsMutableList, 110));
        int iFindIndexByType3 = findIndexByType(listAsMutableList, 107);
        RecyclerViewType recyclerViewType4 = listAsMutableList.get(iFindIndexByType3);
        Intrinsics.checkNotNull(recyclerViewType4, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.ToggleViewRM");
        ToggleViewRM toggleViewRM3 = (ToggleViewRM) recyclerViewType4;
        State.UMSubscriptionChanged uMSubscriptionChanged = (State.UMSubscriptionChanged) viewState;
        toggleViewRM3.setState(uMSubscriptionChanged.isEnabled());
        toggleViewRM3.setEnable(!uMSubscriptionChanged.isLoading());
        listAsMutableList.set(iFindIndexByType3, toggleViewRM3);
        return listAsMutableList;
    }

    private final int findIndexByType(List<RecyclerViewType> list, int viewType) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((RecyclerViewType) obj).getViewType() == viewType) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public final void getUMSubscriptionState(boolean showCloseButton) {
        setLoadingState(showCloseButton);
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C05161(new Ref.BooleanRef(), null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$getUMSubscriptionState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$getUMSubscriptionState$1", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {133, 139, 141, 145}, m = "invokeSuspend", n = {}, s = {})
    static final class C05161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $isSubscriptionEnabled;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05161(Ref.BooleanRef booleanRef, Continuation<? super C05161> continuation) {
            super(2, continuation);
            this.$isSubscriptionEnabled = booleanRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomePreferenceCenterViewModel.this.new C05161(this.$isSubscriptionEnabled, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r10, r1, r9) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r10, r1, r9) == r0) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    atHomePreferenceCenterViewModel = AtHomePreferenceCenterViewModel.this;
                    CoroutineDispatcher io = Dispatchers.getIO();
                    C00101 c00101 = new C00101(AtHomePreferenceCenterViewModel.this, null);
                    this.L$0 = atHomePreferenceCenterViewModel;
                    this.label = 1;
                    obj = BuildersKt.withContext(io, c00101, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    atHomePreferenceCenterViewModel = (AtHomePreferenceCenterViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2 && i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                atHomePreferenceCenterViewModel.umSubscriptionsList = (Collection) obj;
                Collection<SubscriptionList> collection = AtHomePreferenceCenterViewModel.this.umSubscriptionsList;
                if (collection != null) {
                    Ref.BooleanRef booleanRef = this.$isSubscriptionEnabled;
                    AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel2 = AtHomePreferenceCenterViewModel.this;
                    UMUtils uMUtils = UMUtils.INSTANCE;
                    if (uMUtils.isRecommendationsAndOffersSubscribed(collection)) {
                        booleanRef.element = uMUtils.isRecommendationsAndOffersEnabled(collection);
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1 atHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1 = new AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1(atHomePreferenceCenterViewModel2, booleanRef, null);
                        this.L$0 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(main, atHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$2 atHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$2 = new AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$2(atHomePreferenceCenterViewModel2, null);
                        this.L$0 = null;
                        this.label = 3;
                    }
                }
            } catch (Exception unused) {
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(AtHomePreferenceCenterViewModel.this, null);
                this.L$0 = null;
                this.label = 4;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$1", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Collection<? extends SubscriptionList>>, Object> {
            int label;
            final /* synthetic */ AtHomePreferenceCenterViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00101(AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel, Continuation<? super C00101> continuation) {
                super(2, continuation);
                this.this$0 = atHomePreferenceCenterViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00101(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Collection<SubscriptionList>> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return this.this$0.umManager.fetchNotificationPreferencesByTag(ResourceProvider.getString$default(this.this$0.resourceProvider, R.string.umSwidTag, null, 2, null)).get();
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$3", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AtHomePreferenceCenterViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = atHomePreferenceCenterViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AtHomePreferenceCenterViewModel.setErrorState$default(this.this$0, true, false, 2, null);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$disableSubscription$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$disableSubscription$1", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {155, 164, 170}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $toggleTitle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$toggleTitle = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomePreferenceCenterViewModel.this.new AnonymousClass1(this.$toggleTitle, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r6, r7, r9) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r10, r1, r9) == r0) goto L24;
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
                    CoroutineDispatcher io = Dispatchers.getIO();
                    AtHomePreferenceCenterViewModel$disableSubscription$1$subscriptionDisabled$1 atHomePreferenceCenterViewModel$disableSubscription$1$subscriptionDisabled$1 = new AtHomePreferenceCenterViewModel$disableSubscription$1$subscriptionDisabled$1(AtHomePreferenceCenterViewModel.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io, atHomePreferenceCenterViewModel$disableSubscription$1$subscriptionDisabled$1, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel = AtHomePreferenceCenterViewModel.this;
                    String str = this.$toggleTitle;
                    boolean zBooleanValue = bool.booleanValue();
                    atHomePreferenceCenterViewModel.universalNotificationWrapper.setUserAttribute(BrazeUserAttribute.RECOMMENDATIONS_AND_OFFERS_LIST.getKey(), String.valueOf(zBooleanValue));
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AtHomePreferenceCenterViewModel$disableSubscription$1$1$1 atHomePreferenceCenterViewModel$disableSubscription$1$1$1 = new AtHomePreferenceCenterViewModel$disableSubscription$1$1$1(atHomePreferenceCenterViewModel, zBooleanValue, str, null);
                    this.label = 2;
                }
            } catch (Exception unused) {
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(AtHomePreferenceCenterViewModel.this, null);
                this.label = 3;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$disableSubscription$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$disableSubscription$1$2", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AtHomePreferenceCenterViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = atHomePreferenceCenterViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.setErrorState(false, true);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void disableSubscription(String toggleTitle) {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(toggleTitle, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$enableSubscriptionList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$enableSubscriptionList$1", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {180, 189, 195}, m = "invokeSuspend", n = {}, s = {})
    static final class C05151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $toggleTitle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05151(String str, Continuation<? super C05151> continuation) {
            super(2, continuation);
            this.$toggleTitle = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomePreferenceCenterViewModel.this.new C05151(this.$toggleTitle, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r6, r7, r9) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r10, r1, r9) == r0) goto L24;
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
                    CoroutineDispatcher io = Dispatchers.getIO();
                    AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1 atHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1 = new AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1(AtHomePreferenceCenterViewModel.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io, atHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel = AtHomePreferenceCenterViewModel.this;
                    String str = this.$toggleTitle;
                    boolean zBooleanValue = bool.booleanValue();
                    atHomePreferenceCenterViewModel.universalNotificationWrapper.setUserAttribute(BrazeUserAttribute.RECOMMENDATIONS_AND_OFFERS_LIST.getKey(), String.valueOf(zBooleanValue));
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AtHomePreferenceCenterViewModel$enableSubscriptionList$1$1$1 atHomePreferenceCenterViewModel$enableSubscriptionList$1$1$1 = new AtHomePreferenceCenterViewModel$enableSubscriptionList$1$1$1(atHomePreferenceCenterViewModel, zBooleanValue, str, null);
                    this.label = 2;
                }
            } catch (Exception unused) {
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(AtHomePreferenceCenterViewModel.this, null);
                this.label = 3;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$enableSubscriptionList$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$enableSubscriptionList$1$2", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AtHomePreferenceCenterViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = atHomePreferenceCenterViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.setErrorState(false, false);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void enableSubscriptionList(String toggleTitle) {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C05151(toggleTitle, null), 3, (Object) null);
    }

    public final void errorBannerRetry(boolean showCloseButton) {
        getUMSubscriptionState(showCloseButton);
    }

    public final void onToggleChange(boolean isChecked, String toggleTitle) {
        Intrinsics.checkNotNullParameter(toggleTitle, "toggleTitle");
        setUMSubscriptionState(isChecked, true);
        if (isChecked) {
            enableSubscriptionList(toggleTitle);
        } else {
            disableSubscription(toggleTitle);
        }
    }

    protected void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default(this.coroutineScope, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State;", "", "<init>", "()V", "UMSubscriptionLoading", "UMSubscriptionLoaded", "UMSubscriptionChanged", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$Error;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$UMSubscriptionChanged;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$UMSubscriptionLoaded;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$UMSubscriptionLoading;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static abstract class State {
        public static final int $stable = 0;

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$UMSubscriptionLoading;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State;", "showCloseButton", "", "<init>", "(Z)V", "getShowCloseButton", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class UMSubscriptionLoading extends State {
            public static final int $stable = 0;
            private final boolean showCloseButton;

            public static /* synthetic */ UMSubscriptionLoading copy$default(UMSubscriptionLoading uMSubscriptionLoading, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = uMSubscriptionLoading.showCloseButton;
                }
                return uMSubscriptionLoading.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getShowCloseButton() {
                return this.showCloseButton;
            }

            public final UMSubscriptionLoading copy(boolean showCloseButton) {
                return new UMSubscriptionLoading(showCloseButton);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UMSubscriptionLoading) && this.showCloseButton == ((UMSubscriptionLoading) other).showCloseButton;
            }

            public int hashCode() {
                return Boolean.hashCode(this.showCloseButton);
            }

            public String toString() {
                return "UMSubscriptionLoading(showCloseButton=" + this.showCloseButton + ")";
            }

            public UMSubscriptionLoading(boolean z) {
                super(null);
                this.showCloseButton = z;
            }

            public final boolean getShowCloseButton() {
                return this.showCloseButton;
            }
        }

        private State() {
        }

        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$UMSubscriptionLoaded;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State;", "toggleState", "", "isUMChangingStatus", "<init>", "(ZZ)V", "getToggleState", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class UMSubscriptionLoaded extends State {
            public static final int $stable = 0;
            private final boolean isUMChangingStatus;
            private final boolean toggleState;

            public static /* synthetic */ UMSubscriptionLoaded copy$default(UMSubscriptionLoaded uMSubscriptionLoaded, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = uMSubscriptionLoaded.toggleState;
                }
                if ((i & 2) != 0) {
                    z2 = uMSubscriptionLoaded.isUMChangingStatus;
                }
                return uMSubscriptionLoaded.copy(z, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getToggleState() {
                return this.toggleState;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsUMChangingStatus() {
                return this.isUMChangingStatus;
            }

            public final UMSubscriptionLoaded copy(boolean toggleState, boolean isUMChangingStatus) {
                return new UMSubscriptionLoaded(toggleState, isUMChangingStatus);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UMSubscriptionLoaded)) {
                    return false;
                }
                UMSubscriptionLoaded uMSubscriptionLoaded = (UMSubscriptionLoaded) other;
                return this.toggleState == uMSubscriptionLoaded.toggleState && this.isUMChangingStatus == uMSubscriptionLoaded.isUMChangingStatus;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.toggleState) * 31) + Boolean.hashCode(this.isUMChangingStatus);
            }

            public String toString() {
                return "UMSubscriptionLoaded(toggleState=" + this.toggleState + ", isUMChangingStatus=" + this.isUMChangingStatus + ")";
            }

            public UMSubscriptionLoaded(boolean z, boolean z2) {
                super(null);
                this.toggleState = z;
                this.isUMChangingStatus = z2;
            }

            public /* synthetic */ UMSubscriptionLoaded(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? false : z2);
            }

            public final boolean getToggleState() {
                return this.toggleState;
            }

            public final boolean isUMChangingStatus() {
                return this.isUMChangingStatus;
            }
        }

        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$UMSubscriptionChanged;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State;", "isEnabled", "", "isLoading", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class UMSubscriptionChanged extends State {
            public static final int $stable = 0;
            private final boolean isEnabled;
            private final boolean isLoading;

            public static /* synthetic */ UMSubscriptionChanged copy$default(UMSubscriptionChanged uMSubscriptionChanged, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = uMSubscriptionChanged.isEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = uMSubscriptionChanged.isLoading;
                }
                return uMSubscriptionChanged.copy(z, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsEnabled() {
                return this.isEnabled;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsLoading() {
                return this.isLoading;
            }

            public final UMSubscriptionChanged copy(boolean isEnabled, boolean isLoading) {
                return new UMSubscriptionChanged(isEnabled, isLoading);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UMSubscriptionChanged)) {
                    return false;
                }
                UMSubscriptionChanged uMSubscriptionChanged = (UMSubscriptionChanged) other;
                return this.isEnabled == uMSubscriptionChanged.isEnabled && this.isLoading == uMSubscriptionChanged.isLoading;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.isEnabled) * 31) + Boolean.hashCode(this.isLoading);
            }

            public String toString() {
                return "UMSubscriptionChanged(isEnabled=" + this.isEnabled + ", isLoading=" + this.isLoading + ")";
            }

            public UMSubscriptionChanged(boolean z, boolean z2) {
                super(null);
                this.isEnabled = z;
                this.isLoading = z2;
            }

            public final boolean isEnabled() {
                return this.isEnabled;
            }

            public final boolean isLoading() {
                return this.isLoading;
            }
        }

        /* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State$Error;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel$State;", "toggleState", "", "withRetry", "<init>", "(ZZ)V", "getToggleState", "()Z", "getWithRetry", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class Error extends State {
            public static final int $stable = 0;
            private final boolean toggleState;
            private final boolean withRetry;

            public static /* synthetic */ Error copy$default(Error error, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = error.toggleState;
                }
                if ((i & 2) != 0) {
                    z2 = error.withRetry;
                }
                return error.copy(z, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getToggleState() {
                return this.toggleState;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getWithRetry() {
                return this.withRetry;
            }

            public final Error copy(boolean toggleState, boolean withRetry) {
                return new Error(toggleState, withRetry);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return this.toggleState == error.toggleState && this.withRetry == error.withRetry;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.toggleState) * 31) + Boolean.hashCode(this.withRetry);
            }

            public String toString() {
                return "Error(toggleState=" + this.toggleState + ", withRetry=" + this.withRetry + ")";
            }

            public Error(boolean z, boolean z2) {
                super(null);
                this.toggleState = z;
                this.withRetry = z2;
            }

            public /* synthetic */ Error(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? false : z, z2);
            }

            public final boolean getToggleState() {
                return this.toggleState;
            }

            public final boolean getWithRetry() {
                return this.withRetry;
            }
        }
    }

    public final void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, AnalyticsConstants.PREFERENCE_CENTER).trackState(AnalyticsConstants.PREFERENCE_CENTER_STATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackToggleAction(String toggleName, String action) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PREFERENCE_CENTER_CONTEXT).addContextData("assetID", toggleName).trackAction(action);
    }
}
