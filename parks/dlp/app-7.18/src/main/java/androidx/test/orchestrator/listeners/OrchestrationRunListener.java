package androidx.test.orchestrator.listeners;

import android.app.Instrumentation;
import androidx.test.orchestrator.junit.ParcelableDescription;
import androidx.test.orchestrator.junit.ParcelableFailure;
import androidx.test.orchestrator.junit.ParcelableResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class OrchestrationRunListener {
    private Instrumentation instrumentation;

    public void orchestrationRunStarted(int i) {
    }

    public void testAssumptionFailure(ParcelableFailure parcelableFailure) {
    }

    public void testFailure(ParcelableFailure parcelableFailure) {
    }

    public void testFinished(ParcelableDescription parcelableDescription) {
    }

    public void testIgnored(ParcelableDescription parcelableDescription) {
    }

    public void testProcessFinished(String str) {
    }

    public void testRunFinished(ParcelableResult parcelableResult) {
    }

    public void testRunStarted(ParcelableDescription parcelableDescription) {
    }

    public void testStarted(ParcelableDescription parcelableDescription) {
    }

    public void setInstrumentation(Instrumentation instrumentation) {
        if (instrumentation == null) {
            throw new IllegalArgumentException("Instrumentation should not be null");
        }
        this.instrumentation = instrumentation;
    }

    public Instrumentation getInstrumentation() {
        return this.instrumentation;
    }
}
