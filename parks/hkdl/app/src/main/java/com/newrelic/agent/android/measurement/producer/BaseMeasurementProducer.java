package com.newrelic.agent.android.measurement.producer;

import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.measurement.Measurement;
import com.newrelic.agent.android.measurement.MeasurementType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class BaseMeasurementProducer implements MeasurementProducer {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final MeasurementType producedMeasurementType;
    private final ArrayList<Measurement> producedMeasurements = new ArrayList<>();

    public BaseMeasurementProducer(MeasurementType measurementType) {
        this.producedMeasurementType = measurementType;
    }

    @Override // com.newrelic.agent.android.measurement.producer.MeasurementProducer
    public Collection<Measurement> drainMeasurements() {
        synchronized (this.producedMeasurements) {
            try {
                if (this.producedMeasurements.size() == 0) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList = new ArrayList(this.producedMeasurements);
                this.producedMeasurements.clear();
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.newrelic.agent.android.measurement.producer.MeasurementProducer, com.newrelic.agent.android.measurement.consumer.MeasurementConsumer
    public MeasurementType getMeasurementType() {
        return this.producedMeasurementType;
    }

    @Override // com.newrelic.agent.android.measurement.producer.MeasurementProducer
    public void produceMeasurement(Measurement measurement) {
        synchronized (this.producedMeasurements) {
            if (measurement != null) {
                try {
                    this.producedMeasurements.add(measurement);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.newrelic.agent.android.measurement.producer.MeasurementProducer
    public void produceMeasurements(Collection<Measurement> collection) {
        synchronized (this.producedMeasurements) {
            if (collection != null) {
                try {
                    this.producedMeasurements.addAll(collection);
                    Iterator<Measurement> it = this.producedMeasurements.iterator();
                    while (it.hasNext()) {
                        if (it.next() == null) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
