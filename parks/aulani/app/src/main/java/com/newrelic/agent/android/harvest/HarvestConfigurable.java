package com.newrelic.agent.android.harvest;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface HarvestConfigurable {
    default void setConfiguration(HarvestConfiguration harvestConfiguration) {
    }

    default void updateConfiguration(HarvestConfiguration harvestConfiguration) {
    }

    default HarvestConfiguration getConfiguration() {
        return HarvestConfiguration.getDefaultHarvestConfiguration();
    }
}
