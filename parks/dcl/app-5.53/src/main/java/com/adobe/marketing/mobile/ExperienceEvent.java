package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.xdm.Schema;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class ExperienceEvent {
    private static final String LOG_SOURCE = "ExperienceEvent";
    private Map<String, Object> data;
    private String datasetIdentifier;
    private Map<String, Object> datastreamConfigOverride;
    private String datastreamIdOverride;
    private Map<String, Object> xdmData;

    private ExperienceEvent() {
    }

    public static class Builder {
        private final ExperienceEvent experienceEvent = new ExperienceEvent();
        private boolean didBuild = false;

        public Builder setDatastreamIdOverride(String str) {
            throwIfAlreadyBuilt();
            this.experienceEvent.datastreamIdOverride = str;
            return this;
        }

        public Builder setDatastreamConfigOverride(Map<String, Object> map) {
            throwIfAlreadyBuilt();
            this.experienceEvent.datastreamConfigOverride = map == null ? null : Utils.deepCopy(map);
            return this;
        }

        public Builder setData(Map<String, Object> map) {
            throwIfAlreadyBuilt();
            this.experienceEvent.data = map == null ? null : Utils.deepCopy(map);
            return this;
        }

        public Builder setXdmSchema(Schema schema) {
            throwIfAlreadyBuilt();
            if (schema == null) {
                this.experienceEvent.xdmData = null;
                this.experienceEvent.datasetIdentifier = null;
                return this;
            }
            this.experienceEvent.xdmData = Utils.deepCopy((Map<String, Object>) schema.serializeToXdm());
            this.experienceEvent.datasetIdentifier = schema.getDatasetIdentifier();
            return this;
        }

        public Builder setXdmSchema(Map<String, Object> map, String str) {
            throwIfAlreadyBuilt();
            this.experienceEvent.xdmData = map == null ? null : Utils.deepCopy(map);
            this.experienceEvent.datasetIdentifier = str;
            return this;
        }

        public Builder setXdmSchema(Map<String, Object> map) {
            return setXdmSchema(map, null);
        }

        private void throwIfAlreadyBuilt() {
            if (this.didBuild) {
                throw new UnsupportedOperationException("ExperienceEvent - attempted to call methods on ExperienceEvent.Builder after build() was called");
            }
        }

        public ExperienceEvent build() {
            throwIfAlreadyBuilt();
            if (this.experienceEvent.xdmData == null) {
                Log.warning("Edge", ExperienceEvent.LOG_SOURCE, "Unable to create the ExperienceEvent without required 'XdmSchema', use setXdmSchema API to set it.", new Object[0]);
                return null;
            }
            this.didBuild = true;
            return this.experienceEvent;
        }
    }

    public String getDatastreamIdOverride() {
        return this.datastreamIdOverride;
    }

    public Map<String, Object> getDatastreamConfigOverride() {
        return this.datastreamConfigOverride;
    }

    public Map<String, Object> getData() {
        Map<String, Object> map = this.data;
        if (map != null) {
            return Utils.deepCopy(map);
        }
        return Collections.EMPTY_MAP;
    }

    public Map<String, Object> getXdmSchema() {
        Map<String, Object> map = this.xdmData;
        if (map != null) {
            return Utils.deepCopy(map);
        }
        return Collections.EMPTY_MAP;
    }

    Map<String, Object> toObjectMap() {
        HashMap map = new HashMap();
        MapUtils.putIfNotEmpty(map, "data", this.data);
        Map<String, Object> map2 = this.xdmData;
        if (map2 != null) {
            MapUtils.putIfNotEmpty(map, "xdm", map2);
        }
        HashMap map3 = new HashMap();
        if (!StringUtils.isNullOrEmpty(this.datastreamIdOverride)) {
            map3.put("datastreamIdOverride", this.datastreamIdOverride);
        }
        Map<String, Object> map4 = this.datastreamConfigOverride;
        if (map4 != null) {
            map3.put("datastreamConfigOverride", map4);
        }
        if (!map3.isEmpty()) {
            map.put(ConfigurationDownloader.CONFIG_CACHE_NAME, map3);
        }
        if (!StringUtils.isNullOrEmpty(this.datasetIdentifier)) {
            map.put("datasetId", this.datasetIdentifier);
        }
        return map;
    }
}
