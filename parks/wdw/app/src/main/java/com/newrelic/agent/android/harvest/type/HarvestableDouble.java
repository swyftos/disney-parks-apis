package com.newrelic.agent.android.harvest.type;

import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public class HarvestableDouble extends HarvestableValue {
    private double value;

    public HarvestableDouble() {
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableValue, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public q asJsonPrimitive() {
        return new q(Double.valueOf(this.value));
    }

    public HarvestableDouble(double d) {
        this();
        this.value = d;
    }
}
