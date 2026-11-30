package com.newrelic.agent.android.aei;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentImpl;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.crash.CrashReporter;
import com.newrelic.agent.android.harvest.DataToken;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.crash.ApplicationInfo;
import com.newrelic.agent.android.harvest.crash.DeviceInfo;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.agent.android.hybrid.data.HexAttribute;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.p;
import com.newrelic.com.google.gson.q;
import com.newrelic.com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class Error extends HarvestableObject {
    public static final int PROTOCOL_VERSION = 1;
    private static final com.newrelic.com.google.gson.e gson = new com.newrelic.com.google.gson.f().b();
    private final String agentName;
    private final String agentVersion;
    private ApplicationInfo applicationInfo;
    protected String buildId;
    private DataToken dataToken;
    private DeviceInfo deviceInfo;
    private HashMap<String, Object> event;
    private Set<AnalyticsAttribute> sessionAttributes;
    protected long timestamp;

    public Error(String str, long j) {
        AgentImpl impl = Agent.getImpl();
        this.agentVersion = Agent.getVersion();
        this.buildId = str;
        this.timestamp = j;
        this.deviceInfo = new DeviceInfo(impl.getDeviceInformation(), impl.getEnvironmentInformation());
        this.applicationInfo = new ApplicationInfo(impl.getApplicationInformation());
        this.sessionAttributes = new HashSet();
        this.event = new HashMap<>();
        this.agentName = impl.getDeviceInformation().getAgentName();
        this.dataToken = Harvest.getHarvestConfiguration().getDataToken();
    }

    public static Error ErrorFromJsonString(String str) {
        com.newrelic.com.google.gson.n nVarG = p.c(str).g();
        Error error = new Error(nVarG.u(HexAttribute.HEX_ATTR_JSERROR_BUILDID).j(), nVarG.u(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE).i());
        error.deviceInfo = DeviceInfo.newFromJson(nVarG.u("deviceInfo").g());
        error.applicationInfo = ApplicationInfo.newFromJson(nVarG.u("appInfo").g());
        if (nVarG.v("sessionAttributes")) {
            error.setSessionAttributes(AnalyticsAttribute.newFromJson(nVarG.u("sessionAttributes").g()));
        }
        if (nVarG.v("analyticsEvents")) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.newrelic.com.google.gson.k> it = nVarG.u("analyticsEvents").e().iterator();
            while (it.hasNext()) {
                arrayList.add((HashMap) gson.g(it.next(), new TypeToken<HashMap<String, Object>>() { // from class: com.newrelic.agent.android.aei.Error.1
                }.getType()));
            }
            if (!arrayList.isEmpty()) {
                error.setAnalyticsEvents((HashMap) arrayList.get(0));
            }
        }
        error.dataToken = DataToken.newFromJson(nVarG.u("dataToken").e());
        return error;
    }

    public static String getBuildId() {
        return Agent.getBuildId();
    }

    public static String getSafeBuildId() {
        String buildId = getBuildId();
        if (buildId != null && !buildId.isEmpty()) {
            return buildId;
        }
        String buildId2 = Agent.getBuildId();
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_CRASH_INVALID_BUILDID);
        if (buildId2 != null && !buildId2.isEmpty()) {
            return buildId2;
        }
        AgentLogManager.getAgentLog().error("Invalid (null or empty) build ID detected! Crash will be ignored by collector.");
        return buildId2;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public com.newrelic.com.google.gson.n asJsonObject() {
        com.newrelic.com.google.gson.n nVar = new com.newrelic.com.google.gson.n();
        nVar.q("agentName", new q(this.agentName));
        nVar.q("agentVersion", new q(this.agentVersion));
        nVar.q("protocolVersion", new q((Number) 1));
        nVar.q(AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE, new q("Android"));
        nVar.q(HexAttribute.HEX_ATTR_JSERROR_BUILDID, SafeJsonPrimitive.factory(this.buildId));
        nVar.q(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE, SafeJsonPrimitive.factory(Long.valueOf(this.timestamp)));
        nVar.q("deviceInfo", this.deviceInfo.asJsonObject());
        nVar.q("appInfo", this.applicationInfo.asJsonObject());
        com.newrelic.com.google.gson.n nVar2 = new com.newrelic.com.google.gson.n();
        Set<AnalyticsAttribute> set = this.sessionAttributes;
        if (set != null) {
            for (AnalyticsAttribute analyticsAttribute : set) {
                nVar2.q(analyticsAttribute.getName(), analyticsAttribute.asJsonElement());
            }
        }
        nVar.q("sessionAttributes", nVar2);
        com.newrelic.com.google.gson.h hVar = new com.newrelic.com.google.gson.h();
        HashMap<String, Object> map = this.event;
        if (map != null) {
            hVar.q(gson.y(map));
        }
        nVar.q("analyticsEvents", hVar);
        nVar.q("dataToken", this.dataToken.asJsonArray());
        return nVar;
    }

    protected String getAppToken() {
        return CrashReporter.getInstance() != null ? CrashReporter.getInstance().getAgentConfiguration().getApplicationToken() : "<missing app token>";
    }

    protected DataToken getDataToken() {
        return this.dataToken;
    }

    public Set<AnalyticsAttribute> getErrorSessionAttributes(Set<AnalyticsAttribute> set) {
        if (set == null) {
            return null;
        }
        HashSet hashSet = new HashSet(set);
        if (FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage) && !Agent.hasReachableNetworkConnection(null)) {
            hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE, true));
            StatsEngine.notice().inc(MetricNames.OFFLINE_STORAGE_CRASH_COUNT);
        }
        if (FeatureFlag.featureEnabled(FeatureFlag.BackgroundReporting) && ApplicationStateMonitor.isAppInBackground()) {
            hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, true));
            StatsEngine.notice().inc(MetricNames.BACKGROUND_CRASH_COUNT);
        }
        hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.HARVEST_ACCOUNT_ID_ATTRIBUTE, Harvest.getHarvestConfiguration().getAccount_id()));
        return Collections.unmodifiableSet(hashSet);
    }

    public boolean getIsObfuscated() {
        return Agent.getIsObfuscated();
    }

    public Set<AnalyticsAttribute> getSessionAttributes() {
        return this.sessionAttributes;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setAnalyticsEvents(HashMap<String, Object> map) {
        this.event = map;
    }

    public void setDataToken(DataToken dataToken) {
        this.dataToken = dataToken;
    }

    public void setSessionAttributes(Set<AnalyticsAttribute> set) {
        this.sessionAttributes = getErrorSessionAttributes(set);
    }

    public Error(Set<AnalyticsAttribute> set, HashMap<String, Object> map) {
        this(set, map, null);
    }

    public Error(Set<AnalyticsAttribute> set, HashMap<String, Object> map, AEISessionMapper.AEISessionMeta aEISessionMeta) {
        AgentImpl impl = Agent.getImpl();
        this.agentVersion = Agent.getVersion();
        this.buildId = getSafeBuildId();
        this.timestamp = System.currentTimeMillis();
        this.deviceInfo = new DeviceInfo(impl.getDeviceInformation(), impl.getEnvironmentInformation());
        this.applicationInfo = new ApplicationInfo(impl.getApplicationInformation());
        this.sessionAttributes = getErrorSessionAttributes(set);
        this.agentName = impl.getDeviceInformation().getAgentName();
        this.event = map;
        DataToken dataToken = Harvest.getHarvestConfiguration().getDataToken();
        this.dataToken = dataToken;
        if (aEISessionMeta != null) {
            dataToken.setAgentId(aEISessionMeta.realAgentId);
        }
    }
}
