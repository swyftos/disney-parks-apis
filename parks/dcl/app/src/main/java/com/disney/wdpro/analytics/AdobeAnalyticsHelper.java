package com.disney.wdpro.analytics;

import android.content.Context;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.ExperienceEvent;
import com.adobe.marketing.mobile.MobileCore;
import com.disney.wdpro.analytics.products.ProductsCustomFormattingUtil;
import com.disney.wdpro.analytics.tracking.AdobeTrackingHelper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class AdobeAnalyticsHelper implements AnalyticsHelper {
    private static boolean initCompleted;
    private AdobeTrackingHelper adobeTrackingHelper;
    private Map<String, String> analyticsDefaultContext;
    private ExecutorService analyticsExecutor;
    private Context context;
    private final CrashHelper crashHelper;
    private final AnalyticsEnvironment environment;
    private String previousAction;
    private String previousState;
    private ProductsCustomFormattingUtil productsCustomFormattingUtil;
    private List<AnalyticsModel> trackActionPendingList;

    public AdobeAnalyticsHelper(AnalyticsEnvironment analyticsEnvironment, CrashHelper crashHelper, ProductsCustomFormattingUtil productsCustomFormattingUtil, AnalyticsListener analyticsListener, AnalyticsSecretConfig analyticsSecretConfig) {
        this.analyticsExecutor = Executors.newSingleThreadExecutor();
        this.trackActionPendingList = Lists.newArrayList();
        AnalyticsEnvironment analyticsEnvironment2 = (AnalyticsEnvironment) Preconditions.checkNotNull(analyticsEnvironment);
        this.environment = analyticsEnvironment2;
        this.crashHelper = (CrashHelper) Preconditions.checkNotNull(crashHelper);
        this.productsCustomFormattingUtil = (ProductsCustomFormattingUtil) Preconditions.checkNotNull(productsCustomFormattingUtil);
        HashMap mapNewHashMap = Maps.newHashMap();
        this.analyticsDefaultContext = mapNewHashMap;
        mapNewHashMap.put("app.instance.id", analyticsEnvironment2.getUniqueAppId());
        this.analyticsDefaultContext.put("buildinfo", getAppBuildInfo());
        this.adobeTrackingHelper = new AdobeTrackingHelper(analyticsSecretConfig);
    }

    @Inject
    public AdobeAnalyticsHelper(AnalyticsEnvironment analyticsEnvironment, CrashHelper crashHelper, ProductsCustomFormattingUtil productsCustomFormattingUtil) {
        this(analyticsEnvironment, crashHelper, productsCustomFormattingUtil, null, null);
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public Map<String, String> getDefaultContext() {
        return new HashMap();
    }

    private synchronized Map<String, String> refreshDefaultContext() {
        try {
            this.analyticsDefaultContext.put("guest.swid", getAnalyticsSwid());
            String str = this.previousState;
            if (str != null) {
                this.analyticsDefaultContext.put(AnalyticsConstants.LAST_STATE, str);
            }
            String str2 = this.previousAction;
            if (str2 != null) {
                this.analyticsDefaultContext.put("previous.action", str2);
            }
            if (!this.environment.isRelease()) {
                this.analyticsDefaultContext.put("uniqueHitID", this.environment.getUniqueAppId() + "_" + System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
        return Maps.newHashMap(this.analyticsDefaultContext);
    }

    private Map<String, String> mergeWithDefault(Map<String, String> map) {
        Map<String, String> mapRefreshDefaultContext = refreshDefaultContext();
        if (map != null) {
            mapRefreshDefaultContext.putAll(map);
        }
        return mapRefreshDefaultContext;
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackStateWithSTEM(String str, String str2, Map<String, String> map) {
        if ("ignore".equals(str)) {
            return;
        }
        Map<String, String> mapMergeWithDefault = mergeWithDefault(map);
        if (Strings.isNullOrEmpty(str)) {
            return;
        }
        if (initCompleted) {
            sendTrackState(str, mapMergeWithDefault);
            this.previousState = str;
        }
        this.crashHelper.sendBreadcrumb(str, true);
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackAction(String str, Map<String, String> map) {
        trackAction(str, map, true);
    }

    private void trackAction(String str, Map<String, String> map, boolean z) {
        Preconditions.checkState(!Strings.isNullOrEmpty(str), "Action must be specified.");
        Map<String, String> defaultContext = getDefaultContext();
        if (z) {
            map = mergeWithDefault(map);
        } else if (map == null) {
            map = defaultContext;
        }
        if (initCompleted) {
            sendTrackAction(str, map);
            this.previousAction = str;
        }
        this.crashHelper.sendBreadcrumb(str);
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public final void trackAction(String str, Map.Entry<String, String>... entryArr) {
        Map<String, String> defaultContext = getDefaultContext();
        if (entryArr != null) {
            for (Map.Entry<String, String> entry : entryArr) {
                defaultContext.put(entry.getKey(), entry.getValue());
            }
        }
        trackAction(str, defaultContext, true);
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void setEdgeAsDefaultTracker(Boolean bool) {
        this.adobeTrackingHelper.setEdgeAsDefaultTracker(bool.booleanValue(), this.context);
    }

    private String getAnalyticsSwid() {
        String swid = this.environment.getSwid();
        return Strings.isNullOrEmpty(swid) ? "SwidNotPassed" : swid;
    }

    private String getAppBuildInfo() {
        return String.format("%s %s (%s)", this.environment.getAppName(), this.environment.getVersionName(), this.environment.getBuildVersion());
    }

    private void sendTrackAction(String str, Map<String, String> map) {
        if (this.adobeTrackingHelper.getIsEdgeEnableFromCouchbase()) {
            sendTrackActionOrStateThrowEdge(str, map, "action");
        }
        if (this.adobeTrackingHelper.isAdobeAnalyticsEnabled()) {
            MobileCore.trackAction(str, map);
        }
    }

    private void sendTrackActionOrStateThrowEdge(String str, Map<String, String> map, String str2) {
        HashMap map2 = new HashMap(map);
        if (map.containsKey(AnalyticsConstants.PRODUCTS)) {
            map2.put(this.productsCustomFormattingUtil.getMasterKey(), this.productsCustomFormattingUtil.parseProducts(map.get(AnalyticsConstants.PRODUCTS)));
        }
        map2.put(str2, str);
        map2.put(AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, str2);
        Edge.sendEvent(new ExperienceEvent.Builder().setXdmSchema(map2).build(), null);
    }

    private void sendTrackState(String str, Map<String, String> map) {
        if (this.adobeTrackingHelper.getIsEdgeEnableFromCouchbase()) {
            sendTrackActionOrStateThrowEdge(str, map, "state");
        }
        if (this.adobeTrackingHelper.isAdobeAnalyticsEnabled()) {
            MobileCore.trackState(str, map);
        }
    }
}
