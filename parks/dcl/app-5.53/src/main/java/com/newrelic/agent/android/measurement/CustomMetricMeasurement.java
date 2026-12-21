package com.newrelic.agent.android.measurement;

import com.newrelic.agent.android.metric.Metric;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CustomMetricMeasurement extends CategorizedMeasurement {
    private Metric customMetric;

    public CustomMetricMeasurement() {
        super(MeasurementType.Custom);
    }

    public CustomMetricMeasurement(String str, int i, double d, double d2) {
        this();
        setName(str);
        Metric metric = new Metric(str);
        this.customMetric = metric;
        metric.setCount(i);
        this.customMetric.setTotal(Double.valueOf(d));
        this.customMetric.setSumOfSquares(Double.valueOf(d * d));
        this.customMetric.setMin(Double.valueOf(d));
        this.customMetric.setMax(Double.valueOf(d));
        this.customMetric.setExclusive(Double.valueOf(d2));
    }

    public Metric getCustomMetric() {
        return this.customMetric;
    }
}
