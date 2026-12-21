package com.newrelic.agent.android.analytics;

import com.newrelic.agent.android.payload.PayloadStore;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface AnalyticsAttributeStore extends PayloadStore<AnalyticsAttribute> {
    @Override // com.newrelic.agent.android.payload.PayloadStore
    void clear();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    int count();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    void delete(AnalyticsAttribute analyticsAttribute);

    @Override // com.newrelic.agent.android.payload.PayloadStore
    List<AnalyticsAttribute> fetchAll();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    boolean store(AnalyticsAttribute analyticsAttribute);
}
