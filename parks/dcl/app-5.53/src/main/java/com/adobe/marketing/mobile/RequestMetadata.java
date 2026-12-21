package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class RequestMetadata {
    private static final String JSON_KEY_CONFIG_OVERRIDE = "configOverrides";
    private static final String JSON_KEY_GATEWAY = "konductorConfig";
    private static final String JSON_KEY_SDK_CONFIG = "sdkConfig";
    private static final String JSON_KEY_STATE = "state";
    private Map<String, Object> configOverrides;
    private Map<String, Object> konductorConfig;
    private Map<String, Object> sdkConfig;
    private Map<String, Object> state;

    private RequestMetadata() {
        this.konductorConfig = new HashMap();
        this.state = new HashMap();
        this.sdkConfig = new HashMap();
        this.configOverrides = new HashMap();
    }

    Map<String, Object> getKonductorConfig() {
        return this.konductorConfig;
    }

    Map<String, Object> getState() {
        return this.state;
    }

    Map<String, Object> getConfigOverrides() {
        return this.configOverrides;
    }

    Map<String, Object> getSdkConfig() {
        return this.sdkConfig;
    }

    Map<String, Object> toObjectMap() {
        HashMap map = new HashMap();
        MapUtils.putIfNotEmpty(map, JSON_KEY_GATEWAY, this.konductorConfig);
        MapUtils.putIfNotEmpty(map, "state", this.state);
        MapUtils.putIfNotEmpty(map, JSON_KEY_SDK_CONFIG, this.sdkConfig);
        MapUtils.putIfNotEmpty(map, JSON_KEY_CONFIG_OVERRIDE, this.configOverrides);
        return map;
    }

    static class Builder {
        private final RequestMetadata requestMetadata = new RequestMetadata();
        private boolean didBuild = false;

        Builder() {
        }

        Builder setKonductorConfig(Map<String, Object> map) {
            throwIfAlreadyBuilt();
            this.requestMetadata.konductorConfig = map != null ? new HashMap(map) : new HashMap();
            return this;
        }

        Builder setStateMetadata(Map<String, Object> map) {
            throwIfAlreadyBuilt();
            this.requestMetadata.state = map != null ? new HashMap(map) : new HashMap();
            return this;
        }

        Builder setSdkConfig(Map<String, Object> map) {
            throwIfAlreadyBuilt();
            this.requestMetadata.sdkConfig = map != null ? new HashMap(map) : new HashMap();
            return this;
        }

        Builder setConfigOverrides(Map<String, Object> map) {
            throwIfAlreadyBuilt();
            this.requestMetadata.configOverrides = map != null ? new HashMap(map) : new HashMap();
            return this;
        }

        private void throwIfAlreadyBuilt() {
            if (this.didBuild) {
                throw new UnsupportedOperationException("RequestMetadata.Builder - attempt to call setters after build() was called.");
            }
        }

        RequestMetadata build() {
            throwIfAlreadyBuilt();
            this.didBuild = true;
            return this.requestMetadata;
        }
    }
}
