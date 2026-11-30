package com.disney.wdpro.facilityui.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectBean;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.NavigationSelectTypeEnum;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\bJ\u0010\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getDefaultMap", "", "", "trackMapRouteView", "", "routeStatus", "startPoint", "endPoint", "trackMapRouteEditView", "selectType", "Lcom/disney/wdpro/facilityui/util/NavigationSelectTypeEnum;", "trackMapRouteSearchClick", ConfigurationName.KEY, "trackMapRouteSearchResult", Constant.LOGIN_ACTIVITY_NUMBER, "", "trackMapRouteAlertView", "alertText", "trackMapRouteExitClick", "trackMapRoutePageView", "pageName", "getStartPointName", "startSelectBean", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FinderNaviAnalyticsTracker {
    private final AnalyticsHelper analyticsHelper;

    @Inject
    public FinderNaviAnalyticsTracker(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    public final Map<String, String> getDefaultMap() {
        HashMap map = new HashMap();
        map.put("screen_type", FinderAnalyticsConstants.FINDER_NAVI_VALUE_MAP_ROUTE);
        return map;
    }

    public final String getStartPointName(NavigationSelectBean startSelectBean) {
        String strSplitFacilityId;
        if ((startSelectBean != null ? startSelectBean.getSuggestionItem() : null) == null) {
            if ((startSelectBean != null ? startSelectBean.getFinderItem() : null) == null) {
                if ((startSelectBean != null ? startSelectBean.getMyLocationItem() : null) == null) {
                    return "";
                }
            }
        }
        NavigationLocationItem suggestionItem = startSelectBean.getSuggestionItem();
        if (suggestionItem == null || (strSplitFacilityId = suggestionItem.getName()) == null) {
            strSplitFacilityId = "";
        }
        FinderItem finderItem = startSelectBean.getFinderItem();
        if (finderItem != null) {
            String id = finderItem.getId();
            strSplitFacilityId = FacilityAnalyticsHelperUtilsKt.splitFacilityId(id != null ? id : "");
        }
        return startSelectBean.getMyLocationItem() != null ? FinderAnalyticsConstants.FINDER_NAVI_VALUE_MY_POSITION : strSplitFacilityId;
    }

    public final void trackMapRouteAlertView(String alertText) {
        Intrinsics.checkNotNullParameter(alertText, "alertText");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", FinderAnalyticsConstants.FINDER_NAVI_CONTENT_MAP_FRAGMENT);
        defaultMap.put("alert_text", alertText);
        this.analyticsHelper.trackEvent("user_alert_view", defaultMap);
    }

    public final void trackMapRouteEditView(NavigationSelectTypeEnum selectType) {
        Intrinsics.checkNotNullParameter(selectType, "selectType");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", FinderAnalyticsConstants.FINDER_NAVI_CONTENT_SELECT_FRAGMENT);
        defaultMap.put(FinderAnalyticsConstants.FINDER_NAVI_KEY_MAP_ROUTE_EDIT_TYPE, selectType == NavigationSelectTypeEnum.START ? FinderAnalyticsConstants.FINDER_NAVI_VALUE_START_POINT : FinderAnalyticsConstants.FINDER_NAVI_VALUE_END_POINT);
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_NAVI_EVENT_MAP_ROUTE_EDIT_VIEW, defaultMap);
    }

    public final void trackMapRouteExitClick() {
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_NAVI_EVENT_MAP_ROUTE_EXIT_CLICK, getDefaultMap());
    }

    public final void trackMapRoutePageView(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", pageName);
        this.analyticsHelper.trackEvent("page_view", defaultMap);
    }

    public final void trackMapRouteSearchClick(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", FinderAnalyticsConstants.FINDER_NAVI_CONTENT_SELECT_FRAGMENT);
        defaultMap.put("search_keyword", key);
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_NAVI_EVENT_MAP_ROUTE_SEARCH_CLICK, defaultMap);
    }

    public final void trackMapRouteSearchResult(String key, int number) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", FinderAnalyticsConstants.FINDER_NAVI_CONTENT_SELECT_LIST_FRAGMENT);
        defaultMap.put("search_keyword", key);
        defaultMap.put("search_results_number", String.valueOf(number));
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_NAVI_EVENT_MAP_ROUTE_SEARCH_RESULT, defaultMap);
    }

    public final void trackMapRouteView(String routeStatus, String startPoint, String endPoint) {
        Intrinsics.checkNotNullParameter(routeStatus, "routeStatus");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", FinderAnalyticsConstants.FINDER_NAVI_CONTENT_MAP_FRAGMENT);
        defaultMap.put(FinderAnalyticsConstants.FINDER_NAVI_KEY_ROUTE_STATUS, routeStatus);
        defaultMap.put(FinderAnalyticsConstants.FINDER_NAVI_KEY_ROUTE_START_POINT, startPoint);
        defaultMap.put(FinderAnalyticsConstants.FINDER_NAVI_KEY_ROUTE_END_POINT, endPoint);
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_NAVI_EVENT_MAP_ROUTE_VIEW, defaultMap);
    }
}
