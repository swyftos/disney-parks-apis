package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.cruise.disneycruise.analytics.OBBookableWebViewAnalytics;
import com.disney.cruise.disneycruise.cache.AppOfflineCachePreferences;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeOfflineSDUICmdData;
import com.disney.cruise.disneycruise.viewmodels.viewstate.OnboardBookablesViewState;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.TimeHelper;
import com.inmobile.MMEConstants;
import java.net.HttpCookie;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OnboardBookablesActivityViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00019B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJB\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00162\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010$J,\u0010%\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\u0006\u0010*\u001a\u00020\u001eJ\u0017\u0010+\u001a\u00020\u001e2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u0016H\u0002J\f\u00104\u001a\u00020\u0016*\u00020\u0016H\u0002J\u000e\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u000207J\u001e\u00108\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "appOfflineCachePreferences", "Lcom/disney/cruise/disneycruise/cache/AppOfflineCachePreferences;", "oBBookableWebViewAnalytics", "Lcom/disney/cruise/disneycruise/analytics/OBBookableWebViewAnalytics;", "unauthorizedHelper", "Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;Lcom/disney/cruise/disneycruise/cache/AppOfflineCachePreferences;Lcom/disney/cruise/disneycruise/analytics/OBBookableWebViewAnalytics;Lcom/go/disney/disneycruise/network/UnauthorizedHelper;)V", "_onboardBookablesViewStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState;", "onboardBookablesViewStateLiveData", "Landroidx/lifecycle/LiveData;", "getOnboardBookablesViewStateLiveData", "()Landroidx/lifecycle/LiveData;", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "start", "", "trackLoadTime", "", "activityType", "correlationId", "conversationId", "error", "timeoutErrorMap", "", "trackCookiesSent", C4Replicator.REPLICATOR_OPTION_COOKIES, "", "Ljava/net/HttpCookie;", "transformActivityTypeForTracking", "onStart", "onError", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "(Ljava/lang/Integer;)V", "manageContent", "flowIncident", "Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModel$FlowBehavior;", "loadSDUI", "jsonCache", "formatUrl", "onNativeOfflineSDUIMessage", "data", "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUICmdData;", "onTimeOut", "FlowBehavior", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnboardBookablesActivityViewModel extends ViewModel {
    private MutableLiveData<OnboardBookablesViewState> _onboardBookablesViewStateLiveData;
    private final AppMetricsHelper appMetricsHelper;
    private final AppOfflineCachePreferences appOfflineCachePreferences;
    private final OBBookableWebViewAnalytics oBBookableWebViewAnalytics;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private long start;
    private final UnauthorizedHelper unauthorizedHelper;
    public String url;

    /* JADX INFO: compiled from: OnboardBookablesActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModel$FlowBehavior;", "", "<init>", "(Ljava/lang/String;I)V", MMEConstants.ERROR, OnBoardMetricsAnalyticsConstants.MUSTER_TIME_OUT_ERROR, "NORMAL", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum FlowBehavior {
        ERROR,
        TIME_OUT,
        NORMAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    public OnboardBookablesActivityViewModel(AppMetricsHelper appMetricsHelper, ShipConnectivityLiveData shipConnectivityLiveData, AppOfflineCachePreferences appOfflineCachePreferences, OBBookableWebViewAnalytics oBBookableWebViewAnalytics, UnauthorizedHelper unauthorizedHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        Intrinsics.checkNotNullParameter(appOfflineCachePreferences, "appOfflineCachePreferences");
        Intrinsics.checkNotNullParameter(oBBookableWebViewAnalytics, "oBBookableWebViewAnalytics");
        Intrinsics.checkNotNullParameter(unauthorizedHelper, "unauthorizedHelper");
        this.appMetricsHelper = appMetricsHelper;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.appOfflineCachePreferences = appOfflineCachePreferences;
        this.oBBookableWebViewAnalytics = oBBookableWebViewAnalytics;
        this.unauthorizedHelper = unauthorizedHelper;
        this._onboardBookablesViewStateLiveData = new MutableLiveData<>();
    }

    public final LiveData<OnboardBookablesViewState> getOnboardBookablesViewStateLiveData() {
        return this._onboardBookablesViewStateLiveData;
    }

    public final String getUrl() {
        String str = this.url;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("url");
        return null;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackLoadTime$default(OnboardBookablesActivityViewModel onboardBookablesActivityViewModel, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        onboardBookablesActivityViewModel.trackLoadTime(str, str2, str3, str4, map);
    }

    public final void trackLoadTime(String activityType, String correlationId, String conversationId, String error, Map<String, String> timeoutErrorMap) {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(AnalyticsConstants.LOAD_TIME_WEB, Double.valueOf((TimeHelper.INSTANCE.now() - this.start) / 1000.0d)), TuplesKt.to("activity-type", transformActivityTypeForTracking(activityType)), TuplesKt.to(AnalyticsConstants.CORRELATION_ID, correlationId), TuplesKt.to(AnalyticsConstants.CONVERSATION_ID, conversationId));
        if (timeoutErrorMap != null) {
            String str = timeoutErrorMap.get("errorTitle");
            if (str == null) {
                str = "";
            }
            mapMutableMapOf.put("error", str);
            String str2 = timeoutErrorMap.get(AnalyticsConstants.WEB_FLOW_ERROR_CODE);
            if (str2 == null) {
                str2 = "";
            }
            mapMutableMapOf.put(AnalyticsConstants.WEB_FLOW_ERROR_CODE, str2);
            String str3 = timeoutErrorMap.get(AnalyticsConstants.WEB_FLOW_ERROR_TYPE);
            if (str3 == null) {
                str3 = "";
            }
            mapMutableMapOf.put(AnalyticsConstants.WEB_FLOW_ERROR_TYPE, str3);
            String str4 = timeoutErrorMap.get("errorMessage");
            mapMutableMapOf.put("errorMessage", str4 != null ? str4 : "");
        }
        if (error != null) {
            mapMutableMapOf.put("error", error);
        }
        this.appMetricsHelper.recordCustomEvent(AnalyticsConstants.WEB_FLOW_EVENT_TYPE, AnalyticsConstants.ON_BOARD_WEB_FLOW_EVENT_NAME, mapMutableMapOf);
    }

    public final void trackCookiesSent(List<HttpCookie> cookies, String activityType, String correlationId, String conversationId) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.appMetricsHelper.recordCustomEvent(AnalyticsConstants.WEB_FLOW_EVENT_TYPE, AnalyticsConstants.ON_BOARD_COOKIES_EVENT_NAME, MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.COOKIES_SENT, cookies.toString()), TuplesKt.to("activity-type", transformActivityTypeForTracking(activityType)), TuplesKt.to(AnalyticsConstants.CORRELATION_ID, correlationId), TuplesKt.to(AnalyticsConstants.CONVERSATION_ID, conversationId)));
    }

    private final String transformActivityTypeForTracking(String activityType) {
        String strRemoveWhitespaces = StringUtils.removeWhitespaces(StringUtils.replaceAmpersand(activityType));
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String upperCase = strRemoveWhitespaces.toUpperCase(US);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final void onStart() {
        this.start = TimeHelper.INSTANCE.now();
        manageContent(FlowBehavior.NORMAL);
    }

    public final void onError(Integer errorCode) {
        this.unauthorizedHelper.shouldForceClean(errorCode);
        manageContent(FlowBehavior.ERROR);
    }

    private final void manageContent(FlowBehavior flowIncident) {
        OnboardBookablesViewState showErrorBanner;
        String offlineCachePreference = this.appOfflineCachePreferences.getOfflineCachePreference(formatUrl(getUrl()));
        MutableLiveData<OnboardBookablesViewState> mutableLiveData = this._onboardBookablesViewStateLiveData;
        if (this.shipConnectivityLiveData.isConnected() && !StringsKt.isBlank(getUrl()) && flowIncident == FlowBehavior.NORMAL) {
            showErrorBanner = OnboardBookablesViewState.LoadURL.INSTANCE;
        } else if (offlineCachePreference == null || StringsKt.isBlank(offlineCachePreference)) {
            showErrorBanner = new OnboardBookablesViewState.ShowErrorBanner(flowIncident == FlowBehavior.TIME_OUT);
        } else {
            showErrorBanner = loadSDUI(offlineCachePreference);
        }
        mutableLiveData.postValue(showErrorBanner);
    }

    private final OnboardBookablesViewState loadSDUI(String jsonCache) {
        this.oBBookableWebViewAnalytics.trackLoadSDUI();
        return new OnboardBookablesViewState.LoadSDUI(jsonCache);
    }

    private final String formatUrl(String str) {
        return StringsKt.replace$default(str, " ", "%20", false, 4, (Object) null);
    }

    public final void onNativeOfflineSDUIMessage(NativeOfflineSDUICmdData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AppOfflineCachePreferences appOfflineCachePreferences = this.appOfflineCachePreferences;
        String url = data.getUrl();
        String string = data.getData().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        appOfflineCachePreferences.saveOfflineCachePreference(url, string);
    }

    public final void onTimeOut(String activityType, String correlationId, String conversationId) {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        manageContent(FlowBehavior.TIME_OUT);
        trackLoadTime$default(this, activityType, correlationId, conversationId, AnalyticsConstants.WEB_FLOW_ERROR_MESSAGE, null, 16, null);
    }
}
