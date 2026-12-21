package com.newrelic.agent.android.measurement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface Measurement {
    double asDouble();

    void finish();

    long getEndTime();

    double getEndTimeInSeconds();

    long getExclusiveTime();

    double getExclusiveTimeInSeconds();

    String getName();

    String getScope();

    long getStartTime();

    double getStartTimeInSeconds();

    ThreadInfo getThreadInfo();

    MeasurementType getType();

    boolean isFinished();

    boolean isInstantaneous();
}
