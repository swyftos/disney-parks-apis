package com.newrelic.agent.android;

import com.newrelic.agent.android.aei.ApplicationExitConfiguration;
import com.newrelic.agent.android.harvest.HarvestConfigurable;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.logging.LogLevel;
import com.newrelic.agent.android.logging.LogReportingConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteConfiguration implements HarvestLifecycleAware, HarvestConfigurable {

    @ci0.c("application_exit_info")
    protected ApplicationExitConfiguration applicationExitConfiguration = new ApplicationExitConfiguration(true);

    @ci0.c("logs")
    protected LogReportingConfiguration logReportingConfiguration = new LogReportingConfiguration(false, LogLevel.INFO);

    @ci0.c("session_replay")
    protected SessionReplayConfiguration sessionReplayConfiguration = new SessionReplayConfiguration();

    public boolean equals(Object obj) {
        if (obj instanceof RemoteConfiguration) {
            RemoteConfiguration remoteConfiguration = (RemoteConfiguration) obj;
            if (this.applicationExitConfiguration.equals(remoteConfiguration.applicationExitConfiguration) && this.logReportingConfiguration.equals(remoteConfiguration.logReportingConfiguration) && this.sessionReplayConfiguration.equals(remoteConfiguration.sessionReplayConfiguration)) {
                return true;
            }
        }
        return false;
    }

    public ApplicationExitConfiguration getApplicationExitConfiguration() {
        return this.applicationExitConfiguration;
    }

    public LogReportingConfiguration getLogReportingConfiguration() {
        return this.logReportingConfiguration;
    }

    public SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConfigurationChanged() {
    }

    public void setApplicationExitConfiguration(ApplicationExitConfiguration applicationExitConfiguration) {
        this.applicationExitConfiguration = applicationExitConfiguration;
    }

    public void setLogReportingConfiguration(LogReportingConfiguration logReportingConfiguration) {
        this.logReportingConfiguration = logReportingConfiguration;
    }

    public void setSessionReplayConfiguration(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
    }

    public String toString() {
        return "RemoteConfiguration{applicationExitConfiguration=" + String.valueOf(this.applicationExitConfiguration) + ", logReportingConfiguration=" + String.valueOf(this.logReportingConfiguration) + ", mobileSessionReplayConfiguration=" + String.valueOf(this.sessionReplayConfiguration) + "}";
    }
}
