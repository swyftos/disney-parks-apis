package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class Jobs {
    private final Map jobs = new HashMap();
    private final Map onlyCacheJobs = new HashMap();

    Jobs() {
    }

    EngineJob get(Key key, boolean z) {
        return (EngineJob) getJobMap(z).get(key);
    }

    void put(Key key, EngineJob engineJob) {
        getJobMap(engineJob.onlyRetrieveFromCache()).put(key, engineJob);
    }

    void removeIfCurrent(Key key, EngineJob engineJob) {
        Map jobMap = getJobMap(engineJob.onlyRetrieveFromCache());
        if (engineJob.equals(jobMap.get(key))) {
            jobMap.remove(key);
        }
    }

    private Map getJobMap(boolean z) {
        return z ? this.onlyCacheJobs : this.jobs;
    }
}
