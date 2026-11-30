package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.harvest.type.BaseHarvestable;
import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.agent.android.metric.Metric;
import com.newrelic.agent.android.metric.MetricStore;
import com.newrelic.com.google.gson.e;
import com.newrelic.com.google.gson.h;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MachineMeasurements extends HarvestableArray {
    protected final MetricStore metrics = new MetricStore();

    public void addMetric(String str, double d) {
        Metric metric = new Metric(str);
        metric.sample(d);
        addMetric(metric);
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public h asJsonArray() {
        h hVar = new h();
        for (Metric metric : this.metrics.getAll()) {
            h hVar2 = new h();
            HashMap map = new HashMap();
            map.put("name", metric.getName());
            map.put("scope", metric.getStringScope());
            hVar2.q(new e().z(map, BaseHarvestable.GSON_STRING_MAP_TYPE));
            hVar2.q(metric.asJsonObject());
            hVar.q(hVar2);
        }
        return hVar;
    }

    public void clear() {
        this.metrics.clear();
    }

    public MetricStore getMetrics() {
        return this.metrics;
    }

    public boolean isEmpty() {
        return this.metrics.isEmpty();
    }

    public void addMetric(Metric metric) {
        this.metrics.add(metric);
    }
}
