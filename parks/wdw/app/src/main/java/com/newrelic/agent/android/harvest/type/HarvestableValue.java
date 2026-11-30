package com.newrelic.agent.android.harvest.type;

import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HarvestableValue extends BaseHarvestable {
    public HarvestableValue() {
        super(Harvestable.Type.VALUE);
    }

    @Override // com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public abstract q asJsonPrimitive();
}
