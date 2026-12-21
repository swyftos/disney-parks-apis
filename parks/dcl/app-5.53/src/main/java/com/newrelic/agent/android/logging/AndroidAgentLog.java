package com.newrelic.agent.android.logging;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class AndroidAgentLog implements AgentLog {
    protected static final String TAG = "newrelic";
    protected int level = 3;

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void audit(String str) {
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void debug(String str) {
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void error(String str) {
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void error(String str, Throwable th) {
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void info(String str) {
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void verbose(String str) {
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void warn(String str) {
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public int getLevel() {
        return this.level;
    }

    @Override // com.newrelic.agent.android.logging.AgentLog
    public void setLevel(int i) {
        if (i <= 6 && i >= 1) {
            this.level = i;
            return;
        }
        throw new IllegalArgumentException("Log level is not between ERROR and AUDIT");
    }
}
