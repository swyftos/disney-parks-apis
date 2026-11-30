package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.com.google.gson.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class Events extends HarvestableArray {
    private final Collection<Event> events = new ArrayList();

    public void addEvent(Event event) {
        this.events.add(event);
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public h asJsonArray() {
        h hVar = new h();
        Iterator<Event> it = this.events.iterator();
        while (it.hasNext()) {
            hVar.q(it.next().asJson());
        }
        return hVar;
    }
}
