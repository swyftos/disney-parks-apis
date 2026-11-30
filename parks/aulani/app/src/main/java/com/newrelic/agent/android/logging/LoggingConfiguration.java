package com.newrelic.agent.android.logging;

import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class LoggingConfiguration {

    @SerializedName("enabled")
    boolean enabled;

    @SerializedName("level")
    LogLevel level;

    public LoggingConfiguration() {
        this(false, LogLevel.NONE);
    }

    public LoggingConfiguration(boolean z, LogLevel logLevel) {
        this.enabled = z;
        this.level = logLevel;
    }

    public void setConfiguration(AgentConfiguration agentConfiguration) {
        setConfiguration(agentConfiguration.getLogReportingConfiguration());
    }

    public void setConfiguration(LoggingConfiguration loggingConfiguration) {
        this.enabled = loggingConfiguration.enabled;
        this.level = loggingConfiguration.level;
    }

    public boolean getLoggingEnabled() {
        return this.enabled;
    }

    public boolean setLoggingEnabled(boolean z) {
        this.enabled = z;
        return z;
    }

    public LogLevel getLogLevel() {
        return this.level;
    }

    public void setLogLevel(LogLevel logLevel) {
        this.level = logLevel;
    }

    public String toString() {
        return "\"LoggingConfiguration\" {\"enabled\"=" + this.enabled + ", \"level\"=\"" + String.valueOf(this.level) + "\"}";
    }
}
