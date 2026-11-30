package com.newrelic.agent.android.harvest.type;

import com.newrelic.com.google.gson.e;
import com.newrelic.com.google.gson.n;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HarvestableObject extends BaseHarvestable {
    public HarvestableObject() {
        super(Harvestable.Type.OBJECT);
    }

    public static HarvestableObject fromMap(final Map<String, String> map) {
        return new HarvestableObject() { // from class: com.newrelic.agent.android.harvest.type.HarvestableObject.1
            @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
            public n asJsonObject() {
                return (n) new e().z(map, BaseHarvestable.GSON_STRING_MAP_TYPE);
            }
        };
    }

    @Override // com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public abstract n asJsonObject();
}
