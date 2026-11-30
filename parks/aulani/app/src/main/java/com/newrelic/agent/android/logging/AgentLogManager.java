package com.newrelic.agent.android.logging;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class AgentLogManager {
    private static DefaultAgentLog instance = new DefaultAgentLog();

    public static AgentLog getAgentLog() {
        return instance;
    }

    public static void setAgentLog(AgentLog agentLog) {
        instance.setImpl(agentLog);
    }
}
