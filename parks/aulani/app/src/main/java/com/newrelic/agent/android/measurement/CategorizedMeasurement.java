package com.newrelic.agent.android.measurement;

import com.newrelic.agent.android.instrumentation.MetricCategory;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class CategorizedMeasurement extends BaseMeasurement {
    private MetricCategory category;

    public CategorizedMeasurement(MeasurementType measurementType) {
        super(measurementType);
    }

    public MetricCategory getCategory() {
        return this.category;
    }

    public void setCategory(MetricCategory metricCategory) {
        this.category = metricCategory;
    }
}
