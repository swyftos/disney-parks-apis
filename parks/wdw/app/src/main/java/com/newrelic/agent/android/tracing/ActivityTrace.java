package com.newrelic.agent.android.tracing;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.Measurements;
import com.newrelic.agent.android.TaskQueue;
import com.newrelic.agent.android.activity.NamedActivity;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.harvest.ActivitySighting;
import com.newrelic.agent.android.harvest.ConnectInformation;
import com.newrelic.agent.android.harvest.type.BaseHarvestable;
import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.Metric;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.e;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.n;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTrace extends HarvestableArray {
    public static final int MAX_TRACES = 2000;
    private static final String SIZE_NORMAL = "NORMAL";
    public static final String TRACE_VERSION = "1.0";
    private boolean complete;
    public long lastUpdatedAt;
    private final AgentLog log;
    private NamedActivity measuredActivity;
    private final Set<UUID> missingChildren;
    public final Metric networkCountMetric;
    public final Metric networkTimeMetric;
    private final HashMap<String, String> params;
    public ActivitySighting previousActivity;
    private long reportAttemptCount;
    public Trace rootTrace;
    public long startedAt;
    private int traceCount;
    private final ConcurrentHashMap<UUID, Trace> traces;
    private Map<Sample.SampleType, Collection<Sample>> vitals;
    private static final HashMap<String, String> ENVIRONMENT_TYPE = new HashMap<String, String>() { // from class: com.newrelic.agent.android.tracing.ActivityTrace.1
        {
            put(AnalyticsAttribute.TYPE_ATTRIBUTE, "ENVIRONMENT");
        }
    };
    private static final HashMap<String, String> VITALS_TYPE = new HashMap<String, String>() { // from class: com.newrelic.agent.android.tracing.ActivityTrace.2
        {
            put(AnalyticsAttribute.TYPE_ATTRIBUTE, "VITALS");
        }
    };
    private static final HashMap<String, String> ACTIVITY_HISTORY_TYPE = new HashMap<String, String>() { // from class: com.newrelic.agent.android.tracing.ActivityTrace.3
        {
            put(AnalyticsAttribute.TYPE_ATTRIBUTE, "ACTIVITY_HISTORY");
        }
    };

    public ActivityTrace() {
        this.traces = new ConcurrentHashMap<>();
        this.traceCount = 0;
        this.missingChildren = Collections.synchronizedSet(new HashSet());
        this.reportAttemptCount = 0L;
        this.complete = false;
        this.params = new HashMap<>();
        this.log = AgentLogManager.getAgentLog();
        this.networkCountMetric = new Metric(MetricNames.ACTIVITY_NETWORK_METRIC_COUNT_FORMAT);
        this.networkTimeMetric = new Metric(MetricNames.ACTIVITY_NETWORK_METRIC_TIME_FORMAT);
    }

    private h getEnvironment() {
        h hVar = new h();
        e eVar = new e();
        HashMap<String, String> map = ENVIRONMENT_TYPE;
        Type type = BaseHarvestable.GSON_STRING_MAP_TYPE;
        hVar.q(eVar.z(map, type));
        hVar.r(new ConnectInformation(Agent.getApplicationInformation(), Agent.getDeviceInformation()).asJsonArray());
        HashMap map2 = new HashMap();
        map2.put("size", SIZE_NORMAL);
        hVar.q(new e().z(map2, type));
        return hVar;
    }

    private h getPreviousActivityAsJson() {
        h hVar = new h();
        hVar.q(new e().z(ACTIVITY_HISTORY_TYPE, BaseHarvestable.GSON_STRING_MAP_TYPE));
        hVar.r(this.previousActivity.asJsonArray());
        return hVar;
    }

    private h getVitalsAsJson() {
        h hVar = new h();
        hVar.q(new e().z(VITALS_TYPE, BaseHarvestable.GSON_STRING_MAP_TYPE));
        n nVar = new n();
        Map<Sample.SampleType, Collection<Sample>> map = this.vitals;
        if (map != null) {
            for (Map.Entry<Sample.SampleType, Collection<Sample>> entry : map.entrySet()) {
                h hVar2 = new h();
                for (Sample sample : entry.getValue()) {
                    if (sample.getTimestamp() <= this.lastUpdatedAt) {
                        hVar2.q(sample.asJsonArray());
                    }
                }
                nVar.q(entry.getKey().toString(), hVar2);
            }
        }
        hVar.q(nVar);
        return hVar;
    }

    private h traceToTree(Trace trace) {
        h hVar = new h();
        trace.prepareForSerialization();
        hVar.q(new e().z(trace.getParams(), BaseHarvestable.GSON_STRING_MAP_TYPE));
        hVar.q(SafeJsonPrimitive.factory(Long.valueOf(trace.entryTimestamp)));
        hVar.q(SafeJsonPrimitive.factory(Long.valueOf(trace.exitTimestamp)));
        hVar.q(SafeJsonPrimitive.factory(trace.displayName));
        h hVar2 = new h();
        hVar2.q(SafeJsonPrimitive.factory(Long.valueOf(trace.threadId)));
        hVar2.q(SafeJsonPrimitive.factory(trace.threadName));
        hVar.q(hVar2);
        if (trace.getChildren().isEmpty()) {
            hVar.q(new h());
            return hVar;
        }
        h hVar3 = new h();
        Iterator<UUID> it = trace.getChildren().iterator();
        while (it.hasNext()) {
            Trace trace2 = this.traces.get(it.next());
            if (trace2 != null) {
                hVar3.q(traceToTree(trace2));
            }
        }
        hVar.q(hVar3);
        return hVar;
    }

    public void addCompletedTrace(Trace trace) {
        if (trace.getType() == TraceType.NETWORK) {
            this.networkCountMetric.sample(1.0d);
            this.networkTimeMetric.sample(trace.getDurationAsSeconds());
            Trace trace2 = this.rootTrace;
            if (trace2 != null) {
                trace2.childExclusiveTime += trace.getDurationAsMilliseconds();
            }
        }
        trace.traceMachine = null;
        this.missingChildren.remove(trace.myUUID);
        if (this.traceCount > 2000) {
            this.log.verbose("Maximum trace limit reached, discarding trace " + String.valueOf(trace.myUUID));
            return;
        }
        this.traces.put(trace.myUUID, trace);
        this.traceCount++;
        long j = trace.exitTimestamp;
        Trace trace3 = this.rootTrace;
        if (j > trace3.exitTimestamp) {
            trace3.exitTimestamp = j;
        }
        this.log.verbose("Added trace " + trace.myUUID.toString() + " missing children: " + this.missingChildren.size());
        this.lastUpdatedAt = System.currentTimeMillis();
    }

    public void addTrace(Trace trace) {
        this.missingChildren.add(trace.myUUID);
        this.lastUpdatedAt = System.currentTimeMillis();
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public h asJsonArray() {
        h hVar = new h();
        if (!this.complete) {
            this.log.verbose("Attempted to serialize trace " + this.rootTrace.myUUID.toString() + " but it has yet to be finalized");
            return null;
        }
        hVar.q(new e().z(this.params, BaseHarvestable.GSON_STRING_MAP_TYPE));
        hVar.q(SafeJsonPrimitive.factory(Long.valueOf(this.rootTrace.entryTimestamp)));
        hVar.q(SafeJsonPrimitive.factory(Long.valueOf(this.rootTrace.exitTimestamp)));
        hVar.q(SafeJsonPrimitive.factory(this.rootTrace.displayName));
        h hVar2 = new h();
        hVar2.q(getEnvironment());
        hVar2.q(traceToTree(this.rootTrace));
        hVar2.q(getVitalsAsJson());
        if (this.previousActivity != null) {
            hVar2.q(getPreviousActivityAsJson());
        }
        hVar.q(hVar2);
        return hVar;
    }

    public void complete() {
        AgentLog agentLog = this.log;
        Trace trace = this.rootTrace;
        agentLog.debug("Completing trace of " + trace.displayName + ":" + trace.myUUID.toString() + "(" + this.traces.size() + " traces)");
        Trace trace2 = this.rootTrace;
        if (trace2.exitTimestamp == 0) {
            trace2.exitTimestamp = System.currentTimeMillis();
        }
        if (this.traces.isEmpty()) {
            this.rootTrace.traceMachine = null;
            this.complete = true;
            Measurements.endActivityWithoutMeasurement(this.measuredActivity);
        } else {
            this.measuredActivity.setEndTime(this.rootTrace.exitTimestamp);
            Measurements.endActivity(this.measuredActivity);
            this.rootTrace.traceMachine = null;
            this.complete = true;
            TaskQueue.queue(this);
        }
    }

    public void discard() {
        AgentLog agentLog = this.log;
        Trace trace = this.rootTrace;
        agentLog.debug("Discarding trace of " + trace.displayName + ":" + trace.myUUID.toString() + "(" + this.traces.size() + " traces)");
        this.rootTrace.traceMachine = null;
        this.complete = true;
        Measurements.endActivityWithoutMeasurement(this.measuredActivity);
    }

    public String getActivityName() {
        int iIndexOf;
        Trace trace = this.rootTrace;
        if (trace == null) {
            return "<activity>";
        }
        String str = trace.displayName;
        return (str == null || (iIndexOf = str.indexOf(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX)) <= 0) ? str : str.substring(0, iIndexOf);
    }

    public String getId() {
        Trace trace = this.rootTrace;
        if (trace == null) {
            return null;
        }
        return trace.myUUID.toString();
    }

    public long getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public long getReportAttemptCount() {
        return this.reportAttemptCount;
    }

    public Map<UUID, Trace> getTraces() {
        return this.traces;
    }

    public boolean hasMissingChildren() {
        return !this.missingChildren.isEmpty();
    }

    public void incrementReportAttemptCount() {
        this.reportAttemptCount++;
    }

    public boolean isComplete() {
        return this.complete;
    }

    public void setLastUpdatedAt(long j) {
        this.lastUpdatedAt = j;
    }

    public void setVitals(Map<Sample.SampleType, Collection<Sample>> map) {
        this.vitals = map;
    }

    public ActivityTrace(Trace trace) {
        this.traces = new ConcurrentHashMap<>();
        this.traceCount = 0;
        this.missingChildren = Collections.synchronizedSet(new HashSet());
        this.reportAttemptCount = 0L;
        this.complete = false;
        HashMap<String, String> map = new HashMap<>();
        this.params = map;
        this.log = AgentLogManager.getAgentLog();
        this.networkCountMetric = new Metric(MetricNames.ACTIVITY_NETWORK_METRIC_COUNT_FORMAT);
        this.networkTimeMetric = new Metric(MetricNames.ACTIVITY_NETWORK_METRIC_TIME_FORMAT);
        this.rootTrace = trace;
        long j = trace.entryTimestamp;
        this.lastUpdatedAt = j;
        this.startedAt = j;
        map.put("traceVersion", TRACE_VERSION);
        map.put(AnalyticsAttribute.TYPE_ATTRIBUTE, "ACTIVITY");
        NamedActivity namedActivity = (NamedActivity) Measurements.startActivity(trace.displayName);
        this.measuredActivity = namedActivity;
        namedActivity.setStartTime(trace.entryTimestamp);
    }
}
