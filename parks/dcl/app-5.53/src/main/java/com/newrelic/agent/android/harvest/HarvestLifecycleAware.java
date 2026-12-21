package com.newrelic.agent.android.harvest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface HarvestLifecycleAware {
    default void onHarvest() {
    }

    default void onHarvestBefore() {
    }

    default void onHarvestComplete() {
    }

    default void onHarvestConfigurationChanged() {
    }

    default void onHarvestConnected() {
    }

    default void onHarvestDisabled() {
    }

    default void onHarvestDisconnected() {
    }

    default void onHarvestError() {
    }

    default void onHarvestFinalize() {
    }

    default void onHarvestSendFailed() {
    }

    default void onHarvestStart() {
    }

    default void onHarvestStop() {
    }
}
