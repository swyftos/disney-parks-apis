package com.newrelic.agent.android.crash;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentImpl;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.harvest.ActivityHistory;
import com.newrelic.agent.android.harvest.DataToken;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.crash.ApplicationInfo;
import com.newrelic.agent.android.harvest.crash.DeviceInfo;
import com.newrelic.agent.android.harvest.crash.ExceptionInfo;
import com.newrelic.agent.android.harvest.crash.ThreadInfo;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.agent.android.hybrid.data.HexAttribute;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.n;
import com.newrelic.com.google.gson.p;
import com.newrelic.com.google.gson.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class Crash extends HarvestableObject {
    public static final int MAX_UPLOAD_COUNT = 3;
    public static final int PROTOCOL_VERSION = 1;
    private ActivityHistory activityHistory;
    private boolean analyticsEnabled;
    private final String appToken;
    private ApplicationInfo applicationInfo;
    protected String buildId;
    private DataToken dataToken;
    private DeviceInfo deviceInfo;
    private Collection<AnalyticsEvent> events;
    private ExceptionInfo exceptionInfo;
    private Set<AnalyticsAttribute> sessionAttributes;
    private List<ThreadInfo> threads;
    protected long timestamp;
    private int uploadCount;
    private final UUID uuid;

    public Crash(UUID uuid, String str, long j) {
        AgentImpl impl = Agent.getImpl();
        this.uuid = uuid;
        this.buildId = str;
        this.timestamp = j;
        this.appToken = getAppToken();
        this.deviceInfo = new DeviceInfo(impl.getDeviceInformation(), impl.getEnvironmentInformation());
        this.applicationInfo = new ApplicationInfo(impl.getApplicationInformation());
        this.exceptionInfo = new ExceptionInfo();
        this.threads = new ArrayList();
        this.activityHistory = new ActivityHistory(new ArrayList());
        this.sessionAttributes = new HashSet();
        this.events = new HashSet();
        this.analyticsEnabled = true;
        this.uploadCount = 0;
        this.dataToken = Harvest.getHarvestConfiguration().getDataToken();
    }

    public static Crash crashFromJsonString(String str) {
        n nVarG = p.c(str).g();
        Crash crash = new Crash(UUID.fromString(nVarG.u(AnalyticsAttribute.UUID_ATTRIBUTE).j()), nVarG.u(HexAttribute.HEX_ATTR_JSERROR_BUILDID).j(), nVarG.u(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE).i());
        crash.deviceInfo = DeviceInfo.newFromJson(nVarG.u("deviceInfo").g());
        crash.applicationInfo = ApplicationInfo.newFromJson(nVarG.u("appInfo").g());
        crash.exceptionInfo = ExceptionInfo.newFromJson(nVarG.u("exception").g());
        crash.threads = crash.newListFromJson(nVarG.u(AnalyticsAttribute.APP_EXIT_THREADS_ATTRIBUTE).e());
        crash.activityHistory = ActivityHistory.newFromJson(nVarG.u("activityHistory").e());
        crash.analyticsEnabled = nVarG.v("sessionAttributes") || nVarG.v("analyticsEvents");
        if (nVarG.v("sessionAttributes")) {
            crash.setSessionAttributes(AnalyticsAttribute.newFromJson(nVarG.u("sessionAttributes").g()));
        }
        if (nVarG.v("analyticsEvents")) {
            crash.setAnalyticsEvents(AnalyticsEvent.newFromJson(nVarG.u("analyticsEvents").e()));
        }
        if (nVarG.v("uploadCount")) {
            crash.uploadCount = nVarG.u("uploadCount").d();
        }
        crash.dataToken = DataToken.newFromJson(nVarG.u("dataToken").e());
        return crash;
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
    public n asJsonObject() {
        n nVar = new n();
        nVar.q("protocolVersion", new q((Number) 1));
        nVar.q(AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE, new q("Android"));
        nVar.q(AnalyticsAttribute.UUID_ATTRIBUTE, SafeJsonPrimitive.factory(this.uuid.toString()));
        nVar.q(HexAttribute.HEX_ATTR_JSERROR_BUILDID, SafeJsonPrimitive.factory(this.buildId));
        nVar.q(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE, SafeJsonPrimitive.factory(Long.valueOf(this.timestamp)));
        nVar.q("appToken", SafeJsonPrimitive.factory(this.appToken));
        nVar.q("deviceInfo", this.deviceInfo.asJsonObject());
        nVar.q("appInfo", this.applicationInfo.asJsonObject());
        nVar.q("exception", this.exceptionInfo.asJsonObject());
        nVar.q(AnalyticsAttribute.APP_EXIT_THREADS_ATTRIBUTE, getThreadsAsJson());
        nVar.q("activityHistory", this.activityHistory.asJsonArrayWithoutDuration());
        n nVar2 = new n();
        Set<AnalyticsAttribute> set = this.sessionAttributes;
        if (set != null) {
            for (AnalyticsAttribute analyticsAttribute : set) {
                nVar2.q(analyticsAttribute.getName(), analyticsAttribute.asJsonElement());
            }
        }
        nVar.q("sessionAttributes", nVar2);
        h hVar = new h();
        Collection<AnalyticsEvent> collection = this.events;
        if (collection != null) {
            Iterator<AnalyticsEvent> it = collection.iterator();
            while (it.hasNext()) {
                hVar.q(it.next().asJsonObject());
            }
        }
        nVar.q("analyticsEvents", hVar);
        nVar.q("dataToken", this.dataToken.asJsonArray());
        return nVar;
    }

    protected List<ThreadInfo> extractThreads(Throwable th) {
        return new ThreadInfo(th).allThreads();
    }

    protected String getAppToken() {
        return CrashReporter.getInstance() != null ? CrashReporter.getInstance().getAgentConfiguration().getApplicationToken() : "<missing app token>";
    }

    public Set<AnalyticsAttribute> getCrashSessionAttributes(Set<AnalyticsAttribute> set) {
        if (set == null) {
            return null;
        }
        HashSet hashSet = new HashSet(set);
        hashSet.add(new AnalyticsAttribute("obfuscated", getIsObfuscated()));
        if (FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage) && !Agent.hasReachableNetworkConnection(null)) {
            hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE, true));
            StatsEngine.notice().inc(MetricNames.OFFLINE_STORAGE_CRASH_COUNT);
        }
        if (FeatureFlag.featureEnabled(FeatureFlag.BackgroundReporting) && ApplicationStateMonitor.isAppInBackground()) {
            hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, true));
            StatsEngine.notice().inc(MetricNames.BACKGROUND_CRASH_COUNT);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    protected DataToken getDataToken() {
        return this.dataToken;
    }

    public ExceptionInfo getExceptionInfo() {
        return this.exceptionInfo;
    }

    public boolean getIsObfuscated() {
        return Agent.getIsObfuscated();
    }

    protected Throwable getRootCause(Throwable th) {
        return th != null ? th : new Throwable("Unknown cause");
    }

    public Set<AnalyticsAttribute> getSessionAttributes() {
        return this.sessionAttributes;
    }

    protected h getThreadsAsJson() {
        h hVar = new h();
        List<ThreadInfo> list = this.threads;
        if (list != null) {
            Iterator<ThreadInfo> it = list.iterator();
            while (it.hasNext()) {
                hVar.q(it.next().asJsonObject());
            }
        }
        return hVar;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getUploadCount() {
        return this.uploadCount;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public void incrementUploadCount() {
        this.uploadCount++;
    }

    public boolean isStale() {
        return this.uploadCount >= 3;
    }

    protected List<ThreadInfo> newListFromJson(h hVar) {
        return new ThreadInfo().newListFromJson(hVar);
    }

    public void setAnalyticsEvents(Collection<AnalyticsEvent> collection) {
        this.events = collection;
    }

    public void setDataToken(DataToken dataToken) {
        this.dataToken = dataToken;
    }

    public void setSessionAttributes(Set<AnalyticsAttribute> set) {
        this.sessionAttributes = getCrashSessionAttributes(set);
    }

    public Crash(Throwable th) {
        this(th, new HashSet(), new HashSet(), false);
    }

    public Crash(Throwable th, Set<AnalyticsAttribute> set, Collection<AnalyticsEvent> collection, boolean z) {
        AgentImpl impl = Agent.getImpl();
        Throwable rootCause = getRootCause(th);
        this.uuid = UUID.randomUUID();
        this.buildId = getSafeBuildId();
        this.timestamp = System.currentTimeMillis();
        this.appToken = getAppToken();
        this.deviceInfo = new DeviceInfo(impl.getDeviceInformation(), impl.getEnvironmentInformation());
        this.applicationInfo = new ApplicationInfo(impl.getApplicationInformation());
        this.exceptionInfo = new ExceptionInfo(rootCause);
        this.threads = extractThreads(rootCause);
        this.activityHistory = TraceMachine.getActivityHistory();
        this.sessionAttributes = getCrashSessionAttributes(set);
        this.events = collection;
        this.analyticsEnabled = z;
        this.uploadCount = 0;
        this.dataToken = Harvest.getHarvestConfiguration().getDataToken();
    }
}
