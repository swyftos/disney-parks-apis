package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WayfindingFacilityConfig {
    private final WayfindingNavigationEntries navigationEntries;
    private final boolean showWayfindingEntryPoints;

    public static class Builder {
        private WayfindingNavigationEntries navigationEntries;
        private boolean showWayfindingEntryPoints;

        public WayfindingFacilityConfig build() {
            return new WayfindingFacilityConfig(this);
        }

        public Builder showWayFindingEntryPoints(boolean z) {
            this.showWayfindingEntryPoints = z;
            return this;
        }

        public Builder withNavigationEntry(WayfindingNavigationEntries wayfindingNavigationEntries) {
            this.navigationEntries = wayfindingNavigationEntries;
            return this;
        }
    }

    public interface WayfindingNavigationEntries {
        NavigationEntry getFacilityDirectionsNavigationEntry(String str, Context context);
    }

    private WayfindingFacilityConfig(Builder builder) {
        this.showWayfindingEntryPoints = builder.showWayfindingEntryPoints;
        this.navigationEntries = builder.navigationEntries;
    }

    public WayfindingNavigationEntries getNavigationEntries() {
        return this.navigationEntries;
    }

    public boolean isShowWayfindingEntryPoints() {
        return this.showWayfindingEntryPoints;
    }
}
