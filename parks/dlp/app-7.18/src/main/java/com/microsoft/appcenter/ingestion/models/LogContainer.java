package com.microsoft.appcenter.ingestion.models;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class LogContainer {
    private List logs;

    public List<Log> getLogs() {
        return this.logs;
    }

    public void setLogs(List<Log> list) {
        this.logs = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LogContainer logContainer = (LogContainer) obj;
        List list = this.logs;
        if (list != null) {
            return list.equals(logContainer.logs);
        }
        return logContainer.logs == null;
    }

    public int hashCode() {
        List list = this.logs;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }
}
