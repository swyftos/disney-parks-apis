package com.disney.cruise.disneycruise.feature.dmuster;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.db.entities.RefreshData;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.disney.cruise.disneycruise.manager.MusterDrillRefreshDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillRefreshHandler;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel;
import com.go.disney.disneycruise.common.adapter.LoaderBorderRoundedRM;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.utils.DeeplinkUtils;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener;
import com.go.disney.disneycruise.onboard.model.MusterDrillLandingPageResponse;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Headers;

/* JADX INFO: compiled from: MusterLandingViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0001@B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ!\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020+008F¢\u0006\u0006\u001a\u0004\b>\u00104¨\u0006A"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "landingAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "newRelicHandler", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "resourceProvider", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "musterDrillRepository", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;)V", "", "setLoadingStateAndCallMusterStation", "()V", "callMusterStation", "fetchLandingPageContent", "fetchLearnMoreContent", "", "forceLiveCall", "hasSavedState", "retrieveData", "(ZZ)V", "trackStateAnalytics", "onBackPressed", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "actionEvent", "onActionEvent", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "checkMustReloadData", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "getLandingAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "getNewRelicHandler", "()Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "getResourceProvider", "()Lcom/go/disney/disneycruise/util/ResourceProvider;", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "getMusterDrillRepository", "()Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "_screenStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "_deepLink", "Landroidx/lifecycle/LiveData;", "deepLink", "Landroidx/lifecycle/LiveData;", "getDeepLink", "()Landroidx/lifecycle/LiveData;", "learnMoreData", "Ljava/lang/String;", "getLearnMoreData", "()Ljava/lang/String;", "setLearnMoreData", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "template38", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "getScreenStateLiveData", "screenStateLiveData", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusterLandingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterLandingViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/MusterLandingViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,215:1\n1#2:216\n216#3,2:217\n*S KotlinDebug\n*F\n+ 1 MusterLandingViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/MusterLandingViewModel\n*L\n178#1:217,2\n*E\n"})
public final class MusterLandingViewModel extends ViewModel {
    private MutableLiveData<String> _deepLink;
    private MutableLiveData<GenericServiceDrivenScreenState> _screenStateLiveData;
    private final LiveData<String> deepLink;
    private final MusterDrillAnalytics landingAnalytics;
    private String learnMoreData;
    private final MusterDrillRepository musterDrillRepository;
    private final MusterLandingNewRelicHandler newRelicHandler;
    private final ResourceProvider resourceProvider;
    private Template38 template38;

    public final MusterDrillAnalytics getLandingAnalytics() {
        return this.landingAnalytics;
    }

    public final MusterLandingNewRelicHandler getNewRelicHandler() {
        return this.newRelicHandler;
    }

    public final ResourceProvider getResourceProvider() {
        return this.resourceProvider;
    }

    @Inject
    public MusterLandingViewModel(MusterDrillAnalytics landingAnalytics, MusterLandingNewRelicHandler newRelicHandler, ResourceProvider resourceProvider, MusterDrillRepository musterDrillRepository) {
        Intrinsics.checkNotNullParameter(landingAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(newRelicHandler, "newRelicHandler");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        this.landingAnalytics = landingAnalytics;
        this.newRelicHandler = newRelicHandler;
        this.resourceProvider = resourceProvider;
        this.musterDrillRepository = musterDrillRepository;
        this._screenStateLiveData = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this._deepLink = mutableLiveData;
        this.deepLink = mutableLiveData;
    }

    public final LiveData<GenericServiceDrivenScreenState> getScreenStateLiveData() {
        return this._screenStateLiveData;
    }

    public final LiveData<String> getDeepLink() {
        return this.deepLink;
    }

    public final void setLearnMoreData(String str) {
        this.learnMoreData = str;
    }

    public static /* synthetic */ void retrieveData$default(MusterLandingViewModel musterLandingViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        musterLandingViewModel.retrieveData(z, z2);
    }

    public final void retrieveData(boolean forceLiveCall, boolean hasSavedState) {
        if (forceLiveCall) {
            setLoadingStateAndCallMusterStation();
        } else if (hasSavedState) {
            fetchLandingPageContent();
        } else if (this._screenStateLiveData.getValue() == null) {
            setLoadingStateAndCallMusterStation();
        }
    }

    private final void setLoadingStateAndCallMusterStation() {
        this._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Loading(CollectionsKt.listOf(new LoaderBorderRoundedRM(R$string.msg_loading_accessibility_screen))));
        callMusterStation();
    }

    private final void callMusterStation() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.musterDrillRepository.fetchMusterLandingContent(new OnMusterDrillListener<MusterDrillLandingPageResponse>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingViewModel.callMusterStation.1
            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onUnauthorized() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onSuccess(MusterDrillLandingPageResponse response, Headers headers) {
                MusterLandingViewModel.this.getNewRelicHandler().sendTrackNewRelicAssemblyTime(System.currentTimeMillis() - jCurrentTimeMillis);
                MusterLandingViewModel.this.fetchLandingPageContent();
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onNoContent() {
                DLog.v("LandingNoContent", new Object[0]);
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onFailed(String errorCode, String url) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(url, "url");
                String string$default = ResourceProvider.getString$default(MusterLandingViewModel.this.getResourceProvider(), R$string.msg_error_loading_screen, null, 2, null);
                String string$default2 = ResourceProvider.getString$default(MusterLandingViewModel.this.getResourceProvider(), R$string.warning_icon, null, 2, null);
                String string$default3 = ResourceProvider.getString$default(MusterLandingViewModel.this.getResourceProvider(), R$string.msg_error_accessibility_screen, null, 2, null);
                int i = R$dimen.margin_small;
                MusterLandingViewModel.this._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Error(CollectionsKt.listOf(new MessageWithIconViewRM(new MessageWithIcon(string$default, string$default2, string$default3, Integer.valueOf(R$dimen.margin_xxxlarge), Integer.valueOf(i), null, null, null, null, Integer.valueOf(R$drawable.half_stack_background), 480, null)))));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(AnalyticsConstants.LINK_CATEGORY_KEY, AnalyticsConstants.DMUSTER_LINK_CATEGORY);
                MusterLandingViewModel.this.getLandingAnalytics().trackAction(AnalyticsConstants.LANDING_PAGE_ERROR, linkedHashMap);
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onInternalServerError() {
                DLog.v("LandingInternalServerError", new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchLandingPageContent() {
        this.musterDrillRepository.getMusterLandingData(new DatabaseCallback<String>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingViewModel.fetchLandingPageContent.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                MusterLandingViewModel.this.template38 = GenericSectionsMapper.getPageFromJson(data);
                MusterLandingViewModel.this.trackStateAnalytics();
                Template38 template38 = MusterLandingViewModel.this.template38;
                List listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(template38 != null ? template38.getSections() : null, null, 2, null);
                MutableLiveData mutableLiveData = MusterLandingViewModel.this._screenStateLiveData;
                Template38 template39 = MusterLandingViewModel.this.template38;
                mutableLiveData.setValue(new GenericServiceDrivenScreenState.Success(listMapTemplatesListIntoRmsList$default, template39 != null ? template39.getHeader() : null));
                MusterLandingViewModel.this.getNewRelicHandler().trackNewRelic(data, MusterLandingViewModel.this.template38);
                MusterLandingViewModel.this.fetchLearnMoreContent();
            }
        });
    }

    public final void trackStateAnalytics() {
        Template415 stateAnalytics;
        Template38 template38 = this.template38;
        if (template38 == null || (stateAnalytics = template38.getStateAnalytics()) == null) {
            return;
        }
        this.landingAnalytics.trackAnalytics(stateAnalytics);
    }

    public final void onBackPressed() {
        Template415 dismissAnalytics;
        Template38 template38 = this.template38;
        if (template38 == null || (dismissAnalytics = template38.getDismissAnalytics()) == null) {
            return;
        }
        this.landingAnalytics.trackAnalytics(dismissAnalytics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchLearnMoreContent() {
        this.musterDrillRepository.getMusterLearnMoreData(new DatabaseCallback<String>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingViewModel.fetchLearnMoreContent.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                MusterLandingViewModel.this.setLearnMoreData(data);
                MusterLandingViewModel.this.getNewRelicHandler().trackNewRelicLearnMore(data, GenericSectionsMapper.getPageFromJson(data));
            }
        });
    }

    public final void onActionEvent(ActionEvent actionEvent) {
        if (actionEvent != null) {
            if (ActionEvent.ActionType.DEEPLINK == actionEvent.getActionType()) {
                String deepLink = actionEvent.getDeepLink();
                if (deepLink != null && StringsKt.contains$default((CharSequence) deepLink, (CharSequence) "more/muster-drill/learn-more", false, 2, (Object) null)) {
                    String str = this.learnMoreData;
                    if (str != null) {
                        HashMap map = new HashMap();
                        map.put(GenericServiceDrivenFragment.ARG_JSON, str);
                        this._deepLink.setValue(DeeplinkUtils.buildDeepLink(actionEvent.getDeepLink(), map));
                    }
                } else {
                    String deepLink2 = actionEvent.getDeepLink();
                    if (deepLink2 != null && StringsKt.contains$default((CharSequence) deepLink2, (CharSequence) "nativeVideoPlayer", false, 2, (Object) null)) {
                        HashMap map2 = new HashMap();
                        map2.put("url", Uri.parse(actionEvent.getDeepLink()).getQueryParameter("url"));
                        map2.put(AtHomeContentViewModel.VIDEO_ANALYTICS_ACTION, actionEvent.getAnalyticsAction());
                        map2.put(AtHomeContentViewModel.VIDEO_ANALYTICS_TYPE, actionEvent.getAnalyticsType());
                        Map<String, String> analyticsParams = actionEvent.getAnalyticsParams();
                        if (analyticsParams != null) {
                            for (Map.Entry<String, String> entry : analyticsParams.entrySet()) {
                                map2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        this._deepLink.setValue(DeeplinkUtils.buildDeepLink(actionEvent.getDeepLink(), map2));
                    } else {
                        this._deepLink.setValue(actionEvent.getDeepLink());
                    }
                }
                this._deepLink.setValue(null);
            }
            this.landingAnalytics.trackAnalytics(actionEvent);
        }
    }

    public final void checkMustReloadData() {
        new MusterDrillRefreshDataProvider().executeTransaction(new DatabaseCallback<RefreshData>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingViewModel.checkMustReloadData.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(RefreshData refreshData) {
                Intrinsics.checkNotNullParameter(refreshData, "refreshData");
                if (Intrinsics.areEqual(refreshData.getRefreshLanding(), Boolean.TRUE)) {
                    MusterLandingViewModel.this._screenStateLiveData.setValue(GenericServiceDrivenScreenState.ClearView.INSTANCE);
                    boolean z = false;
                    MusterLandingViewModel.retrieveData$default(MusterLandingViewModel.this, false, false, 3, null);
                    new MusterDrillRefreshHandler(z, z, 2, null).executeTransaction((DatabaseCallback) null);
                    return;
                }
                MusterLandingViewModel.this.trackStateAnalytics();
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                MusterLandingViewModel.this.trackStateAnalytics();
            }
        });
    }
}
