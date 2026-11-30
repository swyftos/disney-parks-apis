package com.newrelic.agent.android.harvest.type;

import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public class HarvestableLong extends HarvestableValue {
    private long value;

    public HarvestableLong() {
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableValue, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public q asJsonPrimitive() {
        return new q(Long.valueOf(this.value));
    }

    public HarvestableLong(long j) {
        this();
        this.value = j;
    }
}
