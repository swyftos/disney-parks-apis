package com.go.disney.disneycruise.sdui.viewmodel;

import android.net.Uri;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template403;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template421;
import com.go.disney.disneycruise.common.utils.DeeplinkUtils;
import com.go.disney.disneycruise.deeplink.manager.ActionManager;
import com.go.disney.disneycruise.deeplink.manager.LocalActionEntry;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.analytics.GenericServiceDrivenAnalytics;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.SingleLiveEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: GenericServiceDrivenViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,J\u0010\u0010-\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010/J\u0012\u00100\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\u0018\u00101\u001a\u00020(2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000204\u0018\u000103H\u0002J\u0006\u00105\u001a\u00020(J\u0012\u00106\u001a\u00020(2\n\u00107\u001a\u0006\u0012\u0002\b\u00030\u0015J\u0006\u00108\u001a\u00020(R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010&0%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel;", "Landroidx/lifecycle/ViewModel;", "analytics", "Lcom/go/disney/disneycruise/sdui/analytics/GenericServiceDrivenAnalytics;", "actionManager", "Lcom/go/disney/disneycruise/deeplink/manager/ActionManager;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "<init>", "(Lcom/go/disney/disneycruise/sdui/analytics/GenericServiceDrivenAnalytics;Lcom/go/disney/disneycruise/deeplink/manager/ActionManager;Lcom/go/disney/disneycruise/navigation/DclRouter;)V", "getAnalytics", "()Lcom/go/disney/disneycruise/sdui/analytics/GenericServiceDrivenAnalytics;", "_screenStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "screenStateLiveData", "Landroidx/lifecycle/LiveData;", "getScreenStateLiveData", "()Landroidx/lifecycle/LiveData;", "_navigationEntryLiveData", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntryLiveData", "getNavigationEntryLiveData", "_localActionLiveData", "Lcom/go/disney/disneycruise/deeplink/manager/LocalActionEntry;", "localActionLiveData", "getLocalActionLiveData", "_theme", "", "theme", "Lkotlinx/coroutines/flow/Flow;", "getTheme", "()Lkotlinx/coroutines/flow/Flow;", "template38", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "exitVideoAnalytics", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "init", "", GenericServiceDrivenFragment.ARG_JSON, "setErrorState", "template421", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template421;", "onActionEvent", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "processVideoExitAnalytics", "findExitVideoAnalytics", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "onBackPressed", "postNavigationEntry", "navigationEntry", "showLoadingState", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nGenericServiceDrivenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericServiceDrivenViewModel.kt\ncom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n216#2,2:146\n808#3,11:148\n1863#3,2:159\n1#4:161\n*S KotlinDebug\n*F\n+ 1 GenericServiceDrivenViewModel.kt\ncom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel\n*L\n115#1:146,2\n125#1:148,11\n125#1:159,2\n*E\n"})
public class GenericServiceDrivenViewModel extends ViewModel {
    public static final int $stable = 8;
    private final SingleLiveEvent<LocalActionEntry> _localActionLiveData;
    private final SingleLiveEvent<NavigationEntry<?>> _navigationEntryLiveData;
    private MutableLiveData<GenericServiceDrivenScreenState> _screenStateLiveData;
    private final SingleLiveEvent<String> _theme;
    private final ActionManager actionManager;
    private final GenericServiceDrivenAnalytics analytics;
    private final DclRouter dclRouter;
    private final Map<String, Template415> exitVideoAnalytics;
    private final LiveData<LocalActionEntry> localActionLiveData;
    private final LiveData<NavigationEntry<?>> navigationEntryLiveData;
    private final LiveData<GenericServiceDrivenScreenState> screenStateLiveData;
    private Template38 template38;
    private final Flow<String> theme;

    public GenericServiceDrivenViewModel() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ GenericServiceDrivenViewModel(GenericServiceDrivenAnalytics genericServiceDrivenAnalytics, ActionManager actionManager, DclRouter dclRouter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : genericServiceDrivenAnalytics, (i & 2) != 0 ? null : actionManager, (i & 4) != 0 ? null : dclRouter);
    }

    public final GenericServiceDrivenAnalytics getAnalytics() {
        return this.analytics;
    }

    public GenericServiceDrivenViewModel(GenericServiceDrivenAnalytics genericServiceDrivenAnalytics, ActionManager actionManager, DclRouter dclRouter) {
        this.analytics = genericServiceDrivenAnalytics;
        this.actionManager = actionManager;
        this.dclRouter = dclRouter;
        MutableLiveData<GenericServiceDrivenScreenState> mutableLiveData = new MutableLiveData<>();
        this._screenStateLiveData = mutableLiveData;
        this.screenStateLiveData = mutableLiveData;
        SingleLiveEvent<NavigationEntry<?>> singleLiveEvent = new SingleLiveEvent<>();
        this._navigationEntryLiveData = singleLiveEvent;
        this.navigationEntryLiveData = singleLiveEvent;
        SingleLiveEvent<LocalActionEntry> singleLiveEvent2 = new SingleLiveEvent<>();
        this._localActionLiveData = singleLiveEvent2;
        this.localActionLiveData = singleLiveEvent2;
        SingleLiveEvent<String> singleLiveEvent3 = new SingleLiveEvent<>();
        this._theme = singleLiveEvent3;
        this.theme = FlowLiveDataConversions.asFlow(singleLiveEvent3);
        this.exitVideoAnalytics = new LinkedHashMap();
        showLoadingState();
    }

    public final LiveData<GenericServiceDrivenScreenState> getScreenStateLiveData() {
        return this.screenStateLiveData;
    }

    public final LiveData<NavigationEntry<?>> getNavigationEntryLiveData() {
        return this.navigationEntryLiveData;
    }

    public final LiveData<LocalActionEntry> getLocalActionLiveData() {
        return this.localActionLiveData;
    }

    public final Flow<String> getTheme() {
        return this.theme;
    }

    public static /* synthetic */ void init$default(GenericServiceDrivenViewModel genericServiceDrivenViewModel, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        genericServiceDrivenViewModel.init(str);
    }

    public final void init(String jsonContent) {
        if (jsonContent != null) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new GenericServiceDrivenViewModel$init$1$1(this, jsonContent, null), 3, (Object) null);
        }
    }

    public final void setErrorState(Template421 template421) {
        Intrinsics.checkNotNullParameter(template421, "template421");
        this._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Error(CollectionsKt.listOf(GenericSectionsMapperUtilsKt.toRM(template421))));
    }

    public final void onActionEvent(ActionEvent actionEvent) {
        processVideoExitAnalytics(actionEvent);
        if (actionEvent != null) {
            ActionManager actionManager = this.actionManager;
            Object objHandleAction = actionManager != null ? actionManager.handleAction(actionEvent, this.dclRouter) : null;
            if (objHandleAction instanceof LocalActionEntry) {
                this._localActionLiveData.postValue(objHandleAction);
            } else if (objHandleAction instanceof NavigationEntry) {
                postNavigationEntry((NavigationEntry) objHandleAction);
            }
            GenericServiceDrivenAnalytics genericServiceDrivenAnalytics = this.analytics;
            if (genericServiceDrivenAnalytics != null) {
                genericServiceDrivenAnalytics.trackAnalytics(GenericSectionsMapperUtilsKt.buildTemplate415(actionEvent));
            }
        }
    }

    private final void processVideoExitAnalytics(ActionEvent actionEvent) {
        String deepLink;
        if (actionEvent == null || (deepLink = actionEvent.getDeepLink()) == null || !StringsKt.contains$default(deepLink, "nativeVideoPlayer", false, 2, (Object) null)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", Uri.parse(actionEvent.getDeepLink()).getQueryParameter("url"));
        Template415 template415 = this.exitVideoAnalytics.get(actionEvent.getDeepLink());
        if (template415 != null) {
            map.put(AtHomeContentViewModel.VIDEO_ANALYTICS_ACTION, template415.getValue());
            map.put(AtHomeContentViewModel.VIDEO_ANALYTICS_TYPE, template415.getType());
        }
        Map<String, String> analyticsParams = actionEvent.getAnalyticsParams();
        if (analyticsParams != null) {
            for (Map.Entry<String, String> entry : analyticsParams.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        String strBuildDeepLink = DeeplinkUtils.buildDeepLink(actionEvent.getDeepLink(), map);
        if (strBuildDeepLink != null) {
            actionEvent.setDeepLink(strBuildDeepLink);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void findExitVideoAnalytics(List<? extends Template> sections) {
        if (sections != null) {
            ArrayList<Template403> arrayList = new ArrayList();
            for (Object obj : sections) {
                if (obj instanceof Template403) {
                    arrayList.add(obj);
                }
            }
            for (Template403 template403 : arrayList) {
                Map<String, Template415> map = this.exitVideoAnalytics;
                Template414 action = template403.getAction();
                String value = action != null ? action.getValue() : null;
                if (value == null) {
                    value = "";
                }
                map.put(value, template403.getExitVideoAnalytics());
            }
        }
    }

    public final void onBackPressed() {
        Template415 dismissAnalytics;
        GenericServiceDrivenAnalytics genericServiceDrivenAnalytics;
        Template38 template38 = this.template38;
        if (template38 == null || (dismissAnalytics = template38.getDismissAnalytics()) == null || (genericServiceDrivenAnalytics = this.analytics) == null) {
            return;
        }
        genericServiceDrivenAnalytics.trackAnalytics(dismissAnalytics);
    }

    public final void postNavigationEntry(NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        this._navigationEntryLiveData.postValue(navigationEntry);
    }

    public final void showLoadingState() {
        this._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Loading(null, 1, null));
    }
}
