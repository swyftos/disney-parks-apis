package com.go.disney.disneycruise.athome.viewmodel;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template434;
import com.go.disney.disneycruise.common.model.sdui.templates.Template44;
import com.go.disney.disneycruise.common.model.sdui.templates.Template45;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.Template44PageScreenState;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: AtHomeExploreHomeViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0014J\u0010\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010#J\u0010\u0010$\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeExploreHomeViewModel;", "Landroidx/lifecycle/ViewModel;", "analytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "exploreRepository", "Lcom/go/disney/disneycruise/explore/data/ExploreRepository;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/explore/data/ExploreRepository;)V", "_screenStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState;", "screenStateLiveData", "Landroidx/lifecycle/LiveData;", "getScreenStateLiveData", "()Landroidx/lifecycle/LiveData;", "_deepLink", "", "deepLink", "getDeepLink", "init", "", "saveNavigationItems", "context", "Landroid/content/Context;", "navItems", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;", "navigateToRoute", "path", "onBackPressed", "resetDeeplink", "onActionEvent", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "onVisibleItemEvent", "presentationAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "trackState", "stateAnalytics", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class AtHomeExploreHomeViewModel extends ViewModel {
    public static final String NAV_ITEMS = "NAV_ITEMS";
    public static final String PREF_NAV_ITEMS = "AT_HOME_NAV_ITEMS";
    private MutableLiveData<String> _deepLink;
    private MutableLiveData<Template44PageScreenState> _screenStateLiveData;
    private final AtHomeAnalytics analytics;
    private final LiveData<String> deepLink;
    private final ExploreRepository exploreRepository;
    private final LiveData<Template44PageScreenState> screenStateLiveData;
    public static final int $stable = 8;

    public final void onBackPressed() {
    }

    @Inject
    public AtHomeExploreHomeViewModel(AtHomeAnalytics atHomeAnalytics, ExploreRepository exploreRepository) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(exploreRepository, "exploreRepository");
        this.analytics = atHomeAnalytics;
        this.exploreRepository = exploreRepository;
        MutableLiveData<Template44PageScreenState> mutableLiveData = new MutableLiveData<>();
        this._screenStateLiveData = mutableLiveData;
        this.screenStateLiveData = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._deepLink = mutableLiveData2;
        this.deepLink = mutableLiveData2;
        this._screenStateLiveData.setValue(new Template44PageScreenState.Loading(null, 1, null));
    }

    public final LiveData<Template44PageScreenState> getScreenStateLiveData() {
        return this.screenStateLiveData;
    }

    public final LiveData<String> getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModel$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeExploreHomeViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModel$init$1", f = "AtHomeExploreHomeViewModel.kt", i = {}, l = {DelegateType.UPCOMING_VOYAGE_HEADER, DelegateType.UPCOMING_VOYAGE_HEADER}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeExploreHomeViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (((kotlinx.coroutines.flow.Flow) r5).collect(r1, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExploreRepository exploreRepository = AtHomeExploreHomeViewModel.this.exploreRepository;
                this.label = 1;
                obj = exploreRepository.getExploreHome(this);
                if (obj != coroutine_suspended) {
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
            final AtHomeExploreHomeViewModel atHomeExploreHomeViewModel = AtHomeExploreHomeViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModel.init.1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Resource<Template44>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Resource<Template44> resource, Continuation<? super Unit> continuation) {
                    Template44 data = resource.getData();
                    if (data == null) {
                        atHomeExploreHomeViewModel._screenStateLiveData.setValue(new Template44PageScreenState.Error(null, 1, null));
                        return Unit.INSTANCE;
                    }
                    try {
                        List listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(data.getSections(), null, 2, null);
                        Template434 navigationButton = data.getNavigationButton();
                        atHomeExploreHomeViewModel._screenStateLiveData.setValue(new Template44PageScreenState.Success(listMapTemplatesListIntoRmsList$default, data.getHeader(), navigationButton, data.getStateAnalytics(), data.getDismissAnalytics()));
                    } catch (Exception unused) {
                        atHomeExploreHomeViewModel._screenStateLiveData.setValue(new Template44PageScreenState.Error(null, 1, null));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
        }
    }

    public final void init() {
        this._screenStateLiveData.setValue(new Template44PageScreenState.Loading(null, 1, null));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void saveNavigationItems(Context context, Template45 navItems) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREF_NAV_ITEMS, 0).edit();
        editorEdit.putString(NAV_ITEMS, GsonInstrumentation.toJson(new Gson(), navItems));
        editorEdit.apply();
    }

    public final void navigateToRoute(String path) {
        if (path != null) {
            this._deepLink.setValue(path);
        }
    }

    public final void resetDeeplink() {
        this._deepLink.setValue((Object) null);
    }

    public final void onActionEvent(ActionEvent actionEvent) {
        if (actionEvent != null) {
            if (ActionEvent.ActionType.DEEPLINK == actionEvent.getActionType()) {
                navigateToRoute(actionEvent.getDeepLink());
            }
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.analytics.createBasicAnalytics().addContextData(actionEvent.getAnalyticsParams());
            String analyticsAction = actionEvent.getAnalyticsAction();
            if (analyticsAction == null) {
                analyticsAction = "";
            }
            analyticsBuilderAddContextData.trackAction(analyticsAction);
        }
    }

    public final void onVisibleItemEvent(Template415 presentationAnalytics) {
        if (presentationAnalytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.analytics.createBasicAnalytics().addContextData(presentationAnalytics.getData());
            String value = presentationAnalytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackAction(value);
        }
    }

    public final void trackState(Template415 stateAnalytics) {
        if (stateAnalytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.analytics.createBasicAnalytics().addContextData(stateAnalytics.getData());
            String value = stateAnalytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackState(value);
        }
    }
}
