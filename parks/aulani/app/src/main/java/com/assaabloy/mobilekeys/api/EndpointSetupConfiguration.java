package com.assaabloy.mobilekeys.api;

import com.assaabloy.mobilekeys.api.tsm.SetupAkeKey;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class EndpointSetupConfiguration {
    private final ApplicationProperty[] applicationProperties;
    private final SetupAkeKey setupAkeKey;

    public static class Builder {
        private ApplicationProperty[] applicationProperties;
        private SetupAkeKey setupAkeKey;

        public EndpointSetupConfiguration build() {
            return new EndpointSetupConfiguration(this.applicationProperties, this.setupAkeKey);
        }

        public Builder setApplicationProperties(ApplicationProperty... applicationPropertyArr) {
            this.applicationProperties = applicationPropertyArr;
            return this;
        }

        public Builder setSetupAkeKey(SetupAkeKey setupAkeKey) {
            this.setupAkeKey = setupAkeKey;
            return this;
        }
    }

    private EndpointSetupConfiguration(ApplicationProperty[] applicationPropertyArr, SetupAkeKey setupAkeKey) {
        this.applicationProperties = applicationPropertyArr == null ? new ApplicationProperty[0] : applicationPropertyArr;
        this.setupAkeKey = setupAkeKey;
    }

    public ApplicationProperty[] applicationProperties() {
        return this.applicationProperties;
    }

    public SetupAkeKey setupAkeKey() {
        return this.setupAkeKey;
    }
}
