package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.n;
import com.newrelic.com.google.gson.q;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AgentHealthExceptions extends HarvestableObject {
    private static final h keyArray = new h();
    private final Map<String, AgentHealthException> agentHealthExceptions = new ConcurrentHashMap();

    public AgentHealthExceptions() {
        h hVar = keyArray;
        hVar.q(new q("ExceptionClass"));
        hVar.q(new q("Message"));
        hVar.q(new q("ThreadName"));
        hVar.q(new q("CallStack"));
        hVar.q(new q("Count"));
        hVar.q(new q("Extras"));
    }

    public void add(AgentHealthException agentHealthException) {
        String key = getKey(agentHealthException);
        synchronized (this.agentHealthExceptions) {
            try {
                AgentHealthException agentHealthException2 = this.agentHealthExceptions.get(key);
                if (agentHealthException2 == null) {
                    this.agentHealthExceptions.put(key, agentHealthException);
                } else {
                    agentHealthException2.increment();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public n asJsonObject() {
        n nVar = new n();
        h hVar = new h();
        Iterator<AgentHealthException> it = this.agentHealthExceptions.values().iterator();
        while (it.hasNext()) {
            hVar.q(it.next().asJsonArray());
        }
        nVar.q("Type", new q("AgentErrors"));
        nVar.q("Keys", keyArray);
        nVar.q("Data", hVar);
        return nVar;
    }

    public void clear() {
        synchronized (this.agentHealthExceptions) {
            this.agentHealthExceptions.clear();
        }
    }

    public Map<String, AgentHealthException> getAgentHealthExceptions() {
        return this.agentHealthExceptions;
    }

    public final String getKey(AgentHealthException agentHealthException) {
        String name = getClass().getName();
        if (agentHealthException == null) {
            return name;
        }
        return agentHealthException.getExceptionClass() + agentHealthException.getStackTrace()[0].toString();
    }

    public boolean isEmpty() {
        return this.agentHealthExceptions.isEmpty();
    }
}
