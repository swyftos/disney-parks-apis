package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.k;
import com.newrelic.com.google.gson.n;
import com.newrelic.com.google.gson.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class HarvestData extends HarvestableArray implements HarvestConfigurable {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private double harvestTimeDelta;
    private DataToken dataToken = new DataToken();
    private HttpTransactions httpTransactions = new HttpTransactions();
    private ActivityTraces activityTraces = new ActivityTraces();
    private MachineMeasurements machineMeasurements = new MachineMeasurements();
    private DeviceInformation deviceInformation = Agent.getDeviceInformation();
    private AgentHealth agentHealth = new AgentHealth();
    private Set<AnalyticsAttribute> sessionAttributes = new HashSet();
    private Collection<AnalyticsEvent> analyticsEvents = new ArrayList();
    private boolean analyticsEnabled = false;

    /* JADX INFO: renamed from: com.newrelic.agent.android.harvest.HarvestData$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$newrelic$agent$android$analytics$AnalyticsAttribute$AttributeDataType;

        static {
            int[] iArr = new int[AnalyticsAttribute.AttributeDataType.values().length];
            $SwitchMap$com$newrelic$agent$android$analytics$AnalyticsAttribute$AttributeDataType = iArr;
            try {
                iArr[AnalyticsAttribute.AttributeDataType.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$analytics$AnalyticsAttribute$AttributeDataType[AnalyticsAttribute.AttributeDataType.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$analytics$AnalyticsAttribute$AttributeDataType[AnalyticsAttribute.AttributeDataType.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public h asJsonArray() {
        h hVar = new h();
        hVar.q(this.dataToken.asJson());
        hVar.q(this.deviceInformation.asJson());
        hVar.q(new q(Double.valueOf(this.harvestTimeDelta)));
        hVar.q(this.httpTransactions.asJson());
        hVar.q(this.machineMeasurements.asJson());
        hVar.q(new h());
        k kVarAsJson = this.activityTraces.asJson();
        String string = kVarAsJson.toString();
        if (string.length() >= Harvest.getHarvestConfiguration().getActivity_trace_max_size() || !FeatureFlag.featureEnabled(FeatureFlag.DefaultInteractions)) {
            StatsEngine.get().sample(MetricNames.SUPPORTABILITY_TRACES_DROPPED, string.length());
            hVar.q(new h());
        } else {
            hVar.q(kVarAsJson);
        }
        hVar.q(this.agentHealth.asJson());
        if (this.analyticsEnabled) {
            n nVar = new n();
            for (AnalyticsAttribute analyticsAttribute : this.sessionAttributes) {
                int i = AnonymousClass1.$SwitchMap$com$newrelic$agent$android$analytics$AnalyticsAttribute$AttributeDataType[analyticsAttribute.getAttributeDataType().ordinal()];
                if (i == 1) {
                    nVar.t(analyticsAttribute.getName(), analyticsAttribute.getStringValue());
                } else if (i == 2) {
                    nVar.s(analyticsAttribute.getName(), Double.valueOf(analyticsAttribute.getDoubleValue()));
                } else if (i == 3) {
                    nVar.r(analyticsAttribute.getName(), Boolean.valueOf(analyticsAttribute.getBooleanValue()));
                }
            }
            hVar.q(nVar);
            h hVar2 = new h();
            Iterator<AnalyticsEvent> it = this.analyticsEvents.iterator();
            while (it.hasNext()) {
                hVar2.q(it.next().asJsonObject());
            }
            hVar.q(hVar2);
        }
        return hVar;
    }

    public ActivityTraces getActivityTraces() {
        return this.activityTraces;
    }

    public AgentHealth getAgentHealth() {
        return this.agentHealth;
    }

    public Collection<AnalyticsEvent> getAnalyticsEvents() {
        return this.analyticsEvents;
    }

    public DataToken getDataToken() {
        return this.dataToken;
    }

    public DeviceInformation getDeviceInformation() {
        return this.deviceInformation;
    }

    public HttpTransactions getHttpTransactions() {
        return this.httpTransactions;
    }

    public MachineMeasurements getMachineMeasurements() {
        return this.machineMeasurements;
    }

    public MachineMeasurements getMetrics() {
        return getMachineMeasurements();
    }

    public Set<AnalyticsAttribute> getSessionAttributes() {
        return this.sessionAttributes;
    }

    public boolean isAnalyticsEnabled() {
        return this.analyticsEnabled;
    }

    public boolean isValid() {
        return this.dataToken.isValid();
    }

    public void reset() {
        this.httpTransactions.clear();
        this.activityTraces.clear();
        this.machineMeasurements.clear();
        this.agentHealth.clear();
        this.sessionAttributes.clear();
        this.analyticsEvents.clear();
    }

    public void setActivityTraces(ActivityTraces activityTraces) {
        this.activityTraces = activityTraces;
    }

    public void setAnalyticsEnabled(boolean z) {
        this.analyticsEnabled = z;
    }

    public void setAnalyticsEvents(Collection<AnalyticsEvent> collection) {
        this.analyticsEvents = new ArrayList(collection);
    }

    public void setDataToken(DataToken dataToken) {
        if (dataToken != null) {
            this.dataToken = dataToken;
        }
    }

    public void setDeviceInformation(DeviceInformation deviceInformation) {
        this.deviceInformation = deviceInformation;
    }

    public void setHarvestTimeDelta(double d) {
        this.harvestTimeDelta = d;
    }

    public void setHttpTransactions(HttpTransactions httpTransactions) {
        this.httpTransactions = httpTransactions;
    }

    public void setMachineMeasurements(MachineMeasurements machineMeasurements) {
        this.machineMeasurements = machineMeasurements;
    }

    public void setSessionAttributes(Set<AnalyticsAttribute> set) {
        log.debug("HarvestData.setSessionAttributes invoked with attribute set " + String.valueOf(set));
        this.sessionAttributes = new HashSet(set);
    }

    public String toString() {
        return "HarvestData{dataToken=" + String.valueOf(this.dataToken) + ", deviceInformation=" + String.valueOf(this.deviceInformation) + ", harvestTimeDelta=" + this.harvestTimeDelta + ", httpTransactions=" + String.valueOf(this.httpTransactions) + ", machineMeasurements=" + String.valueOf(this.machineMeasurements) + ", activityTraces=" + String.valueOf(this.activityTraces) + ", sessionAttributes=" + String.valueOf(this.sessionAttributes) + ", analyticsAttributes=" + String.valueOf(this.analyticsEvents) + "}";
    }

    @Override // com.newrelic.agent.android.harvest.HarvestConfigurable
    public void updateConfiguration(HarvestConfiguration harvestConfiguration) {
        setDataToken(harvestConfiguration.getDataToken());
    }
}
