package com.assaabloy.mobilekeys.api.analytics;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class AnalyticsConfiguration {
    private boolean enabled;

    public static class Builder {
        private boolean enabled = true;

        public AnalyticsConfiguration build() {
            return new AnalyticsConfiguration(this.enabled);
        }

        public Builder enable(boolean z) {
            this.enabled = z;
            return this;
        }
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    private AnalyticsConfiguration(boolean z) {
        this.enabled = z;
    }
}
