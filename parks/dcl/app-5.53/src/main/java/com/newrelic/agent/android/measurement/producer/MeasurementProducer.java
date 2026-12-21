package com.newrelic.agent.android.measurement.producer;

import com.newrelic.agent.android.measurement.Measurement;
import com.newrelic.agent.android.measurement.MeasurementType;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface MeasurementProducer {
    Collection<Measurement> drainMeasurements();

    MeasurementType getMeasurementType();

    void produceMeasurement(Measurement measurement);

    void produceMeasurements(Collection<Measurement> collection);
}
