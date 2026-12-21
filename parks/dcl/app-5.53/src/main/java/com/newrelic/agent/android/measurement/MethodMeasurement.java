package com.newrelic.agent.android.measurement;

import com.newrelic.agent.android.instrumentation.MetricCategory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class MethodMeasurement extends CategorizedMeasurement {
    public MethodMeasurement(String str, String str2, long j, long j2, long j3, MetricCategory metricCategory) {
        super(MeasurementType.Method);
        setName(str);
        setScope(str2);
        setStartTime(j);
        setEndTime(j2);
        setExclusiveTime(j3);
        setCategory(metricCategory);
    }
}
