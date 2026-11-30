package com.newrelic.agent.android.harvest;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public interface HarvestConfigurable {
    default HarvestConfiguration getConfiguration() {
        return HarvestConfiguration.getDefaultHarvestConfiguration();
    }

    default void setConfiguration(HarvestConfiguration harvestConfiguration) {
    }

    default void updateConfiguration(HarvestConfiguration harvestConfiguration) {
    }
}
