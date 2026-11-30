package com.newrelic.agent.android.logging;

import com.newrelic.agent.android.AgentConfiguration;

/* JADX INFO: loaded from: classes4.dex */
public class LoggingConfiguration {

    @ci0.c("enabled")
    boolean enabled;

    @ci0.c("level")
    LogLevel level;

    public LoggingConfiguration() {
        this(false, LogLevel.NONE);
    }

    public LogLevel getLogLevel() {
        return this.level;
    }

    public boolean getLoggingEnabled() {
        return this.enabled;
    }

    public void setConfiguration(AgentConfiguration agentConfiguration) {
        setConfiguration(agentConfiguration.getLogReportingConfiguration());
    }

    public void setLogLevel(LogLevel logLevel) {
        this.level = logLevel;
    }

    public boolean setLoggingEnabled(boolean z) {
        this.enabled = z;
        return z;
    }

    public String toString() {
        return "\"LoggingConfiguration\" {\"enabled\"=" + this.enabled + ", \"level\"=\"" + String.valueOf(this.level) + "\"}";
    }

    public LoggingConfiguration(boolean z, LogLevel logLevel) {
        this.enabled = z;
        this.level = logLevel;
    }

    public void setConfiguration(LoggingConfiguration loggingConfiguration) {
        this.enabled = loggingConfiguration.enabled;
        this.level = loggingConfiguration.level;
    }
}
