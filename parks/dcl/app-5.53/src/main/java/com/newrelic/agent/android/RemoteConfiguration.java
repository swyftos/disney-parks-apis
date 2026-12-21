package com.newrelic.agent.android;

import com.newrelic.agent.android.aei.ApplicationExitConfiguration;
import com.newrelic.agent.android.harvest.HarvestConfigurable;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.logging.LogLevel;
import com.newrelic.agent.android.logging.LogReportingConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RemoteConfiguration implements HarvestLifecycleAware, HarvestConfigurable {

    @SerializedName("application_exit_info")
    protected ApplicationExitConfiguration applicationExitConfiguration = new ApplicationExitConfiguration(true);

    @SerializedName("logs")
    protected LogReportingConfiguration logReportingConfiguration = new LogReportingConfiguration(false, LogLevel.INFO);

    @SerializedName("session_replay")
    protected SessionReplayConfiguration sessionReplayConfiguration = new SessionReplayConfiguration();

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConfigurationChanged() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof RemoteConfiguration) {
            RemoteConfiguration remoteConfiguration = (RemoteConfiguration) obj;
            if (this.applicationExitConfiguration.equals(remoteConfiguration.applicationExitConfiguration) && this.logReportingConfiguration.equals(remoteConfiguration.logReportingConfiguration) && this.sessionReplayConfiguration.equals(remoteConfiguration.sessionReplayConfiguration)) {
                return true;
            }
        }
        return false;
    }

    public LogReportingConfiguration getLogReportingConfiguration() {
        return this.logReportingConfiguration;
    }

    public void setLogReportingConfiguration(LogReportingConfiguration logReportingConfiguration) {
        this.logReportingConfiguration = logReportingConfiguration;
    }

    public ApplicationExitConfiguration getApplicationExitConfiguration() {
        return this.applicationExitConfiguration;
    }

    public void setApplicationExitConfiguration(ApplicationExitConfiguration applicationExitConfiguration) {
        this.applicationExitConfiguration = applicationExitConfiguration;
    }

    public SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    public void setSessionReplayConfiguration(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
    }

    public String toString() {
        return "RemoteConfiguration{applicationExitConfiguration=" + String.valueOf(this.applicationExitConfiguration) + ", logReportingConfiguration=" + String.valueOf(this.logReportingConfiguration) + ", mobileSessionReplayConfiguration=" + String.valueOf(this.sessionReplayConfiguration) + "}";
    }
}
